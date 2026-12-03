import { FilterList } from "@mui/icons-material";
import ExpandMoreIcon from "@mui/icons-material/ExpandMore";
import {
  InputAdornment,
  MenuItem,
  OutlinedInput,
  Select,
  type SelectChangeEvent,
} from "@mui/material";
import { CATEGORY, type CategoryType } from "../../domain/category/category";
import { CategoryHelper } from "../../domain/category/category-helper";

type PaymentsCategorySelectProps = {
  value: "all" | CategoryType;
  onChange: (value: "all" | CategoryType) => void;
};

/**
 * 지출 내역 목록 페이지의 카테고리 (유형) 셀렉트
 */
export const PaymentsCategorySelect = ({
  value,
  onChange,
}: PaymentsCategorySelectProps) => {
  const handleChange = (event: SelectChangeEvent<"all" | CategoryType>) => {
    onChange(event.target.value as "all" | CategoryType);
  };

  return (
    <Select
      value={value}
      onChange={handleChange}
      IconComponent={ExpandMoreIcon}
      input={
        <OutlinedInput
          startAdornment={
            <InputAdornment position="start">
              <FilterList fontSize="small" />
            </InputAdornment>
          }
        />
      }
      aria-label="유형 필터"
      sx={{ minWidth: 224, height: 48, color: "text.secondary" }}
    >
      <MenuItem value="all">유형 전체</MenuItem>
      {Object.values(CATEGORY).map((category) => (
        <MenuItem key={category} value={category}>
          {CategoryHelper.getDisplayName(category)}
        </MenuItem>
      ))}
    </Select>
  );
};
