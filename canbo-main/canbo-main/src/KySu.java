public class KySu extends CanBo {
    private String nganhDaoTao_2138;

    public KySu(String hoTen_2138, String ngaySinh_2138, String gioiTinh_2138,
                String diaChi_2138, String nganhDaoTao_2138) {
        super(hoTen_2138, ngaySinh_2138, gioiTinh_2138, diaChi_2138);
        this.nganhDaoTao_2138 = nganhDaoTao_2138;
    }

    @Override
    public void hienThiThongTin_2138() {
        super.hienThiThongTin_2138();
        System.out.println("Ngành đào tạo: " + nganhDaoTao_2138);
    }
}
