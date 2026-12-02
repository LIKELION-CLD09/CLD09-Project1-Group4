/**
 * 지출 카테고리 이넘 상수
 */
export const CATEGORY = {
  FIXED: "FIXED",
  FOOD: "FOOD",
  HOBBY: "HOBBY",
  TRANSPORT: "TRANSPORT",
  MISC: "MISC",
} as const;

export type CategoryType = (typeof CATEGORY)[keyof typeof CATEGORY];
