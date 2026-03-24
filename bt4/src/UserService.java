import java.io.IOException;

public class UserService {
    public void saveToFile(String data) throws IOException {
        // Giả lập lỗi khi ghi file
        throw new IOException("Lỗi ghi file: môi trường không cho phép");
    }

    // Method B: processUserData
    public void processUserData(String data) throws IOException {
        // Gọi Method C và tiếp tục khai báo throws IOException
        saveToFile(data);
    }

    // Method A: main
    public static void main(String[] args) {
        UserService service = new UserService();
        try {
            service.processUserData("Thông tin người dùng");
            System.out.println("Lưu thành công!");
        } catch (IOException e) {
            // Chốt chặn cuối cùng: xử lý lỗi
            System.err.println("Đã xảy ra lỗi khi lưu dữ liệu: " + e.getMessage());
        }
    }

}
