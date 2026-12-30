package BTT9;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Sach
{
    public static final DateTimeFormatter DINH_DANG_NGAY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String maSach;
    private LocalDate ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach()
    {
    }

    public Sach(String maSach, LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan)
    {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        setDonGia(donGia);
        setSoLuong(soLuong);
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getMaSach()
    {
        return maSach;
    }

    public void setMaSach(String maSach)
    {
        this.maSach = maSach;
    }

    public LocalDate getNgayNhap()
    {
        return ngayNhap;
    }

    public void setNgayNhap(LocalDate ngayNhap)
    {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia()
    {
        return donGia;
    }

    public void setDonGia(double donGia)
    {
        if (donGia > 0)
        {
            this.donGia = donGia;
        }
        else
        {
            System.out.println("[!] Đơn giá phải lớn hơn 0.");
        }
    }

    public int getSoLuong()
    {
        return soLuong;
    }

    public void setSoLuong(int soLuong)
    {
        if (soLuong >= 0)
        {
            this.soLuong = soLuong;
        }
        else
        {
            System.out.println("[!] Số lượng không được âm.");
        }
    }

    public String getNhaXuatBan()
    {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan)
    {
        this.nhaXuatBan = nhaXuatBan;
    }

    public double tinhThanhTien()
    {
        return soLuong * donGia;
    }

    public void nhap(Scanner sc)
    {
        System.out.print("Nhập mã sách: ");
        this.maSach = sc.nextLine();

        while (true)
        {
            System.out.print("Nhập ngày nhập (dd/MM/yyyy): ");
            String ngayStr = sc.nextLine();
            try
            {
                this.ngayNhap = LocalDate.parse(ngayStr, DINH_DANG_NGAY);
                break;
            }
            catch (DateTimeParseException e)
            {
                System.out.println("[!] Sai định dạng ngày. Vui lòng nhập theo dạng dd/MM/yyyy (vd: 20/11/2026).");
            }
        }

        double gia;
        do
        {
            System.out.print("Nhập đơn giá (> 0): ");
            gia = sc.nextDouble();
            if (gia <= 0)
            {
                System.out.println("[!] Đơn giá phải lớn hơn 0.");
            }
        }
        while (gia <= 0);
        this.donGia = gia;

        int sl;
        do
        {
            System.out.print("Nhập số lượng (>= 0): ");
            sl = sc.nextInt();
            if (sl < 0)
            {
                System.out.println("[!] Số lượng không được âm.");
            }
        }
        while (sl < 0);
        this.soLuong = sl;
        sc.nextLine(); // Tránh trôi lệnh

        System.out.print("Nhập nhà xuất bản: ");
        this.nhaXuatBan = sc.nextLine();
    }

    @Override
    public String toString()
    {
        String ngayStr = (ngayNhap != null) ? ngayNhap.format(DINH_DANG_NGAY) : "N/A";
        return String.format("Mã: %-8s | Ngày nhập: %-10s | Đơn giá: %,10.0f | SL: %-4d | NXB: %-15s",
                maSach, ngayStr, donGia, soLuong, nhaXuatBan);
    }
}
