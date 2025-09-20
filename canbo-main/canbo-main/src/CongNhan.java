public class CongNhan extends CanBo {
    private String bac_2138;

    public CongNhan(String hoTen_2138, String ngaySinh_2138, String gioiTinh_2138,
                    String diaChi_2138, String bac_2138) {
        super(hoTen_2138, ngaySinh_2138, gioiTinh_2138, diaChi_2138);
        this.bac_2138 = bac_2138;
    }

    @Override
    public void hienThiThongTin_2138() {
        super.hienThiThongTin_2138();
        System.out.println("Bậc: " + bac_2138);
    }
}
