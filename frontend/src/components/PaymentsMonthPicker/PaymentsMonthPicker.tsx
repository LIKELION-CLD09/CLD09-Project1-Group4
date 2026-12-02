import { useState } from "react";
import { DatePicker } from "@mui/x-date-pickers/DatePicker";
import CalendarMonthOutlinedIcon from "@mui/icons-material/CalendarMonthOutlined";
import { startOfMonth } from "date-fns";

import { InputAdornment } from "@mui/material";
import ExpandMoreIcon from "@mui/icons-material/ExpandMore";

type PaymentsMonthPickerProps = {
  selectedMonth: Date;
  onChange: (value: Date) => void;
};

/**
 * 지출 내역 목록 페이지의 날짜 (월) 셀렉트
 */
export const PaymentsMonthPicker = ({
  selectedMonth,
  onChange,
}: PaymentsMonthPickerProps) => {
  const [isOpen, setIsOpen] = useState(false);

  return (
    <DatePicker
      value={selectedMonth}
      open={isOpen}
      onOpen={() => setIsOpen(true)}
      onClose={() => setIsOpen(false)}
      onChange={(value) => {
        if (value) {
          onChange(startOfMonth(value));
        }
      }}
      views={["year", "month"]}
      openTo="month"
      format="yyyy년 M월"
      slots={{
        openPickerIcon: ExpandMoreIcon,
      }}
      slotProps={{
        textField: {
          sx: { width: 224 }, // TODO: 나중에 유형 Select 컴포넌트와 같은 스타일 공유하게 하기
          onClick: () => setIsOpen(true),
          required: true,
          "aria-label": "조회 월",

          slotProps: {
            input: {
              startAdornment: (
                <InputAdornment position="start">
                  <CalendarMonthOutlinedIcon fontSize="small" />
                </InputAdornment>
              ),
            },
          },
        },
      }}
    />
  );
};
