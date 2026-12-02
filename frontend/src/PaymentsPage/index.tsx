import { css } from "@emotion/react";
import { PaymentsHeader } from "../components/PaymentsHeader/PaymentsHeader";
import { CommonPageLayout } from "../Layout/CommonPageLayout/CommonPageLayout";
import { PaymentNotFound } from "../components/PaymentNotFound/PaymentNotFound";
import { useTheme } from "@mui/material";
import Box from "@mui/material/Box"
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

        <Box sx={{ height: 552, alignContent: 'center', border: "2px dashed", borderColor: 'primary.main' }}>
          {/* TODO: #26 지출 내역 ui 구현 후 Box를 교체 */}
          <PaymentNotFound />
        </Box>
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
