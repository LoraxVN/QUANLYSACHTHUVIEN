package BaiTapCuoiKi;

import java.time.Year;

public abstract class Sach implements ITinhTien
{
    private String maSach;
    private String tenSach;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach()
    {
    }

    public Sach(String maSach, String tenSach, int namXuatBan, double donGia, int soLuong, String nhaXuatBan)
    {
        this.maSach = maSach;
        this.tenSach = tenSach;
        setNamXuatBan(namXuatBan);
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

    public String getTenSach()
    {
        return tenSach;
    }

    public void setTenSach(String tenSach)
    {
        this.tenSach = tenSach;
    }

    public int getNamXuatBan()
    {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan)
    {
        int namHienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namHienTai)
        {
            throw new IllegalArgumentException("Năm xuất bản phải từ 1 đến " + namHienTai);
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia()
    {
        return donGia;
    }

    public void setDonGia(double donGia)
    {
        if (donGia <= 0)
        {
            throw new IllegalArgumentException("Đơn giá phải lớn hơn 0");
        }
        this.donGia = donGia;
    }

    public int getSoLuong()
    {
        return soLuong;
    }

    public void setSoLuong(int soLuong)
    {
        if (soLuong < 0)
        {
            throw new IllegalArgumentException("Số lượng không được âm");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan()
    {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan)
    {
        this.nhaXuatBan = nhaXuatBan;
    }

    @Override
    public abstract double tinhThanhTien();

    // Chuỗi định dạng 1 dòng để ghi ra file SACH.TXT
    public abstract String toFileString();

    @Override
    public String toString()
    {
        return String.format("Mã: %-6s | Tên: %-20s | Năm XB: %-4d | Giá: %,10.0f | SL: %-4d | NXB: %-12s",
                maSach, tenSach, namXuatBan, donGia, soLuong, nhaXuatBan);
    }
}
