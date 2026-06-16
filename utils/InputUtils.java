package Session18.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputUtils {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String inputString(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    public static double inputDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ.");
            }
        }
    }

    public static LocalDate inputDate(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return LocalDate.parse(SCANNER.nextLine().trim(), DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Lỗi: Sai định dạng ngày (dd/MM/yyyy).");
            }
        }
    }

    public static boolean inputBoolean(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim().toLowerCase();
            if (input.equals("1") || input.equals("true")) return true;
            if (input.equals("0") || input.equals("false")) return false;
            System.out.println("Lỗi: Chỉ nhập 1 (Hoạt động) hoặc 0 (Ẩn).");
        }
    }
}
