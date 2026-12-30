package BTT8;

import java.time.Year;

public class Sach
{
    // Yêu cầu 1: Toàn bộ thuộc tính là private (Tính đóng gói)
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;

    // Constructor mặc định
    public Sach()
    {
    }

    // Yêu cầu 4: Constructor đầy đủ 5 tham số
    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong)
    {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
    }

    // Yêu cầu 2: Đầy đủ public getter và setter
    public String getMaSach()
    {
        return maSach;
    }

    public void setMaSach(String maSach)
    {
        this.maSach = maSach;
    }

    public String getTieuDe()
    {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe)
    {
        this.tieuDe = tieuDe;
    }

    public String getTacGia()
    {
        return tacGia;
    }

    public void setTacGia(String tacGia)
    {
        this.tacGia = tacGia;
    }

    public int getNamXuatBan()
    {
        return namXuatBan;
    }

    // Yêu cầu 3a: Validate năm xuất bản (> 0 và <= năm hiện tại)
    public void setNamXuatBan(int namXuatBan)
    {
        int namHienTai = Year.now().getValue();
        if (namXuatBan > 0 && namXuatBan <= namHienTai)
        {
            this.namXuatBan = namXuatBan;
        }
        else
        {
            System.out.println("[!] Năm xuất bản không hợp lệ (" + namXuatBan
                    + "). Phải lớn hơn 0 và không vượt quá " + namHienTai + ".");
        }
    }

    public int getSoLuong()
    {
        return soLuong;
    }

    // Yêu cầu 3b: Validate số lượng (>= 0)
    public void setSoLuong(int soLuong)
    {
        if (soLuong >= 0)
        {
            this.soLuong = soLuong;
        }
        else
        {
            System.out.println("[!] Số lượng không hợp lệ (" + soLuong + "). Số lượng không được âm.");
        }
    }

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
