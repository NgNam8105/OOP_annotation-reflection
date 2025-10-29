import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Mytest{

}
//method đại diện cho 1 phương thức của class tại runtime(thực thi bởi invoke)
//interface dùng để khai báo phương thức method mà chưa có phần thân code
//annotation là 1 dạng chú thích có ý nghĩa mà ta gắn vào class, method, field
// để cung cấp thông tin, đọc và xử lí tại runtime và điều khiển hàng vi trong các framework(framework dựa vào annotation để hoạt động)