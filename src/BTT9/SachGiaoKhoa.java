package BTT9;

import java.time.LocalDate;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach
{
    private String tinhTrang; // "mới" hoặc "cũ"

    public SachGiaoKhoa()
    {
        super();
    }

    public SachGiaoKhoa(String maSach, LocalDate ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, String tinhTrang)
    {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang()
    {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang)
    {
        this.tinhTrang = tinhTrang;
    }

    // Mới: thành tiền = số lượng * đơn giá
    // Cũ : thành tiền = số lượng * đơn giá * 50%
    @Override
    public double tinhThanhTien()
    {
        if (tinhTrang != null && (tinhTrang.equalsIgnoreCase("mới") || tinhTrang.equalsIgnoreCase("moi")))
        {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void nhap(Scanner sc)
    {
        super.nhap(sc);
        while (true)
        {
            System.out.print("Nhập tình trạng (mới/cũ): ");
            String tt = sc.nextLine().trim();
            if (tt.equalsIgnoreCase("mới") || tt.equalsIgnoreCase("moi"))
            {
                this.tinhTrang = "mới";
                break;
            }
            else if (tt.equalsIgnoreCase("cũ") || tt.equalsIgnoreCase("cu"))
            {
                this.tinhTrang = "cũ";
                break;
            }
            else
            {
                System.out.println("[!] Vui lòng chỉ nhập 'mới' hoặc 'cũ'.");
            }
        }
    }

    @Override
    public String toString()
    {
        return "[SGK] " + super.toString()
                + String.format(" | Tình trạng: %-4s | Thành tiền: %,12.0f VND", tinhTrang, tinhThanhTien());
    }
}
