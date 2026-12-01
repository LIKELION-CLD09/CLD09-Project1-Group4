import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import App from "./App.tsx";
import { ThemeProvider } from "@emotion/react";
import { theme } from "./styles/theme.ts";
import { CssBaseline } from "@mui/material";

createRoot(document.getElementById("root")!).render(
  <StrictMode>
    {/* MUI 테마 적용 */}
    <ThemeProvider theme={theme}>
      {/* MUI 기본 스타일 적용 (Css 초기화) */}
      <CssBaseline />
      <App />
    </ThemeProvider>
  </StrictMode>,
);
