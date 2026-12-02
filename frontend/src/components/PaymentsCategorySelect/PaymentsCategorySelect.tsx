import {
  MenuItem,
  OutlinedInput,
  Select,
  InputAdornment,
  type SelectChangeEvent,
} from "@mui/material";
import KeyboardArrowDownIcon from "@mui/icons-material/KeyboardArrowDown";
import { useState } from "react";

export const PaymentsCategorySelect = () => {
  const [category, setCategory] = useState("all");

  const handleChange = (event: SelectChangeEvent) => {
    setCategory(event.target.value);
  };

  return (
    <Select
      sx={{ width: 224 }}
      value={category}
      onChange={handleChange}
      displayEmpty
      aria-label="카테고리 선택"
      input={
        <OutlinedInput
          startAdornment={
            <InputAdornment position="start">
              <KeyboardArrowDownIcon aria-hidden="true" />
            </InputAdornment>
          }
        />
      }
    >
      <MenuItem value="all">유형 전체</MenuItem>
      <MenuItem value="food">식비</MenuItem>
      <MenuItem value="transport">교통비</MenuItem>
      <MenuItem value="shopping">쇼핑</MenuItem>
    </Select>
  );
};
