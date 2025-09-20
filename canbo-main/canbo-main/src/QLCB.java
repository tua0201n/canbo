import java.util.ArrayList;
import java.util.Scanner;

public class QLCB {
    private ArrayList<CanBo> danhSachCanBo_2138 = new ArrayList<>();

    public void nhapCanBo_2138(Scanner sc_2138) {
        System.out.print("Nhập loại cán bộ (1-Công nhân, 2-Kỹ sư, 3-Nhân viên): ");
        int loai_2138 = sc_2138.nextInt(); sc_2138.nextLine();

        System.out.print("Họ tên: ");
        String hoTen_2138 = sc_2138.nextLine();
        System.out.print("Ngày sinh: ");
        String ngaySinh_2138 = sc_2138.nextLine();
        System.out.print("Giới tính: ");
        String gioiTinh_2138 = sc_2138.nextLine();
        System.out.print("Địa chỉ: ");
        String diaChi_2138 = sc_2138.nextLine();

        switch (loai_2138) {
            case 1 -> {
                System.out.print("Bậc công nhân: ");
                String bac_2138 = sc_2138.nextLine();
                danhSachCanBo_2138.add(new CongNhan(hoTen_2138, ngaySinh_2138, gioiTinh_2138, diaChi_2138, bac_2138));
            }
            case 2 -> {
                System.out.print("Ngành đào tạo: ");
                String nganhDaoTao_2138 = sc_2138.nextLine();
                danhSachCanBo_2138.add(new KySu(hoTen_2138, ngaySinh_2138, gioiTinh_2138, diaChi_2138, nganhDaoTao_2138));
            }
            case 3 -> {
                System.out.print("Công việc: ");
                String congViec_2138 = sc_2138.nextLine();
                danhSachCanBo_2138.add(new NhanVien(hoTen_2138, ngaySinh_2138, gioiTinh_2138, diaChi_2138, congViec_2138));
            }
            default -> System.out.println("❗ Loại cán bộ không hợp lệ!");
        }
    }

    public void timKiemTheoHoTen_2138(String hoTenTim_2138) {
        boolean found_2138 = false;
        for (CanBo cb_2138 : danhSachCanBo_2138) {
            if (cb_2138.getHoTen_2138().equalsIgnoreCase(hoTenTim_2138)) {
                cb_2138.hienThiThongTin_2138();
                found_2138 = true;
            }
        }
        if (!found_2138) System.out.println("❗ Không tìm thấy cán bộ tên: " + hoTenTim_2138);
    }

    public void hienThiTatCa_2138() {
        for (CanBo cb_2138 : danhSachCanBo_2138) {
            cb_2138.hienThiThongTin_2138();
            System.out.println("-----------------");
        }
    }
}
