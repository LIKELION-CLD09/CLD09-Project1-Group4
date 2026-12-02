import { css } from "@emotion/react";
import type { ReactNode } from "react";

/**
 * 공통 페이지 레이아웃
 * inner 내 width 최대를 1440px를 주고 내부 padding (좌우)80px를 줘서 최종 영역: 1280px
 */
export const CommonPageLayout = ({ children }: { children: ReactNode }) => {
  const st = useStyles();

  return (
    <main css={st.root}>
      <div css={st.inner}>{children}</div>
    </main>
  );
};

const useStyles = () => {
  return {
    root: css`
      display: flex;
      flex-direction: column;
      align-items: center;

      width: 100%;
      height: 100%;
    `,

    // 최대 넓이 1280px
    inner: css`
      display: flex;
      flex-direction: column;

      width: 100%;
      height: 100%;
      max-width: 1440px;

      padding-inline: 80px;
      padding-block: 60px;
    `,
  };
};
