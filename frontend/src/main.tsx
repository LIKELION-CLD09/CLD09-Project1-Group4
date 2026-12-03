import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import App from "./App.tsx";
import { theme } from "./styles/theme.ts";
import { CssBaseline, ThemeProvider } from "@mui/material";
import { LocalizationProvider } from "@mui/x-date-pickers";
import { AdapterDateFns } from "@mui/x-date-pickers/AdapterDateFns";
import { ko } from "date-fns/locale/ko";
import { koKR } from "@mui/x-date-pickers/locales";

createRoot(document.getElementById("root")!).render(
  <StrictMode>
    {/* MUI 테마 적용 */}
    <ThemeProvider theme={theme}>
      {/* MUI 기본 스타일 적용 (Css 초기화) */}
      <CssBaseline />
      {/* MUI DatePicker 날짜 프로바이더 지정*/}
      <LocalizationProvider
        dateAdapter={AdapterDateFns}
        adapterLocale={ko}
        localeText={
          koKR.components.MuiLocalizationProvider.defaultProps.localeText
        }
      >
        <App />
      </LocalizationProvider>
    </ThemeProvider>
  </StrictMode>,
);
