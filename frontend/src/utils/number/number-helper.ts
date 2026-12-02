/**
 * 숫자 관련 헬퍼 (통화, 단위 포맷팅 등)
 */
export class NumberHelper {
  /**
   * 숫자 형식의 금액이 오면 천 단위 콤마와 '원'을 붙여 포맷 (10000 -> "10,000원")
   */
  static formatKrwPrice(price: number): string {
    if (Number.isNaN(price)) {
      return "0원";
    }

    return `${price.toLocaleString("ko-KR")}원`;
  }
}
