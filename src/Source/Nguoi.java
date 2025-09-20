package Source;
import java.util.Date;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Nguoi {
    protected String hoTen;
    protected Date ngaySinh;
    protected int CMND;

    public Nguoi(){

    }

    public Nguoi(String hoTen, Date ngaySinh, int CMND) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.CMND = CMND;
    }

    public void nhapThongTin(Scanner sc){
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
        String ngaySinhStr = sc.nextLine();
        try {
            ngaySinh = new SimpleDateFormat("dd/MM/yyyy").parse(ngaySinhStr);
        } catch (ParseException e) {
            System.out.println("Ngay sinh khong hop le. Vui long nhap lai.");
            ngaySinh = null;
        }
        System.out.print("Nhap CMND: ");
        CMND = sc.nextInt();
        sc.nextLine();
    }

    public void hienThiThongTin(){
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("CMND: " + CMND);
    }
}