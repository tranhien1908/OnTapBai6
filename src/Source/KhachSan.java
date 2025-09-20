package Source;
import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {

    private ArrayList<KhachTro> ds;

    public KhachSan(){
        ds = new ArrayList<>();
    }

    public void themKhachTro(KhachTro kt){
        ds.add(kt);
    }

    public void nhapDanhSach(Scanner sc){
        System.out.print("Nhap so luong khach tro: ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0; i<n; i++){
            System.out.println("Nhap thong tin khach tro thu " + (i+1) + ":");
            KhachTro kt = new KhachTro();
            kt.nhapThongTin(sc);
            themKhachTro(kt);
        }
    }

    public void hienThiDanhSach(){
        System.out.println("Danh sach khach tro:");
        for(KhachTro kt : ds){
            kt.hienThiThongTin();
            System.out.println("---------------------");
        }
    }

    public double tinhTongTien(int CMND){
        double tongTien = 0;
        for(KhachTro kt : ds){
            if(kt.getCMND() == CMND){
                tongTien += kt.getSoNgayTro() * kt.getGiaPhong();
            }
        }
        return tongTien;
    }
}