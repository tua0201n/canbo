public class CanBo {
    private String hoTen_2138;
    private String ngaySinh_2138;
    private String gioiTinh_2138;
    private String diaChi_2138;

    public CanBo(String hoTen_2138, String ngaySinh_2138, String gioiTinh_2138, String diaChi_2138) {
        this.hoTen_2138 = hoTen_2138;
        this.ngaySinh_2138 = ngaySinh_2138;
        this.gioiTinh_2138 = gioiTinh_2138;
        this.diaChi_2138 = diaChi_2138;
    }

    public String getHoTen_2138() { return hoTen_2138; }
    public void setHoTen_2138(String hoTen_2138) { this.hoTen_2138 = hoTen_2138; }

    public void hienThiThongTin_2138() {
        System.out.printf("Họ tên: %s, Ngày sinh: %s, Giới tính: %s, Địa chỉ: %s%n",
                hoTen_2138, ngaySinh_2138, gioiTinh_2138, diaChi_2138);
    }
}
