/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanopp_1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

/**
 *
 * @author NguyenDoan
 */
public class DonHang {
    private String maDonHang;
    private Date ngayTao;
    private String diaChiGiao;
    private String tenNguoiNhan;
    private String soDienThoaiNguoiNhan;
    private double tongTien;
    private String trangThai;


    private NhanVienQuanLy nguoiQuanLy;
    private List<PhanCong> danhSachPhanCong = new ArrayList<>();
    private HoaDon hoaDon; 
    private List<LichSuDonHang> danhSachLichSu = new ArrayList<>(); 

    public DonHang() {
        maDonHang="";
        ngayTao=null;
        diaChiGiao="";
        tenNguoiNhan="";
        soDienThoaiNguoiNhan="";
        tongTien=0;
        trangThai="";
    }

    public DonHang(String maDonHang, Date ngayTao, String diaChiGiao, String tenNguoiNhan,
                   String soDienThoaiNguoiNhan, double tongTien, String trangThai) {
        this.maDonHang = maDonHang;
        this.ngayTao = ngayTao;
        this.diaChiGiao = diaChiGiao;
        this.tenNguoiNhan = tenNguoiNhan;
        this.soDienThoaiNguoiNhan = soDienThoaiNguoiNhan;
        this.tongTien = tongTien;
        this.trangThai = trangThai;
    }

    public void taoDonHang() {
        if(!kiemTraDuLieu()){
            System.out.println("Du lieu don hang khong hop le ");
            return;
        }
        if(this.ngayTao == null){
            this.ngayTao = new Date();
        }
        if(this.trangThai ==null || this.trangThai.trim().isEmpty()){
            this.trangThai="ChoXuLy";
        }
        if(danhSachLichSu.isEmpty()){
            LichSuDonHang ls = new LichSuDonHang("LS1", new Date(), "MoiTao", this.trangThai, "khoi tao don hang moi");
            ls.setDonHang(this);
            ls.themLichSu();
        }
    }

    public void capNhatDonHang() {
        if (!kiemTraDuLieu()) 
            return;
        LichSuDonHang ls = new LichSuDonHang(
            "LS" + (danhSachLichSu.size() + 1),
            new Date(), this.trangThai, this.trangThai, "Cap nhat thong tin don hang"
        );
        ls.setDonHang(this);
        ls.themLichSu();
    }

    public void xoaDonHang() {
        if ("DangGiao".equalsIgnoreCase(this.trangThai) || "DaGiao".equalsIgnoreCase(this.trangThai)) {
            System.out.println("Tu choi xoa don hang dang giao hoac da giao!");
            return;
        }
        String tt = this.trangThai;
        this.trangThai = "DaHuy";
        LichSuDonHang ls = new LichSuDonHang(
            "LS" + (danhSachLichSu.size() + 1),
            new Date(), tt, "DaHuy", "Xoa/Huy don hang"
        );
        ls.setDonHang(this);
        ls.themLichSu();
    }

    public void xemChiTiet() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        String ngayStr = ngayTao != null ? sdf.format(ngayTao) : "N/A";
        System.out.printf("Don [%s] | Ngay tao: %s | Nguoi nhan: %s (%s) | DC: %s | Tien: %.0f VND | Trang thai: %s%n",
                maDonHang, ngayStr, tenNguoiNhan, soDienThoaiNguoiNhan, diaChiGiao, tongTien, trangThai);
    }

    public void capNhatTrangThai() {
        String tt = this.trangThai;
        if ("ChoXuLy".equalsIgnoreCase(tt)) {
            this.trangThai = "DangGiao";
        } else if ("DangGiao".equalsIgnoreCase(tt)) {
            this.trangThai = "DaGiao";
        } else {
            return;
        }
        LichSuDonHang ls = new LichSuDonHang(
            "LS" + (danhSachLichSu.size() + 1),
            new Date(), tt, this.trangThai, "Cap nhat trang thai giao hang"
        );
        ls.setDonHang(this);
        ls.themLichSu();
    }

    public boolean kiemTraDuLieu() {
        return maDonHang != null && !maDonHang.trim().isEmpty()
                && diaChiGiao != null && !diaChiGiao.trim().isEmpty()
                && tenNguoiNhan != null && !tenNguoiNhan.trim().isEmpty()
                && soDienThoaiNguoiNhan != null && soDienThoaiNguoiNhan.trim().matches("\\d{9,11}")
                && tongTien > 0;
    }

   
    public String getMaDonHang() { return maDonHang; }
    public void setMaDonHang(String maDonHang) { this.maDonHang = maDonHang; }

    public Date getNgayTao() { return ngayTao; }
    public void setNgayTao(Date ngayTao) { this.ngayTao = ngayTao; }

    public String getDiaChiGiao() { return diaChiGiao; }
    public void setDiaChiGiao(String diaChiGiao) { this.diaChiGiao = diaChiGiao; }

    public String getTenNguoiNhan() { return tenNguoiNhan; }
    public void setTenNguoiNhan(String tenNguoiNhan) { this.tenNguoiNhan = tenNguoiNhan; }

    public String getSoDienThoaiNguoiNhan() { return soDienThoaiNguoiNhan; }
    public void setSoDienThoaiNguoiNhan(String soDienThoaiNguoiNhan) { this.soDienThoaiNguoiNhan = soDienThoaiNguoiNhan; }

    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public NhanVienQuanLy getNguoiQuanLy() { return nguoiQuanLy; }
    public void setNguoiQuanLy(NhanVienQuanLy nguoiQuanLy) { this.nguoiQuanLy = nguoiQuanLy; }

    public List<PhanCong> getDanhSachPhanCong() { return danhSachPhanCong; }
    public void setDanhSachPhanCong(List<PhanCong> danhSachPhanCong) { this.danhSachPhanCong = danhSachPhanCong; }

    public HoaDon getHoaDon() { return hoaDon; }
    public void setHoaDon(HoaDon hoaDon) { this.hoaDon = hoaDon; }

    public List<LichSuDonHang> getDanhSachLichSu() { return danhSachLichSu; }
    public void setDanhSachLichSu(List<LichSuDonHang> danhSachLichSu) { this.danhSachLichSu = danhSachLichSu; }

    
}