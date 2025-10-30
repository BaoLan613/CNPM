package model;

public class Chef {
    private int id;
    private String tenMon;
    private String trangThai; // "Chưa làm", "Đang làm", "Hoàn thành"
    private int soLuong;
    private int soBan;
    private String ghiChu;

    public Chef(int id, String tenMon, String trangThai, int soLuong, int soBan, String ghiChu) {
        this.id = id;
        this.tenMon = tenMon;
        this.trangThai = trangThai;
        this.soLuong = soLuong;
        this.soBan = soBan;
        this.ghiChu = ghiChu;
    }

    

    public int getId() {
        return id;
    }
    

    public String getTenMon() {
        return tenMon;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public int getSoBan() {
        return soBan;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setSoBan(int soBan) {
        this.soBan = soBan;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

}
