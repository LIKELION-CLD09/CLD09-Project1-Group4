import { css } from "@emotion/react";
import { Button, Tab, Tabs, useTheme } from "@mui/material";
import { Add } from "@mui/icons-material";
import Typography from "@mui/material/Typography";
import { useState } from "react";

/**
 * 지출 목록 페이지 헤더 컴포넌트
 */
export const PaymentsHeader = () => {
  const st = useStyles();
  const [tab, setTab] = useState(0); // TODO: 나중에 기능 구현할 때 상세한 상태관리 구현

  /**
   * 탭 상태 변경
   * @param tabIdx
   */
  const handleTabClick = (tabIdx: number) => {
    setTab(tabIdx);
  };

  return (
    <header css={st.root}>
      <div css={st.header}>
        <Typography variant="h1" component="h1">
          지출 내역
        </Typography>

        <Button
          variant="contained"
          startIcon={<Add />}
          onClick={() => {
            // TODO: 지출 추가 모달 열기
          }}
        >
          지출 추가
        </Button>
      </div>

      <div css={st.tabDivider}>
        <Tabs value={tab} onChange={(_, value) => handleTabClick(value)}>
          <Tab label="전체 내역" />
          <Tab label="월별 내역" />
          <Tab label="유형별 내역" />
        </Tabs>
      </div>
    </header>
  );
};

const useStyles = () => {
  const theme = useTheme();

  return {
    root: css`
      display: flex;
      flex-direction: column;
      gap: ${theme.spacing(3)};
    `,

    header: css`
      display: flex;
      justify-content: space-between;

      width: 100%;
    `,

    tabDivider: css`
      display: flex;
      width: 100%;
      border-bottom: 1px solid ${theme.palette.divider};
    `,
  };
};
