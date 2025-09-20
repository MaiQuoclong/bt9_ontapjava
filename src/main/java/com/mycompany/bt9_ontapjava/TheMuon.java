package com.mycompany.bt9_ontapjava;

import java.util.Scanner;

public class TheMuon extends SinhVien {
    private String soPhieuMuon;
    private String ngayMuon;
    private String hanTra;
    private String soHieuSach;

    // Constructor mặc định
    public TheMuon() {
        super();
    }

    // Constructor đầy đủ
    public TheMuon(String hoTen, String maSV, String ngaySinh, String lop,
                   String soPhieuMuon, String ngayMuon, String hanTra, String soHieuSach) {
        super(hoTen, maSV, ngaySinh, lop);
        this.soPhieuMuon = soPhieuMuon;
        this.ngayMuon = ngayMuon;
        this.hanTra = hanTra;
        this.soHieuSach = soHieuSach;
    }

    public void nhap() {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so phieu muon: ");
        soPhieuMuon = sc.nextLine();
        System.out.print("Nhap ngay muon (dd/mm/yyyy): ");
        ngayMuon = sc.nextLine();
        System.out.print("Nhap han tra (dd/mm/yyyy): ");
        hanTra = sc.nextLine();
        System.out.print("Nhap so hieu sach: ");
        soHieuSach = sc.nextLine();
    }

    public String getHanTra() {
        return hanTra;
    }

    public void hienThi() {
        super.hienThi();
        System.out.println(", So phieu muon: " + soPhieuMuon +
                           ", Ngay muon: " + ngayMuon +
                           ", Han tra: " + hanTra +
                           ", So hieu sach: " + soHieuSach);
    }
}
