## 로컬 환경 설정 및 실행 방법

이 프로젝트는 로컬 환경에서 프론트엔드 애플리케이션을 빌드하고 실행하기 위해 아래의 도구가 필요합니다.

### 1. 사전 요구 사항

- **Node.js**: `v24.12` 이상 (최신 LTS 버전 권장)
- **패키지 매니저**: `pnpm`
  - 미설치 시: `npm install -g pnpm` 또는 그냥 기본 `npm` 사용

### 2. 패키지 매니저 `pnpm` or `npm`

- **의존성 설치** (첫 실행시): `pnpm install` (또는 `npm install`)
- **로컬 서버 실행**: `pnpm dev` (또는 `npm run dev`)
- **프로덕션 빌드**: `pnpm build` (또는 `npm run build`)

## 환경변수 설정

루트 경로에 `.env` (또는 `.env.dev`, `.env.prod` ... 등) 파일내에 필요한 환경 변수를 설정합니다.

## 개발 환경

- **Frontend**: React 19, TypeScript, Vite
- **UI / Styling**: MUI (Material UI), Emotion
- **Package Manager**: pnpm or npm

## 테스트 환경

- **포트 번호**: http://localhost:5173 (vite 기본)
- **브라우저**: Chrome 브라우저
