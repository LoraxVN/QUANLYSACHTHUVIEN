package BaiTapCuoiKi;

public class SachThamKhao extends Sach
{
    private double thue;

    public SachThamKhao()
    {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, int namXuatBan, double donGia,
                        int soLuong, String nhaXuatBan, double thue)
    {
        super(maSach, tenSach, namXuatBan, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue()
    {
        return thue;
    }

    public void setThue(double thue)
    {
        if (thue < 0)
        {
            throw new IllegalArgumentException("Thuế không được âm");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien()
    {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString()
    {
        return "STK|" + getMaSach() + "|" + getTenSach() + "|" + getNamXuatBan()
                + "|" + getDonGia() + "|" + getSoLuong() + "|" + getNhaXuatBan() + "|" + thue;
    }

    @Override
    public String toString()
    {
        return "[STK] " + super.toString()
                + String.format(" | Thuế: %,10.0f | Thành tiền: %,12.0f", thue, tinhThanhTien());
    }
}
