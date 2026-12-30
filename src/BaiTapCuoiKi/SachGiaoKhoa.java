package BaiTapCuoiKi;

public class SachGiaoKhoa extends Sach
{
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa()
    {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, int namXuatBan, double donGia,
                        int soLuong, String nhaXuatBan, String tinhTrang)
    {
        super(maSach, tenSach, namXuatBan, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang()
    {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang)
    {
        if (tinhTrang == null || (!tinhTrang.equalsIgnoreCase("moi")
                && !tinhTrang.equalsIgnoreCase("mới")
                && !tinhTrang.equalsIgnoreCase("cu")
                && !tinhTrang.equalsIgnoreCase("cũ")))
        {
            throw new IllegalArgumentException("Tình trạng chỉ được là 'moi' hoặc 'cu'");
        }
        this.tinhTrang = (tinhTrang.equalsIgnoreCase("moi") || tinhTrang.equalsIgnoreCase("mới")) ? "moi" : "cu";
    }

    @Override
    public double tinhThanhTien()
    {
        if (tinhTrang.equalsIgnoreCase("moi"))
        {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString()
    {
        return "SGK|" + getMaSach() + "|" + getTenSach() + "|" + getNamXuatBan()
                + "|" + getDonGia() + "|" + getSoLuong() + "|" + getNhaXuatBan() + "|" + tinhTrang;
    }

    @Override
    public String toString()
    {
        return "[SGK] " + super.toString()
                + String.format(" | Tình trạng: %-3s | Thành tiền: %,12.0f", tinhTrang, tinhThanhTien());
    }
}
