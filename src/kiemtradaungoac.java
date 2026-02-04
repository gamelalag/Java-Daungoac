import java.util.Scanner;
import java.util.Stack;

public class kiemtradaungoac {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập biểu thức cần kiểm tra: ");
        String expression = scanner.nextLine();

        if (checkBalanced(expression)) {
            System.out.println("Kết quả: Biểu thức HỢP LỆ (đúng ngoặc).");
        } else {
            System.out.println("Kết quả: Biểu thức KHÔNG hợp lệ.");
        }
    }
    public static boolean checkBalanced(String expr)
    {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            // 1. Nếu là dấu mở ngoặc, đẩy vào Stack
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }
            // 2. Nếu là dấu đóng ngoặc
            else if (c == ')' || c == ']' || c == '}') {
                // Nếu stack rỗng mà gặp dấu đóng -> Sai ngay lập tức
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();
                // Kiểm tra cặp ngoặc có khớp nhau không
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
