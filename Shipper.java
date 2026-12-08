/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.doanopp_1;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/**
 *
 * @author NguyenDoan
 */
public class Shipper {
    private String maShipper;
    private String hoTen;
    private String soDienThoai;
    private String bienSoXe;
    private String trangThai;

    private NhanVienQuanLy nguoiQuanLy;
    private List<PhanCong> danhSachPhanCong = new ArrayList<>();

    public Shipper() {
        maShipper="";
        hoTen="";
        soDienThoai="";
        bienSoXe="";
        trangThai="";
    }

    public Shipper(String maShipper, String hoTen, String soDienThoai, String bienSoXe, String trangThai) {
        this.maShipper = maShipper;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.bienSoXe = bienSoXe;
        this.trangThai = trangThai;
    }

    public void nhanDonHang() {
        if(danhSachPhanCong.isEmpty()){
            System.out.println("Shipper "+hoTen+" chua co phan cong nao");
            return;
        }
        PhanCong pcmoi = danhSachPhanCong.get(danhSachPhanCong.size()-1);
        DonHang dh = pcmoi.getDonHang();
        if(dh != null && !"DaGiao".equalsIgnoreCase(dh.getTrangThai())){
            String tt = dh.getTrangThai();
            this.trangThai="DangGiao";
            dh.setTrangThai("DangGiao");
            LichSuDonHang ls = new LichSuDonHang(
            "LS"+(dh.getDanhSachLichSu().size()+1),
             new Date(),tt,"DangGiao","Shipper"+hoTen+" xac nhan don hang"
            );
            ls.setDonHang(dh);
            ls.themLichSu();
        }
    }

    public void xemDonHang() {
        System.out.println("===DON HANG CUA SHIPPER "+hoTen+"===");
        for(PhanCong pc : danhSachPhanCong){
            if(pc!=null && pc.getDonHang() !=null){
            pc.getDonHang().xemChiTiet();
        }
        }
    }

    public void capNhatTrangThaiDonHang() {
        for(PhanCong pc : danhSachPhanCong){
            DonHang dh = pc != null ? pc.getDonHang() : null;
            if(dh != null && "ChoXuLy".equalsIgnoreCase(dh.getTrangThai())){
                String tt = dh.getTrangThai();
                dh.setTrangThai("DangGiao");
                this.trangThai="DangGiao";
                LichSuDonHang ls = new LichSuDonHang(
                "LS" + (dh.getDanhSachLichSu().size() +1),
                 new Date(),tt,"DangGiao", "Shipper "+hoTen+" cap nhat danng giao hang"
                );
                ls.setDonHang(dh);
                ls.themLichSu();
            }
        }
    }

    public void xacNhanGiaoHang() {
         for (int i = danhSachPhanCong.size() - 1; i >= 0; i--) {
            DonHang dh = danhSachPhanCong.get(i).getDonHang();
            if (dh != null && "DangGiao".equalsIgnoreCase(dh.getTrangThai())) {
                dh.setTrangThai("DaGiao");
                this.trangThai = "SanSang";
                LichSuDonHang ls = new LichSuDonHang(
                    "LS" + (dh.getDanhSachLichSu().size() + 1),
                    new Date(), "DangGiao", "DaGiao", "Shipper " + hoTen + " giao hang thanh cong");
                
                ls.setDonHang(dh);
                ls.themLichSu();
                System.out.println("Shipper " + hoTen + " da giao thanh cong don " + dh.getMaDonHang());
                return;
            }
        }
        this.trangThai = "SanSang";
    }

    public boolean kiemTraDuLieu() {
        return maShipper != null && !maShipper.trim().isEmpty()
                && hoTen != null && !hoTen.trim().isEmpty()
                && soDienThoai != null && soDienThoai.trim().matches("\\d{9,11}")
                && bienSoXe != null && !bienSoXe.trim().isEmpty();
    }

    public boolean coDonDangXuLy() {
        if ("DangGiao".equalsIgnoreCase(trangThai)) {
            return true;
        }
        for (PhanCong pc : danhSachPhanCong) {
            if (pc != null && pc.getDonHang() != null && "DangGiao".equalsIgnoreCase(pc.getDonHang().getTrangThai())) {
                return true;
            }
        }
        return false;
    }

    public String getMaShipper() { return maShipper; }
    public void setMaShipper(String maShipper) { this.maShipper = maShipper; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getSoDienThoai() { return soDienThoai; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }

    public String getBienSoXe() { return bienSoXe; }
    public void setBienSoXe(String bienSoXe) { this.bienSoXe = bienSoXe; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public NhanVienQuanLy getNguoiQuanLy() { return nguoiQuanLy; }
    public void setNguoiQuanLy(NhanVienQuanLy nguoiQuanLy) { this.nguoiQuanLy = nguoiQuanLy; }

    public List<PhanCong> getDanhSachPhanCong() { return danhSachPhanCong; }
    public void setDanhSachPhanCong(List<PhanCong> danhSachPhanCong) { this.danhSachPhanCong = danhSachPhanCong; }
}