package BTT9;

import java.time.LocalDate;
import java.util.Scanner;

public class SachThamKhao extends Sach
{
    private double thue;

    public SachThamKhao()
    {
        super();
    }

    public SachThamKhao(String maSach, LocalDate ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, double thue)
    {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue()
    {
        return thue;
    }

    public void setThue(double thue)
    {
        if (thue >= 0)
        {
            this.thue = thue;
        }
        else
        {
            System.out.println("[!] Thuế không được âm.");
        }
    }

    // Thành tiền = số lượng * đơn giá + thuế
    @Override
    public double tinhThanhTien()
    {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void nhap(Scanner sc)
    {
        super.nhap(sc);
        double t;
        do
        {
            System.out.print("Nhập thuế (>= 0): ");
            t = sc.nextDouble();
            if (t < 0)
            {
                System.out.println("[!] Thuế không được âm.");
            }
        }
        while (t < 0);
        this.thue = t;
        sc.nextLine(); // Tránh trôi lệnh
    }

    @Override
    public String toString()
    {
        return "[STK] " + super.toString()
                + String.format(" | Thuế: %,10.0f | Thành tiền: %,12.0f VND", thue, tinhThanhTien());
    }
}
