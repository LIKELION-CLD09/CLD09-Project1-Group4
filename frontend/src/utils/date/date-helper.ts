import { format, isValid } from "date-fns";

/**
 * 날짜 관련 헬퍼 (포맷팅 등)
 */
export class DateHelper {
  /**
   * 날짜 형식의 값 (Date or String)이 오면 YYYY.MM.DD 형식으로 포맷
   */
  static formatDotDate(date: Date | string) {
    const parsedDate = typeof date === "string" ? new Date(date) : date;

    if (!isValid(parsedDate)) {
      return "";
    }

    return format(parsedDate, "yyyy.MM.dd");
  }
}
