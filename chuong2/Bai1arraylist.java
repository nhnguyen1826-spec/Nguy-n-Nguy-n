package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Bai1arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<Integer>();

       
        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            ds.add(x);
        }

       
        System.out.println("Danh sach vua nhap la:");
        for (int i = 0; i < ds.size(); i++) {
            System.out.print(ds.get(i) + " ");
        }

        
        System.out.println("\nSo luong phan tu: " + ds.size());

        sc.close();
    }

}

class Bai2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> list = new ArrayList<>();

       
        System.out.print("Nhap so luong phan tu n: ");
        int n = scanner.nextInt();

        
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            double x = scanner.nextDouble();
            list.add(x);
        }

        System.out.println("\n1. Danh sach cac so thuc vua nhap:");
        for (double num : list) {
            System.out.print(num + "  ");
        }
        System.out.println();

        double tong = 0;
        for (double num : list) {
            tong += num;
        }
        System.out.println("2. Tong cac phan tu trong danh sach: " + tong);

       
        if (list.size() > 0) {
            double trungBinhCong = tong / list.size();
            System.out.println("3. Trung binh cong cua danh sach: " + trungBinhCong);
        } else {
            System.out.println("3. Danh sach rong, khong the tinh trung binh cong.");
        }

        scanner.close();
    }
}

class Bai3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> dsSinhVien = new ArrayList<>();

        
        System.out.print("Nhap so luong sinh vien can them (n): ");
        int n = scanner.nextInt();
        

       
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten sinh vien thu " + (i + 1) + ": ");
            String ten = scanner.nextLine().trim();
            dsSinhVien.add(ten);
        }

       
        System.out.println("\nDanh sach sinh vien:");
        if (dsSinhVien.isEmpty()) {
            System.out.println("(Danh sach trong)");
        } else {
            for (int i = 0; i < dsSinhVien.size(); i++) {
                System.out.println((i + 1) + ". " + dsSinhVien.get(i));
            }
        }

       
        System.out.println("TTong so sinh vien: " + dsSinhVien.size());

        scanner.close();
    }
}
    
class Bai4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        
        System.out.print("Nhập so luong so nguyen n: ");
        int n = scanner.nextInt();

        
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            list.add(scanner.nextInt());
        }

        
        Collections.sort(list);

        
        System.out.println("\nDanh sach sau khi sap xep tang dan:");
        System.out.println(list);

        
        Collections.sort(list, Collections.reverseOrder());

        
        System.out.println("\nDanh sach sau khi sap xep giam dan:");
        System.out.println(list);

        scanner.close();
    }
}
    
class Bai5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> dsTen = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== MENU QUAN LY DANH SACH HO TEN =====");
            System.out.println("1. Nhap danh sach ho va ten");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat danh sach");
            System.out.println("5. Tim va xoa ho ten nhap tu ban phim");
            System.out.println("6. Ket thuc");
            System.out.print("Chon chuc nang (1-6): ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Xoa ky tu xuong dong con sot

            switch (choice) {
                case 1:
                    dsTen.clear();
                    System.out.print("Nhap so luong nguoi: ");
                    int n = scanner.nextInt();
                    scanner.nextLine();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhap ho ten thu " + (i + 1) + ": ");
                        dsTen.add(scanner.nextLine().trim());
                    }
                    break;

                case 2:
                    xuatDanhSach("Danh sach vua nhap:", dsTen);
                    break;

                case 3:
                    ArrayList<String> dsNgauNhien = new ArrayList<>(dsTen);
                    Collections.shuffle(dsNgauNhien);
                    xuatDanhSach("Danh sach ngau nhien:", dsNgauNhien);
                    break;

                case 4:
                    Collections.sort(dsTen);
                    Collections.reverse(dsTen);
                    xuatDanhSach("Danh sach sap xep giam dan:", dsTen);
                    break;

                case 5:
                    if (dsTen.isEmpty()) {
                        System.out.println("Danh sach rong, khong co gi de xoa.");
                        break;
                    }
                    System.out.print("Nhap ho ten can tim va xoa: ");
                    String canXoa = scanner.nextLine().trim();
                    boolean daXoa = false;

                    for (int i = 0; i < dsTen.size(); i++) {
                        if (dsTen.get(i).equalsIgnoreCase(canXoa)) {
                            dsTen.remove(i);
                            daXoa = true;
                            break; // Ngat vong lap sau khi xoa phan tu dau tien khop
                        }
                    }

                    if (daXoa) {
                        System.out.println("Da xoa \"" + canXoa + "\" khoi danh sach.");
                    } else {
                        System.out.println("Khong tim thay ho ten can xoa.");
                    }
                    break;

                case 6:
                    System.out.println("Ket thuc chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le. Vui long chon tu 1 den 6.");
            }
        } while (choice != 6);

        scanner.close();
    }

    private static void xuatDanhSach(String tieuDe, ArrayList<String> list) {
        System.out.println("\n" + tieuDe);
        if (list.isEmpty()) {
            System.out.println("(Danh sach rong)");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }
}


