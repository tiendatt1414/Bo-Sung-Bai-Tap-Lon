import java.io.*;
import java.util.*;

class SinhVien implements Serializable {
    private static final long serialVersionUID = 1L;
    private String maSV;
    private String hoTen;
    private String lop;
    private String soDT;
    private String email;
    private String maPhong;

    public SinhVien(String maSV, String hoTen, String lop, String soDT, String email) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.lop = lop;
        this.soDT = soDT;
        this.email = email;
        this.maPhong = null;
    }

    public String getMaSV() { return maSV; }
    public String getHoTen() { return hoTen; }
    public String getLop() { return lop; }
    public String getSoDT() { return soDT; }
    public String getEmail() { return email; }
    public String getMaPhong() { return maPhong; }

    public void setHoTen(String v) { hoTen = v; }
    public void setLop(String v) { lop = v; }
    public void setSoDT(String v) { soDT = v; }
    public void setEmail(String v) { email = v; }
    public void setMaPhong(String v) { maPhong = v; }

    @Override
    public String toString() {
        return String.format("[%s] %s | Lop: %s | SDT: %s | Email: %s | Phong: %s",
                maSV, hoTen, lop, soDT, email, maPhong == null ? "Chua co" : maPhong);
    }
}

class Phong implements Serializable {
    private static final long serialVersionUID = 1L;
    private String maPhong;
    private int sucChua;
    private List<String> danhSachSV;

    public Phong(String maPhong, int sucChua) {
        this.maPhong = maPhong;
        this.sucChua = sucChua;
        this.danhSachSV = new ArrayList<>();
    }

    public String getMaPhong() { return maPhong; }
    public int getSucChua() { return sucChua; }
    public List<String> getDanhSachSV() { return danhSachSV; }
    public boolean isFull() { return danhSachSV.size() >= sucChua; }

    public boolean themSV(String maSV) {
        if (isFull()) return false;
        if (!danhSachSV.contains(maSV)) {
            danhSachSV.add(maSV);
            return true;
        }
        return false;
    }

    public boolean xoaSV(String maSV) {
        return danhSachSV.remove(maSV);
    }

    @Override
    public String toString() {
        return String.format("Phong %s | Suc chua: %d | So SV: %d",
                maPhong, sucChua, danhSachSV.size());
    }
}

class DuLieuKTX implements Serializable {
    private static final long serialVersionUID = 1L;
    Map<String, SinhVien> dsSinhVien = new HashMap<>();
    Map<String, Phong> dsPhong = new HashMap<>();
}

public class DnuDormManager {
    private static final String FILE_DATA = "dulieu_kytucxa.ser";
    private DuLieuKTX data;
    private Scanner sc = new Scanner(System.in);

    public DnuDormManager() {
        data = taiDuLieu();
        if (data == null) {
            data = new DuLieuKTX();
            taoMau();
        }
    }

    private void taoMau() {
        Phong p1 = new Phong("A101", 2);
        Phong p2 = new Phong("A102", 3);
        data.dsPhong.put(p1.getMaPhong(), p1);
        data.dsPhong.put(p2.getMaPhong(), p2);

        SinhVien sv1 = new SinhVien("SV001", "Nguyen Van A", "KTPM21", "0900000001", "a@example.com");
        SinhVien sv2 = new SinhVien("SV002", "Tran Thi B", "KTPM21", "0900000002", "b@example.com");

        data.dsSinhVien.put(sv1.getMaSV(), sv1);
        data.dsSinhVien.put(sv2.getMaSV(), sv2);
    }

    private DuLieuKTX taiDuLieu() {
        File f = new File(FILE_DATA);
        if (!f.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            System.out.println("Da tai du lieu.");
            return (DuLieuKTX) ois.readObject();
        } catch (Exception e) {
            System.out.println("Loi tai du lieu: " + e.getMessage());
        }
        return null;
    }

