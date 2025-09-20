public class NhanVien extends CanBo {
    private String congViec_2138;

    public NhanVien(String hoTen_2138, String ngaySinh_2138, String gioiTinh_2138,
                    String diaChi_2138, String congViec_2138) {
        super(hoTen_2138, ngaySinh_2138, gioiTinh_2138, diaChi_2138);
        this.congViec_2138 = congViec_2138;
    }

    @Override
    public void hienThiThongTin_2138() {
        super.hienThiThongTin_2138();
        System.out.println("Công việc: " + congViec_2138);
    }
}
