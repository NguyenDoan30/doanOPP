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
public class NhanVienDieuPhoi extends NhanVien {
    private List<HoaDon> danhSachHoaDon = new ArrayList<>();
    private List<BaoCao> danhSachBaoCao = new ArrayList<>();
    private List<PhanCong> danhSachPhanCong = new ArrayList<>();

    public NhanVienDieuPhoi() {
        super();
    }

    public NhanVienDieuPhoi(String maNV, String hoTen, String soDienThoai, String email, String tenDangNhap, String matKhau) {
        super(maNV, hoTen, soDienThoai, email, tenDangNhap, matKhau);
    }

    public void ganShipper() {
        for (PhanCong pc : danhSachPhanCong) {
            if (pc != null && pc.kiemTraDieuKien()) {
                pc.setNguoiTao(this);
                pc.taoPhanCong();

                DonHang dh = pc.getDonHang();
                Shipper sh = pc.getShipper();
                String trangThaiCu = dh.getTrangThai();
                
                dh.setTrangThai("DangGiao");
                sh.setTrangThai("DangGiao");
                
                LichSuDonHang ls =new LichSuDonHang(
                    "LS"+(dh.getDanhSachLichSu().size()+1),
                    new Date(),
                    trangThaiCu,
                    "DangGiao",
                    "Dieu phoi vien "+ getHoTen()+" gan shipper "+sh.getHoTen()
                );
                ls.setDonHang(dh);
                ls.themLichSu();
    }
        }
    }
    public void doiShipper() {
        for (PhanCong pc : danhSachPhanCong) {
            if (pc != null && pc.getLyDoDoi() != null && !pc.getLyDoDoi().trim().isEmpty()
                    && !"Phan cong moi".equalsIgnoreCase(pc.getLyDoDoi())) {
                DonHang dh = pc.getDonHang();
                Shipper sh = pc.getShipper();
                if (dh != null && sh != null && !"DangGiao".equalsIgnoreCase(sh.getTrangThai())) {
                    pc.setNguoiTao(this);
                    pc.capNhatPhanCong();
                    LichSuDonHang ls = new LichSuDonHang(
                        "LS" + (dh.getDanhSachLichSu().size() + 1),
                        new Date(),
                        dh.getTrangThai(),
                        "DangGiao",
                        "Đổi sang shipper " + sh.getHoTen() + " - Lý do: " + pc.getLyDoDoi()
                    );
                    ls.setDonHang(dh);
                    ls.themLichSu();
                }
            }
        }
    }

    public void dieuPhoiDonHang() {
        System.out.println("=== DIEU PHOI DON HANG BOI " + getHoTen().toUpperCase() + " ===");
        for (PhanCong pc : danhSachPhanCong) {
            if (pc != null && pc.getDonHang() != null && pc.getShipper() != null) {
                System.out.printf("- [%s] Don %s -> Shipper %s | Trang thai: %s%n",
                        pc.getMaPC(), pc.getDonHang().getMaDonHang(),
                        pc.getShipper().getHoTen(), pc.getDonHang().getTrangThai());
            }
        }
    }

    public void capNhatTrangThai() {
        for (PhanCong pc : danhSachPhanCong) {
            DonHang dh = pc != null ? pc.getDonHang() : null;
            if (dh != null && "ChoXuLy".equalsIgnoreCase(dh.getTrangThai())) {
                String cu = dh.getTrangThai();
                dh.setTrangThai("DangGiao");
                LichSuDonHang ls = new LichSuDonHang(
                    "LS" + (dh.getDanhSachLichSu().size() + 1),
                    new Date(),
                    cu,
                    "DangGiao",
                    "Dieu phoi vien cap nhat trang thai dang giao"
                );
                ls.setDonHang(dh);
                ls.themLichSu();
            }
        }
    }

    public void theoDoiDonHang() {
        System.out.println("===THEO DOI TIEN DO GIAO HANG===");
        for(PhanCong pc: danhSachPhanCong){
            DonHang dh = pc != null ? pc.getDonHang() : null;
            Shipper sh = pc != null ? pc.getShipper() : null ;
            if(dh != null){
                System.out.printf("Don [%s] | Nguoi nhan: %s | Shipper: %s | Trang thai: %s%n",
                        dh.getMaDonHang(), dh.getTenNguoiNhan(),
                        sh != null ? sh.getHoTen() : "chua gan",dh.getTrangThai());
            }
        }
    }

    public void xemLichSuDonHang() {
        System.out.println("===LICH SU DON HANG===");
        for(PhanCong pc : danhSachPhanCong){
            DonHang dh = pc !=null ? pc.getDonHang() : null;
            if(dh != null){
                for(LichSuDonHang ls : dh.getDanhSachLichSu()){
                    ls.xemLichSu();
                }
            }
        }
    }
    public void lapHoaDon() {
        for(PhanCong pc : danhSachPhanCong){
            DonHang dh = pc !=null ? pc.getDonHang() : null;
            if(dh != null && "DaGiao".equalsIgnoreCase(dh.getTrangThai())&& dh.getHoaDon() == null) {
                HoaDon hd = new HoaDon("HD-" + dh.getMaDonHang(), new Date(),0,"TienMat");
                hd.setDonHang(dh);
                hd.setNguoiLap(this);
                hd.taoHoaDon();
                danhSachHoaDon.add(hd);
            }
        }
    }

    public void xemThongKe() {
        List<DonHang> dsDon = new ArrayList<>();
        for(PhanCong pc : danhSachPhanCong){
            if(pc != null && pc.getDonHang() != null &&  !dsDon.contains(pc.getDonHang())){
                dsDon.add(pc.getDonHang());
            }
        }
        ThongKe tk = new ThongKe(null,null);
        tk.setNguonDuLieuDonHang(dsDon);
        System.out.printf("Thong ke dieu phoi - Tong don: %d | Da giao: %d | Con lai: %d%n ",
                          tk.tongSoDon(),tk.soDonDaGiao(),tk.soDonConLai()  );
    }

    public void lapBaoCao() {
        List<DonHang> dsDon = new ArrayList<>();
        for(PhanCong pc : danhSachPhanCong){
            if(pc != null && pc.getDonHang() != null && !dsDon.contains(pc.getDonHang())){
                dsDon.add(pc.getDonHang());
            }
        }
        ThongKe tk = new ThongKe(null,null);
        tk.setNguonDuLieuDonHang(dsDon);
        
        String noidung = String.format("Tong so don dieu phoi: %d | Da giao: %d | Con lai: %d%n",
                          tk.tongSoDon(),tk.soDonDaGiao(),tk.soDonConLai());
        BaoCao bc = new BaoCao("BC0" + (danhSachBaoCao.size()+1),new Date(),noidung);
        bc.setNguoiLap(this);
        bc.getDanhSachThongKe().add(tk);
        tk.setBaoCao(bc);
        
        danhSachBaoCao.add(bc);
        bc.xuatBaoCao();
    }   

    public List<HoaDon> getDanhSachHoaDon() { return danhSachHoaDon; }
    public void setDanhSachHoaDon(List<HoaDon> danhSachHoaDon) { this.danhSachHoaDon = danhSachHoaDon; }

    public List<BaoCao> getDanhSachBaoCao() { return danhSachBaoCao; }
    public void setDanhSachBaoCao(List<BaoCao> danhSachBaoCao) { this.danhSachBaoCao = danhSachBaoCao; }

    public List<PhanCong> getDanhSachPhanCong() { return danhSachPhanCong; }
    public void setDanhSachPhanCong(List<PhanCong> danhSachPhanCong) { this.danhSachPhanCong = danhSachPhanCong; }
}
