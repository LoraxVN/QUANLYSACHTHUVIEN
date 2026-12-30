package BTT7;

public class Sach
{
    public String maSach;
    public String tieuDe;
    public String tacGia;
    public int namXuatBan;
    public int soLuong;

    // Yêu cầu 2: Hiển thị đầy đủ thông tin cuốn sách
    public void hienThiThongTin()
    {
        System.out.println("------------------------------");
        System.out.println("Mã sách     : " + maSach);
        System.out.println("Tiêu đề     : " + tieuDe);
        System.out.println("Tác giả     : " + tacGia);
        System.out.println("Năm xuất bản: " + namXuatBan);
        System.out.println("Số lượng    : " + soLuong);
    }
}
