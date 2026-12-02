import { createTheme } from "@mui/material/styles";

export const theme = createTheme({
  palette: {
    primary: {
      main: "#1976D2",
    },
    text: {
      primary: "#212121",
      secondary: "#616161",
    },
    background: {
      default: "#FFFFFF",
      paper: "#FFFFFF",
    },
    divider: "#E0E0E0",
  },

  typography: {
    fontFamily: "'Noto Sans KR', sans-serif",

    h1: {
      fontSize: "32px",
      fontWeight: 700,
    },
    h2: {
      fontSize: "22px",
      fontWeight: 700,
    },
    h3: {
      fontSize: "20px",
      fontWeight: 700,
    },
    body1: {
      fontSize: "16px",
    },
    body2: {
      fontSize: "14px",
    },
  },

  shape: {
    borderRadius: 4,
  },

  spacing: 4,

  components: {
    MuiCssBaseline: {
      styleOverrides: {
        html: {
          boxSizing: "border-box",
        },
        "*, *::before, *::after": {
          boxSizing: "inherit",
        },
        body: {
          margin: 0,
          minWidth: 320,
          backgroundColor: "#FFFFFF",
          color: "#212121",
        },
        button: {
          font: "inherit",
        },
        "#root": {
          height: "100vh",
        },
      },
    },

    MuiButton: {
      defaultProps: {
        disableElevation: true,
      },
      styleOverrides: {
        root: {
          borderRadius: 4,
          padding: "8px 12px",
          textTransform: "none",
          fontSize: "16px",
          fontWeight: 700,
          lineHeight: 1.5,
        },
      },
    },
  },
});
