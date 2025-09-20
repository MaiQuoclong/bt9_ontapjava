package com.mycompany.bt9_ontapjava;

import java.util.ArrayList;
import java.util.Scanner;

public class QLMuon {
    private ArrayList<TheMuon> ds = new ArrayList<>();

    public void nhapDS() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so the muon: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin the muon thu " + (i + 1) + ":");
            TheMuon tm = new TheMuon();
            tm.nhap();
            ds.add(tm);
        }
    }

    public void hienThiDS() {
        System.out.println("\n--- Danh sach the muon ---");
        for (TheMuon tm : ds) {
            tm.hienThi();
        }
    }

    // In danh sách sinh viên có hạn trả vào ngày cuối tháng (giả sử "31")
    public void hienThiHanTraCuoiThang() {
        System.out.println("\n--- Danh sach sinh vien co han tra vao ngay cuoi thang ---");
        for (TheMuon tm : ds) {
            String hanTra = tm.getHanTra();
            if (hanTra.startsWith("30/") || hanTra.startsWith("31/")) {
                tm.hienThi();
            }
        }
    }
}
