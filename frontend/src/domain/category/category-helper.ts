import { CATEGORY, type CategoryType } from "./category";

/**
 * 지출 카테고리 관련 헬퍼 (파싱, 라벨 포맷팅 등)
 */
export class CategoryHelper {
  /**
   * 모든 지출 카테고리 상수 목록 반환
   */
  static get toArray(): CategoryType[] {
    return Object.values(CATEGORY);
  }

  /**
   * 지출 카테고리 상수에 해당하는 한글 표시명 반환
   */
  static getDisplayName(category: CategoryType): string {
    switch (category) {
      case CATEGORY.FIXED:
        return "고정지출";
      case CATEGORY.FOOD:
        return "식비";
      case CATEGORY.HOBBY:
        return "취미";
      case CATEGORY.TRANSPORT:
        return "교통비";
      case CATEGORY.MISC:
        return "기타";
    }
  }
}
