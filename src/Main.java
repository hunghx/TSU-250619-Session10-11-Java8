import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Date today = new Date(); // khởi tạo biến thời gian có giá trị hom nay
//        SimpleDateFormat ịnh nghĩa định dạng của java.util.Date
        today = new Date(today.getTime() + 24*60*60*1000); // ngày hôm sau
        // today bị thay đổi gi sau khi kcông thêm thời gian
        // System.out.println("today "+ today);

        // thời gian kiểu mới
        LocalDate localDate = LocalDate.now(); // lấy ngày hiện tại (yyyy-MM-dd)
        System.out.println("localDate address "+ System.identityHashCode(localDate)); // in ra địa chỉ vùng nhớ
        System.out.println("localDate "+ localDate);
        // thay đổi thơi
        localDate = localDate.plusDays(1); // ngày hôm sau
        System.out.println("tomorrow address "+ System.identityHashCode(localDate)); // in ra địa chỉ vùng nhớ
        System.out.println("localDate "+ localDate);

        // giống với Lớp String là bất biến (immutable)
        LocalTime localTime = LocalTime.now(); // lấy thời gian hiện tại (hh:mm:ss:nnn)
        LocalTime japanTime = localTime.plusHours(2); //

        System.out.println("Japan time "+ japanTime);

        //
        LocalDateTime localDateTime = LocalDateTime.now(); // lấy ngày giờ hiện tại (yyyy-MM-ddThh:mm:ss:nnn)
        System.out.println("localDateTime "+ localDateTime);

        // Zoned
        ZonedDateTime zonedDateTime = ZonedDateTime.now(); // lấy ngày giờ hiện tại (yyyy-MM-ddThh:mm:ss:nnn+timezone)
        ZoneId zoneId = ZoneId.of("Asia/Tokyo"); // múi giờ Tokyo
        ZonedDateTime japanDateTime = ZonedDateTime.now(zoneId);
        System.out.println("japanDateTime "+ japanDateTime);

        //
        LocalDate.of(2000,12,20); // ngày 20 tháng 12 năm 2000
//        LocalDate.parse(""); // định dang để ép kiểu chuỗi thành ngày : yyyy-MM-dd

        // nếu muốn ép về theo định dạng khác ????
//        DateTimeFormatter dùng để định dạng lại mẫu của datetimeapi
//        DateTimeFormatter dft = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // người vietnam
//        LocalDate day = LocalDate.parse("32/10/2025", dft);
//        System.out.println("day "+ day);

        // pattern khác với regex
        // xử lí ngoại lệ

        // muốn tính khoảng thời gian giữa 2 thời điểm cụ thể
        // tính từ 1/1/1999 => 20/10/2025 có bao nhiêu ngày
//        Period tính khaongr thời gian theo đơn vị tới đơn vị ngày
//        Duration tính khoang thời gian tới  nanosecond  (10^-9)
        LocalDate ollDay = LocalDate.of(1999,1,1);
        LocalDate newDay = LocalDate.of(2025,10,20);
        Period period = Period.between(ollDay, newDay);
//        System.out.println("period "+ period.); // in ra theo mẫu PxxYxxM
        System.out.println("days between : "+ChronoUnit.DAYS.between(ollDay, newDay));




    }
}