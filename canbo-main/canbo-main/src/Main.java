import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc_2138 = new Scanner(System.in);
        QLCB qlcb_2138 = new QLCB();

        while (true) {
            System.out.println("\n===== MENU CÁN BỘ =====");
            System.out.println("1. Nhập cán bộ mới");
            System.out.println("2. Tìm kiếm theo họ tên");
            System.out.println("3. Hiển thị tất cả cán bộ");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_2138 = sc_2138.nextInt(); sc_2138.nextLine();
            switch (chon_2138) {
                case 1 -> qlcb_2138.nhapCanBo_2138(sc_2138);
                case 2 -> {
                    System.out.print("Nhập họ tên cần tìm: ");
                    String hoTenTim_2138 = sc_2138.nextLine();
                    qlcb_2138.timKiemTheoHoTen_2138(hoTenTim_2138);
                }
                case 3 -> qlcb_2138.hienThiTatCa_2138();
                case 4 -> {
                    System.out.println("Thoát chương trình.");
                    sc_2138.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}
