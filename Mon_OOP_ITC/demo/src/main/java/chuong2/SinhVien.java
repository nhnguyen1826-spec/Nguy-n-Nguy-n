5package chuong2;

import java.util.Scanner;

public class SinhVien {
   //6,7,8,9
    public static class SanPhamTieuDung {
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Ham tao 3 tham so
    public SanPhamTieuDung(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Ham tao 2 tham so
    public SanPhamTieuDung(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Getter
    public String getTenSp() {
        return tenSp;
    }

    public double getDonGia() {
        return donGia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    // Setter
    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Tinh thue nhap khau
    private double getThueThuNhap() {
        return donGia * 0.1;
    }

    // Xuat thong tin
    public void xuat() {
        System.out.println("Ten san pham: " + getTenSp());
        System.out.println("Don gia: " + getDonGia());
        System.out.println("Giam gia: " + getGiamGia());
        System.out.println("Thue nhap khau: " + getThueThuNhap());
    }

    // Main
    public static void main(String[] args) {
        SanPhamTieuDung sp1 = new SanPhamTieuDung("Laptop", 15000000, 500000);
        SanPhamTieuDung sp2 = new SanPhamTieuDung("Chuot", 200000);

        System.out.println("===== SAN PHAM 1 =====");
        sp1.xuat();

        System.out.println("\n===== SAN PHAM 2 =====");
        sp2.xuat();
    }
}
//10
public static class SinhVienHocluc {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;

    // Ham tao 4 tham so
    public SinhVienHocluc(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }

    // Ham tao khong tham so
    public SinhVienHocluc() {
    }

    // Getter
    public String getMaSinhVien() {
        return maSinhVien;
    }

    public String getHoTen() {
        return hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    // Setter
    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Tuoi khong hop le!");
        }
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0 && diemTrungBinh <= 10) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Diem khong hop le!");
        }
    }

    // Xep loai hoc luc
    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8) {
            return "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (diemTrungBinh >= 5) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    // Xuat thong tin
    public void xuat() {
        System.out.println("Ma sinh vien: " + getMaSinhVien());
        System.out.println("Ho ten: " + getHoTen());
        System.out.println("Tuoi: " + getTuoi());
        System.out.println("Diem trung binh: " + getDiemTrungBinh());
        System.out.println("Hoc luc: " + xepLoaiHocLuc());
    }

    // Main
    public static void main(String[] args) {
        SinhVienHocluc sv1 = new SinhVienHocluc(
            "SV001", "Nguyen Van An", 20, 8.5
        );

        SinhVienHocluc sv2 = new SinhVienHocluc(
            "SV002", "Tran Thi Hoa", 19, 6.0
        );

        System.out.println("===== SINH VIEN 1 =====");
        sv1.xuat();

        System.out.println("\n===== SINH VIEN 2 =====");
        sv2.xuat();
    }
}

//1
public static class Employee {
    String hoTen;
    String cccd;

    // Constructor
    public Employee() {
        hoTen = "";
        cccd = "";
    }

    // Phuong thuc nhap
    public void nhap() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap ho ten: ");
            hoTen = sc.nextLine();

            System.out.print("Nhap can cuoc cong dan: ");
            cccd = sc.nextLine();
        }
    }

    // Phuong thuc xuat
    public void xuat() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Can cuoc cong dan: " + cccd);
    }

    public static void main(String[] args) {
        Employee nv = new Employee();

        nv.nhap();
        nv.xuat();
    }
}
//2
public static class PhepTinh {
    int x, y;

    // Constructor co 2 tham so
    public PhepTinh(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Phuong thuc tinh tong
    public int tinhTong() {
        return x + y;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap x: ");
            int x = sc.nextInt();

            System.out.print("Nhap y: ");
            int y = sc.nextInt();

            PhepTinh pt = new PhepTinh(x, y);

            System.out.println("Tong 2 so la: " + pt.tinhTong());
        }
    }
}


//3
public static class Student {
    String ten;
    double diemToan, diemHoa;

    // Constructor co 3 tham so
    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    // Phuong thuc tinh diem trung binh
    public double tinhDTB() {
        return (diemToan + diemHoa) / 2;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap ten sinh vien: ");
            String ten = sc.nextLine();

            System.out.print("Nhap diem Toan: ");
            double diemToan = sc.nextDouble();

            System.out.print("Nhap diem Hoa: ");
            double diemHoa = sc.nextDouble();

            Student sv = new Student(ten, diemToan, diemHoa);

            System.out.println("Ten sinh vien: " + sv.ten);
            System.out.println("Diem trung binh: " + sv.tinhDTB());
        }
    }
}

//4
public static class HCN {
    int Dai;
    int Rong;

    // Constructor khong tham so
    public HCN() {
        Dai = 0;
        Rong = 0;
    }

    // Constructor co 2 tham so
    public HCN(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }

    // Phuong thuc nhap HCN
    public void nhap_hcn() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap chieu dai: ");
            Dai = sc.nextInt();

            System.out.print("Nhap chieu rong: ");
            Rong = sc.nextInt();
        }
    }

    // Phuong thuc tinh dien tich
    public int dien_tich() {
        return Dai * Rong;
    }

    // Phuong thuc kiem tra hinh vuong
    public void isSquare() {
        if (Dai == Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }

    public static void main(String[] args) {
        HCN hcn = new HCN();

        hcn.nhap_hcn();

        System.out.println("Dien tich HCN: " + hcn.dien_tich());

        hcn.isSquare();
    }
}


public static class SanPham {
    String tenSp;
    double donGia;
    double giamGia;

    // Phuong thuc nhap
    public void nhap() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Nhap ten san pham: ");
            tenSp = sc.nextLine();

            System.out.print("Nhap don gia: ");
            donGia = sc.nextDouble();

            System.out.print("Nhap giam gia: ");
            giamGia = sc.nextDouble();
        }
    }

    // Tinh thue nhap khau
    public double getThueNhapKhau() {
        return donGia * 10 / 100;
    }

    // Phuong thuc xuat
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        SanPham sp = new SanPham();

        sp.nhap();
        sp.xuat();
    }
}
}

