/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.doanopp_1;
import java.util.Scanner;
/**
 *
 * @author NguyenDoan
 */
public class QLSHIPPER_1 {
private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        
        System.out.println("=== KHOI TAO THONG TIN NHAN VIEN HE THONG ===");
        System.out.println("--- 1. Nhap thong tin Nhan Vien Quan Ly ---");
        NhanVienQuanLy nvql = new NhanVienQuanLy(
                nhapChuoi("Ma NV Quan ly: "),
                nhapChuoi("Ho ten Quan ly: "),
                nhapChuoi("So dien thoai: "),
                nhapChuoi("Email: "),
                nhapChuoi("Ten dang nhap: "),
                nhapChuoi("Mat khau: ")
        );

        System.out.println("\n--- 2. Nhap thong tin Nhan Vien Dieu Phoi ---");
        NhanVienDieuPhoi nvdp = new NhanVienDieuPhoi(
                nhapChuoi("Ma NV Dieu phoi: "),
                nhapChuoi("Ho ten Dieu phoi: "),
                nhapChuoi("So dien thoai: "),
                nhapChuoi("Email: "),
                nhapChuoi("Ten dang nhap: "),
                nhapChuoi("Mat khau: ")
        );

        nvql.dangNhap();
        nvdp.dangNhap();

        int chonRole;
        do {
            System.out.println("\n================ MENU HE THONG ================");
            System.out.println("1. Chuc nang Nhan Vien Quan Ly (Shipper & Don hang)");
            System.out.println("2. Chuc nang Nhan Vien Dieu Phoi (Phan cong, Hoa don, Bao cao)");
            System.out.println("3. Chuc nang Shipper (Xem don & Xac nhan giao hang)");
            System.out.println("0. Dang xuat va Thoat");
            chonRole = nhapSoNguyen("Chon vai tro thao tac: ");

            switch (chonRole) {
                case 1 -> menuQuanLy(nvql);
                case 2 -> menuDieuPhoi(nvql, nvdp);
                case 3 -> menuShipper(nvql);
                case 0 -> {
                    nvql.dangXuat();
                    nvdp.dangXuat();
                    System.out.println("Da thoat chuong trinh.");
                }
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chonRole != 0);
    }

