import { css } from "@emotion/react";
import { PaymentsHeader } from "../components/PaymentsHeader/PaymentsHeader";
import { CommonPageLayout } from "../Layout/CommonPageLayout/CommonPageLayout";
import { useTheme } from "@mui/material";
import { PaymentsPageFiltersSection } from "./sections/FiltersSection";

/**
 * 지출 내역 페이지
 */
export const PaymentsPage = () => {
  const st = useStyles();

  return (
    <CommonPageLayout>
      <div css={st.root}>
        <PaymentsHeader />

        <PaymentsPageFiltersSection />
      </div>
    </CommonPageLayout>
  );
};

const useStyles = () => {
  const theme = useTheme();

  return {
    root: css`
      display: flex;
      flex-direction: column;
      gap: ${theme.spacing(6)};
    `,
  };
};
