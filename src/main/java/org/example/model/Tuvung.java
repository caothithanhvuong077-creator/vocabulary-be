package org.example.model;


public class Tuvung {
    private int maTu;
    private String tu;
    private String loaiTu;
    private int maNguoiTao;
    private String ngayTao;

    public Tuvung(int maTu, String tu, String loaiTu, int maNguoiTao, String ngayTao) {
        this.maTu = maTu;
        this.tu = tu;
        this.loaiTu = loaiTu;
        this.maNguoiTao = maNguoiTao;
        this.ngayTao = ngayTao;
    }


    public int getMaTu() { return maTu; }
    public String getTu() { return tu; }
    public String getLoaiTu() { return loaiTu; }
    public int getMaNguoiTao() { return maNguoiTao; }
    public String getNgayTao() { return ngayTao; }

    @Override
    public String toString() {
        return maTu + " - " + tu + " - " + loaiTu + " - " + maNguoiTao + " - " + ngayTao;
    }
}

