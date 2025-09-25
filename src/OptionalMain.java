import javax.xml.crypto.Data;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class OptionalMain {
    public static void main(String[] args) {
//        Date today = null; // date bị null
//        if (today!=null){
//            System.out.println("today "+ today.toString()); //
//        }
        Optional<String> str1 = Optional.empty(); // biến chữa chuỗi null
        Optional<String> str2 = Optional.of("Hello"); // biến chữa chuỗi kahcs null
        Optional<String> str3 = Optional.ofNullable("Hi"); // biến chữa chuỗi có thể null
        String value =  str3.orElse("Giá trị khác");
        System.out.println("value "+ value);
//        findMaxValue();
    }

    // collection : list
    // tìm ra giá trị lỡn nhất trong 1 danh sách số nguyên , nếu ko có thì trả về số 0 ;
    public static void findMaxValue(){
        List<Integer> arr = List.of();
        Optional<Integer> maxOp =  arr.stream().max(Integer::compare);
        Integer max = maxOp.orElse(0);
        System.out.println("max "+ max);
    }

}