    private void luuDuLieu() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_DATA))) {
            oos.writeObject(data);
            System.out.println("Da luu.");
        } catch (Exception e) {
            System.out.println("Loi luu: " + e.getMessage());
        }
    }

    // ================== Quan ly Sinh Vien ==================
    private void themSV() {
        System.out.print("Nhap ma SV: ");
        String id = sc.nextLine();
        if (data.dsSinhVien.containsKey(id)) {
            System.out.println("Ton tai!");
            return;
        }
        System.out.print("Ho ten: ");
        String hoten = sc.nextLine();
        System.out.print("Lop: ");
        String lop = sc.nextLine();
        System.out.print("SDT: ");
        String sdt = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();

        SinhVien sv = new SinhVien(id, hoten, lop, sdt, email);
        data.dsSinhVien.put(id, sv);
        System.out.println("Da them: " + sv);
    }

    private void suaSV() {
        System.out.print("Nhap ma SV can sua: ");
        String id = sc.nextLine();
        SinhVien sv = data.dsSinhVien.get(id);

        if (sv == null) { System.out.println("Khong tim thay."); return; }

        System.out.print("Ho ten (" + sv.getHoTen() + "): ");
        String v = sc.nextLine();
        if (!v.isEmpty()) sv.setHoTen(v);

        System.out.print("Lop (" + sv.getLop() + "): ");
        v = sc.nextLine();
        if (!v.isEmpty()) sv.setLop(v);

        System.out.print("SDT (" + sv.getSoDT() + "): ");
        v = sc.nextLine();
        if (!v.isEmpty()) sv.setSoDT(v);

        System.out.print("Email (" + sv.getEmail() + "): ");
        v = sc.nextLine();
        if (!v.isEmpty()) sv.setEmail(v);

        System.out.println("Da cap nhat!");
    }

    private void xoaSV() {
        System.out.print("Nhap ma SV can xoa: ");
        String id = sc.nextLine();
        SinhVien sv = data.dsSinhVien.get(id);

        if (sv == null) { System.out.println("Khong tim thay."); return; }

        if (sv.getMaPhong() != null) {
            Phong p = data.dsPhong.get(sv.getMaPhong());
            if (p != null) p.xoaSV(id);
        }

        data.dsSinhVien.remove(id);
        System.out.println("Da xoa.");
    }

    private void danhSachSV() {
        data.dsSinhVien.values().forEach(System.out::println);
    }

    private void timSV() {
        System.out.print("Nhap tu khoa: ");
        String q = sc.nextLine().toLowerCase();
        data.dsSinhVien.values()
                .stream()
                .filter(s -> s.getMaSV().toLowerCase().contains(q) ||
                        s.getHoTen().toLowerCase().contains(q))
                .forEach(System.out::println);
    }

    // ================== Quan ly Phong ==================
    private void themPhong() {
        System.out.print("Ma phong: ");
        String id = sc.nextLine();
        System.out.print("Suc chua: ");
        int c = Integer.parseInt(sc.nextLine());
        data.dsPhong.put(id, new Phong(id, c));
        System.out.println("Da them phong.");
    }

    private void xoaPhong() {
        System.out.print("Nhap ma phong: ");
        String id = sc.nextLine();
        Phong p = data.dsPhong.get(id);

        if (p == null) { System.out.println("Khong tim thay."); return; }
        if (!p.getDanhSachSV().isEmpty()) {
            System.out.println("Phong dang co nguoi!");
            return;
        }
        data.dsPhong.remove(id);
        System.out.println("Da xoa phong.");
    }

    private void danhSachPhong() {
        data.dsPhong.values().forEach(p -> {
            System.out.println(p);
            p.getDanhSachSV().forEach(msv -> {
                System.out.println("  - " + msv);
            });
        });
    }

    private void timPhong() {
        System.out.print("Nhap ma phong: ");
        String id = sc.nextLine();
        Phong p = data.dsPhong.get(id);
        if (p == null) System.out.println("Khong tim thay");
        else System.out.println(p);
    }

    // ================== Gan phong ==================
    private void ganPhong() {
        System.out.print("Ma SV: ");
        String msv = sc.nextLine();
        SinhVien sv = data.dsSinhVien.get(msv);
        if (sv == null) { System.out.println("Khong co SV."); return; }

        System.out.print("Ma phong: ");
        String mp = sc.nextLine();
        Phong p = data.dsPhong.get(mp);
        if (p == null) { System.out.println("Khong co phong."); return; }

        if (p.isFull()) {
            System.out.println("Phong da day!");
            return;
        }

        if (sv.getMaPhong() != null) {
            Phong cu = data.dsPhong.get(sv.getMaPhong());
            if (cu != null) cu.xoaSV(msv);
        }

        p.themSV(msv);
        sv.setMaPhong(mp);
        System.out.println("Da gan phong.");
    }

    private void huyPhong() {
        System.out.print("Ma SV: ");
        String msv = sc.nextLine();
        SinhVien sv = data.dsSinhVien.get(msv);
        if (sv == null) return;
        if (sv.getMaPhong() == null) return;

        Phong p = data.dsPhong.get(sv.getMaPhong());
        if (p != null) p.xoaSV(msv);
        sv.setMaPhong(null);
        System.out.println("Da huy phong.");
    }

    // ================== MENU ==================
    private void menu() {
        while (true) {
            System.out.println("===== QUAN LY KTX (DNU DORM MANAGER) =====");
            System.out.println("1. Them SV");
            System.out.println("2. Sua SV");
            System.out.println("3. Xoa SV");
            System.out.println("4. Danh sach SV");
            System.out.println("5. Tim SV");
            System.out.println("10. Them phong");
            System.out.println("11. Xoa phong");
            System.out.println("12. Danh sach phong");
            System.out.println("13. Tim phong");
            System.out.println("20. Gan SV vao phong");
            System.out.println("21. Huy phong cua SV");
            System.out.println("30. Luu du lieu");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            String ch = sc.nextLine();
            switch (ch) {
                case "1": themSV(); break;
                case "2": suaSV(); break;
                case "3": xoaSV(); break;
                case "4": danhSachSV(); break;
                case "5": timSV(); break;
                case "10": themPhong(); break;
                case "11": xoaPhong(); break;
                case "12": danhSachPhong(); break;
                case "13": timPhong(); break;
                case "20": ganPhong(); break;
                case "21": huyPhong(); break;
                case "30": luuDuLieu(); break;
                case "0": luuDuLieu(); return;
                default: System.out.println("Sai lua chon!");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        new DnuDormManager().menu();
    }
}
