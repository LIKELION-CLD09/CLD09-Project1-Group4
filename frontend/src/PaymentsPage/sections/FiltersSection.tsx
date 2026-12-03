import { css } from "@emotion/react";
import { useTheme } from "@mui/material";
import { PaymentsMonthPicker } from "../../components/PaymentsMonthPicker/PaymentsMonthPicker";
import { useState } from "react";
import { startOfMonth } from "date-fns";
import { PaymentsCategorySelect } from "../../components/PaymentsCategorySelect/PaymentsCategorySelect";


/**
 * 지출 내역 목록 페이지 - 필터 섹션 (유형 셀렉트 메뉴, 날짜)
 */
export const PaymentsPageFiltersSection = () => {
  const st = useStyles();

  const [selectedMonth, setSelectedMonth] = useState<Date>(
    startOfMonth(new Date()),
  );

  const handleMonthChange = (value: Date) => {
    setSelectedMonth(value);
    console.log(value);
  };

  return (
    <section aria-label="지출 내역 목록 필터" css={st.root}>
      {/* TODO: 유형 (카테고리) 셀렉터 구현 */}
      <PaymentsCategorySelect value={"all"} onChange={() => {}} />

      <PaymentsMonthPicker
        selectedMonth={selectedMonth}
        onChange={handleMonthChange}
      />
    </section>
  );
};

const useStyles = () => {
  const theme = useTheme();

  return {
    root: css`
      display: flex;
      flex-direction: row;
      gap: ${theme.spacing(4)};
    `,
  };
};