    // ==================== MENU QUAN LY ====================
    private static void menuQuanLy(NhanVienQuanLy nvql) {
        int chon;
        do {
            System.out.println("\n--- MENU NHAN VIEN QUAN LY (" + nvql.getHoTen() + ") ---");
            System.out.println("1. Them Shipper moi");
            System.out.println("2. Sua thong tin Shipper");
            System.out.println("3. Xoa Shipper");
            System.out.println("4. Xem danh sach Shipper");
            System.out.println("5. Tao Don hang moi");
            System.out.println("6. Sua thong tin Don hang");
            System.out.println("7. Huy / Xoa Don hang");
            System.out.println("8. Xem danh sach Don hang");
            System.out.println("0. Quay lai menu chinh");
            chon = nhapSoNguyen("Chon chuc nang: ");

            switch (chon) {
                case 1 -> {
                    String ma = nhapChuoi("Ma Shipper: ");
                    String ten = nhapChuoi("Ho ten Shipper: ");
                    String sdt = nhapChuoi("So dien thoai (9-11 chu so): ");
                    String bienSo = nhapChuoi("Bien so xe: ");
                    Shipper sh = new Shipper(ma, ten, sdt, bienSo, "");
                    if (sh.kiemTraDuLieu()) {
                        nvql.getDanhSachShipper().add(sh);
                        nvql.themShipper();
                    } else {
                        System.out.println("Du lieu Shipper khong hop le (kiem tra lai SDT 9-11 so va thong tin trong)!");
                    }
                }
                case 2 -> {
                    String ma = nhapChuoi("Nhap ma Shipper can sua: ");
                    Shipper sh = timShipperTheoMa(nvql, ma);
                    if (sh == null) {
                        System.out.println("Khong tim thay Shipper ma: " + ma);
                    } else {
                        sh.setHoTen(nhapChuoi("Ho ten moi: "));
                        sh.setSoDienThoai(nhapChuoi("So dien thoai moi (9-11 chu so): "));
                        sh.setBienSoXe(nhapChuoi("Bien so xe moi: "));
                        nvql.suaShipper();
                    }
                }
                case 3 -> {
                    String ma = nhapChuoi("Nhap ma Shipper can xoa: ");
                    Shipper sh = timShipperTheoMa(nvql, ma);
                    if (sh == null) {
                        System.out.println("Khong tim thay Shipper ma: " + ma);
                    } else if (sh.coDonDangXuLy()) {
                        System.out.println("Shipper dang giao hang, khong the xoa!");
                    } else {
                        sh.setTrangThai("DaXoa");
                        nvql.xoaShipper();
                    }
                }
                case 4 -> nvql.xemDanhSachShipper();
                case 5 -> {
                    String ma = nhapChuoi("Ma Don hang: ");
                    String diaChi = nhapChuoi("Dia chi giao: ");
                    String nguoiNhan = nhapChuoi("Ten nguoi nhan: ");
                    String sdt = nhapChuoi("SDT nguoi nhan (9-11 chu so): ");
                    double tongTien = nhapSoThuc("Tong tien (VND > 0): ");
                    DonHang dh = new DonHang(ma, null, diaChi, nguoiNhan, sdt, tongTien, "");
                    if (dh.kiemTraDuLieu()) {
                        nvql.getDanhSachDonHang().add(dh);
                        nvql.taoDonHang();
                    } else {
                        System.out.println("Du lieu Don hang khong hop le (SDT phai 9-11 so va Tong tien > 0)!");
                    }
                }
                case 6 -> {
                    String ma = nhapChuoi("Nhap ma Don hang can sua: ");
                    DonHang dh = timDonHangTheoMa(nvql, ma);
                    if (dh == null) {
                        System.out.println("Khong tim thay Don hang ma: " + ma);
                    } else if ("DaGiao".equalsIgnoreCase(dh.getTrangThai())) {
                        System.out.println("Don hang da giao, khong the sua!");
                    } else {
                        dh.setDiaChiGiao(nhapChuoi("Dia chi giao moi: "));
                        dh.setTenNguoiNhan(nhapChuoi("Ten nguoi nhan moi: "));
                        dh.setSoDienThoaiNguoiNhan(nhapChuoi("SDT nguoi nhan moi (9-11 chu so): "));
                        dh.setTongTien(nhapSoThuc("Tong tien moi (> 0): "));
                        nvql.suaDonHang();
                    }
                }
                case 7 -> {
                    String ma = nhapChuoi("Nhap ma Don hang can huy/xoa: ");
                    DonHang dh = timDonHangTheoMa(nvql, ma);
                    if (dh == null) {
                        System.out.println("Khong tim thay Don hang ma: " + ma);
                    } else {
                        dh.xoaDonHang();
                        nvql.xoaDonHang();
                    }
                }
                case 8 -> nvql.xemDanhSachDonHang();
                case 0 -> { }
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    // ==================== MENU DIEU PHOI ====================
    private static void menuDieuPhoi(NhanVienQuanLy nvql, NhanVienDieuPhoi nvdp) {
        int chon;
        do {
            System.out.println("\n--- MENU NHAN VIEN DIEU PHOI (" + nvdp.getHoTen() + ") ---");
            System.out.println("1. Phan cong / Gan Shipper cho Don hang");
            System.out.println("2. Doi Shipper cho phan cong");
            System.out.println("3. Xem dieu phoi va theo doi tien do");
            System.out.println("4. Xem lich su don hang");
            System.out.println("5. Lap va in Hoa don (cho don DaGiao)");
            System.out.println("6. Xem Thong ke va Xuat Bao cao");
            System.out.println("0. Quay lai menu chinh");
            chon = nhapSoNguyen("Chon chuc nang: ");

            switch (chon) {
                case 1 -> {
                    String maPC = nhapChuoi("Ma phan cong: ");
                    String maDH = nhapChuoi("Ma Don hang can giao: ");
                    String maSH = nhapChuoi("Ma Shipper nhan don: ");

                    DonHang dh = timDonHangTheoMa(nvql, maDH);
                    Shipper sh = timShipperTheoMa(nvql, maSH);
                    if (dh == null || sh == null) {
                        System.out.println("Khong tim thay Don hang hoac Shipper!");
                    } else {
                        PhanCong pc = new PhanCong(maPC, null, "Phan cong moi");
                        pc.setDonHang(dh);
                        pc.setShipper(sh);
                        if (pc.kiemTraDieuKien()) {
                            nvdp.getDanhSachPhanCong().add(pc);
                            nvdp.ganShipper();
                            System.out.println("Da phan cong thanh cong!");
                        } else {
                            System.out.println("Khong du dieu kien (Shipper phai SanSang va DonHang phai ChoXuLy/DangGiao)!");
                        }
                    }
                }
                case 2 -> {
                    String maPC = nhapChuoi("Nhap ma phan cong can doi Shipper: ");
                    PhanCong pc = timPhanCongTheoMa(nvdp, maPC);
                    if (pc == null) {
                        System.out.println("Khong tim thay ma phan cong: " + maPC);
                    } else {
                        String maSHMoi = nhapChuoi("Nhap ma Shipper moi: ");
                        Shipper shMoi = timShipperTheoMa(nvql, maSHMoi);
                        if (shMoi == null || "DangGiao".equalsIgnoreCase(shMoi.getTrangThai())) {
                            System.out.println("Shipper moi khong ton tai hoac dang ban giao don khac!");
                        } else {
                            String lyDo = nhapChuoi("Ly do doi Shipper: ");
                            if (pc.getShipper() != null) {
                                pc.getShipper().setTrangThai("SanSang");
                            }
                            pc.setShipper(shMoi);
                            pc.setLyDoDoi(lyDo);
                            nvdp.doiShipper();
                            System.out.println("Da doi Shipper thanh cong!");
                        }
                    }
                }
                case 3 -> {
                    nvdp.dieuPhoiDonHang();
                    nvdp.theoDoiDonHang();
                }
                case 4 -> nvdp.xemLichSuDonHang();
                case 5 -> {
                    nvdp.lapHoaDon();
                    if (nvdp.getDanhSachHoaDon().isEmpty()) {
                        System.out.println("Chua co don hang nao o trang thai DaGiao de lap hoa don.");
                    } else {
                        for (HoaDon hd : nvdp.getDanhSachHoaDon()) {
                            hd.inHoaDon();
                        }
                    }
                }
                case 6 -> {
                    nvdp.xemThongKe();
                    nvdp.lapBaoCao();
                }
                case 0 -> { }
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    // ==================== MENU SHIPPER ====================
    private static void menuShipper(NhanVienQuanLy nvql) {
        String maSH = nhapChuoi("Nhap ma Shipper cua ban: ");
        Shipper sh = timShipperTheoMa(nvql, maSH);
        if (sh == null) {
            System.out.println("Khong tim thay Shipper ma: " + maSH);
            return;
        }

        int chon;
        do {
            System.out.println("\n--- MENU SHIPPER (" + sh.getHoTen() + " - " + sh.getTrangThai() + ") ---");
            System.out.println("1. Xem danh sach don hang duoc phan cong");
            System.out.println("2. Xac nhan da giao hang thanh cong");
            System.out.println("0. Quay lai menu chinh");
            chon = nhapSoNguyen("Chon chuc nang: ");

            switch (chon) {
                case 1 -> sh.xemDonHang();
                case 2 -> sh.xacNhanGiaoHang();
                case 0 -> { }
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    // ==================== HAM HO TRO TIM KIEM & NHAP LIEU ====================
    private static Shipper timShipperTheoMa(NhanVienQuanLy nvql, String ma) {
        for (Shipper s : nvql.getDanhSachShipper()) {
            if (s != null && s.getMaShipper().equalsIgnoreCase(ma.trim())) {
                return s;
            }
        }
        return null;
    }

    private static DonHang timDonHangTheoMa(NhanVienQuanLy nvql, String ma) {
        for (DonHang dh : nvql.getDanhSachDonHang()) {
            if (dh != null && dh.getMaDonHang().equalsIgnoreCase(ma.trim())) {
                return dh;
            }
        }
        return null;
    }

    private static PhanCong timPhanCongTheoMa(NhanVienDieuPhoi nvdp, String ma) {
        for (PhanCong pc : nvdp.getDanhSachPhanCong()) {
            if (pc != null && pc.getMaPC().equalsIgnoreCase(ma.trim())) {
                return pc;
            }
        }
        return null;
    }

    private static String nhapChuoi(String loiNhac) {
        System.out.print(loiNhac);
        return sc.nextLine();
        
    }

    private static int nhapSoNguyen(String loiNhac) {
        while (true) {
            try {
                System.out.print(loiNhac);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }

    private static double nhapSoThuc(String loiNhac) {
        while (true) {
            try {
                System.out.print(loiNhac);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le!");
            }
        }
    }
}
