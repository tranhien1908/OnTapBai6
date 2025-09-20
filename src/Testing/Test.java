package Testing;

import java.util.Scanner;
import Source.KhachSan;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        KhachSan ql = new KhachSan();

        ql.nhapDanhSach(sc);
        ql.hienThiDanhSach();
        System.out.print("Nhap CMND khach tro de tinh tong tien: ");
        int CMND = sc.nextInt();
        double tongTien = ql.tinhTongTien(CMND);
        System.out.println("Tong tien khach tro co CMND " + CMND + " la: " + tongTien);
    }

    //Mã Sv: 23115053122312
}
