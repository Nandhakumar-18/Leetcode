import java.time.LocalDate;
class Solution {
    public String convertDateToBinary(String date) {
        LocalDate DATE = LocalDate.parse(date);
        String year = Integer.toBinaryString(DATE.getYear());
        String month = Integer.toBinaryString(DATE.getMonthValue());
        String day = Integer.toBinaryString(DATE.getDayOfMonth());
        return year + "-" + month + "-" + day;
    }
}