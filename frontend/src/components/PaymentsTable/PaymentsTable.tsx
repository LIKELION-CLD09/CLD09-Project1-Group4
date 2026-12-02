import {
  IconButton,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableFooter,
  TableHead,
  TableRow,
  Chip,
} from "@mui/material";
import MoreVertIcon from "@mui/icons-material/MoreVert";
import { DateHelper } from "../../utils/date/date-helper";
import { NumberHelper } from "../../utils/number/number-helper";
import { CATEGORY, type CategoryType } from "../../domain/category/category";
import { CategoryHelper } from "../../domain/category/category-helper";
import { css } from "@emotion/react";
import { theme } from "../../styles/theme";
import { ChevronLeft, ChevronRight } from "@mui/icons-material";

type Payment = {
  id: number;
  description: string;
  amount: number;
  category: CategoryType;
  date: Date;
};

const payments: Payment[] = [
  {
    id: 1,
    description: "보험료",
    amount: 55000,
    category: CATEGORY.FIXED,
    date: new Date("2022-11-20"),
  },
  {
    id: 2,
    description: "책",
    amount: 30000,
    category: CATEGORY.HOBBY,
    date: new Date("2022-11-14"),
  },
  {
    id: 3,
    description: "교통",
    amount: 5000,
    category: CATEGORY.TRANSPORT,
    date: new Date("2022-11-13"),
  },
];

/**
 * 임시 테이블
 */
export const PaymentsTable = () => {
  const totalAmount = payments.reduce(
    (total, payment) => total + payment.amount,
    0,
  );

  return (
    <TableContainer
      css={css`
        display: flex;
        border-radius: 12px;
        overflow: hidden;
        border: 1px solid #e0e0e0;
      `}
    >
      <Table>
        <TableHead
          css={css`
            background-color: #f1f3f5;
          `}
        >
          <TableRow>
            <TableCell component="th" scope="col">
              내역
            </TableCell>
            <TableCell component="th" scope="col">
              금액
            </TableCell>
            <TableCell component="th" scope="col">
              유형
            </TableCell>
            <TableCell component="th" scope="col">
              날짜
            </TableCell>
            <TableCell component="th" scope="col" align="center">
              관리
            </TableCell>
          </TableRow>
        </TableHead>

        <TableBody>
          {/**
           * 지출 내역이 없으면 노출
           */}
          {payments.length === 0 ? (
            <TableRow>
              <TableCell colSpan={5} align="center">
                {"지출 내역이 없습니다."}
              </TableCell>
            </TableRow>
          ) : (
            /**
             * 지출내역이 있으면 노출
             */
            payments.map((payment) => {
              const displayTitle = payment.description;
              const displayAmount = NumberHelper.formatKrwPrice(payment.amount);
              const displayCategory = CategoryHelper.getDisplayName(
                payment.category,
              );

              return (
                <TableRow key={payment.id}>
                  <TableCell component="th" scope="row">
                    {payment.description}
                  </TableCell>

                  <TableCell>{payment.amount.toLocaleString()}</TableCell>

                  <TableCell>
                    <Chip
                      label={CategoryHelper.getDisplayName(payment.category)}
                      size="small"
                    />
                  </TableCell>

                  <TableCell>
                    {DateHelper.formatDotDate(payment.date)}
                  </TableCell>

                  <TableCell align="center">
                    <IconButton
                      onClick={() => {
                        // TODO: 수정/삭제 메뉴 열기
                      }}
                    >
                      <MoreVertIcon aria-hidden="true" />
                    </IconButton>
                  </TableCell>
                </TableRow>
              );
            })
          )}
        </TableBody>

        <TableFooter>
          <TableRow>
            <TableCell>
              <div
                css={css`
                  display: flex;
                  align-items: baseline;
                  gap: ${theme.spacing(2)};

                  width: 100%;

                  font-weight: 700;
                  font-size: 16px;
                `}
              >
                <span>{`총합계:`}</span>
                <span
                  css={css`
                    font-size: 22px;
                    color: ${theme.palette.primary.main};
                  `}
                >
                  {NumberHelper.formatKrwPrice(totalAmount)}
                </span>
              </div>
            </TableCell>
            <TableCell align="right">
              <div
                css={css`
                  display: flex;
                  flex-direction: row;
                  justify-content: end;
                  gap: ${theme.spacing(4)};
                `}
              >
                <span>{"1 / 7"}</span>

                <ChevronLeft />
                <ChevronRight />
              </div>
            </TableCell>
          </TableRow>
        </TableFooter>
      </Table>
    </TableContainer>
  );
};
