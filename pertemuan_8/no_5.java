package pertemuan_8;

public class no_5 {

    int panjangLuar;
    int lebarLuar;
    int panjangDalam;
    int lebarDalam;

    public no_5(int panjangLuar, int lebarLuar,
                int panjangDalam, int lebarDalam) {

        this.panjangLuar = panjangLuar;
        this.lebarLuar = lebarLuar;
        this.panjangDalam = panjangDalam;
        this.lebarDalam = lebarDalam;
    }

    public int hitungLuas() {
        int luasLuar = panjangLuar * lebarLuar;
        int luasDalam = panjangDalam * lebarDalam;

        return luasLuar - luasDalam;
    }

    public static void main(String[] args) {

        no_5 bidang = new no_5(10, 5, 8, 4);

        System.out.println("Luas bidang hitam = "
                + bidang.hitungLuas());
    }
}
