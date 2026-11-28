package com.likelion.project1.security;

import java.io.IOException;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.likelion.project1.common.ApiResponse;
import com.likelion.project1.common.exception.ErrorCode;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor 
public class SecurityConfig {

	private final ObjectMapper objectMapper;

	@Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				// CORS는 Security 필터 체인 안에서 처리해야 preflight(OPTIONS)가 401로 막히지 않는다
                .cors(Customizer.withDefaults())
                // REST API 서버이므로 CSRF는 비활성화
                .csrf(csrf -> csrf.disable()).authorizeHttpRequests((authorize) -> authorize
				.requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
				.requestMatchers("/api/auth/login", "/api/auth/signup").permitAll()
				.anyRequest().authenticated())
			.formLogin(form -> form
				.loginProcessingUrl("/api/auth/login")
				.usernameParameter("username")
				.passwordParameter("password")
				.successHandler((request, response, authentication) -> 
					writeJson(response, HttpStatus.OK, ApiResponse.ok(Map.of("username", authentication.getName()))))
				.failureHandler((request, response, exception) ->
					writeJson(response, HttpStatus.UNAUTHORIZED, ApiResponse.fail(ErrorCode.UNAUTHORIZED, "ID나 비밀번호 입력 오류")))
			// 로그아웃: 세션 무효화, 바로 200
			).logout(logout -> logout
				.logoutUrl("/api/auth/logout")
				.invalidateHttpSession(true)
				.deleteCookies("JSESSIONID")
				.logoutSuccessHandler((request, response, authentication) ->
						response.setStatus(HttpStatus.OK.value())))
			// 비로그인으로 보호 자원 접근 시 로그인 페이지로 리다이렉트하지 않고 401
			.exceptionHandling(e -> e
					.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));
		return http.build();
	}

	private void writeJson(HttpServletResponse response, HttpStatus status, Object body) throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        objectMapper.writeValue(response.getWriter(), body);
    }
}