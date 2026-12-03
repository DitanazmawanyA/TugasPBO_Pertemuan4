package pertemuan_3;

import java.util.Scanner;

public class no_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String npm, nama, alamat, jabatan;
        double gajiPokok, tunjanganJabatan, tunjanganIstri, tunjanganAnak;
        double totalGaji, pajak, gajiBersih;

        System.out.print("Nomor Induk Karyawan : ");
        npm = input.nextLine();

        System.out.print("Nama Karyawan        : ");
        nama = input.nextLine();

        System.out.print("Alamat               : ");
        alamat = input.nextLine();

        System.out.print("Jabatan              : ");
        jabatan = input.nextLine();

        System.out.print("Gaji Pokok           : ");
        gajiPokok = input.nextDouble();

        System.out.print("Tunjangan Jabatan    : ");
        tunjanganJabatan = input.nextDouble();

        System.out.print("Tunjangan Istri      : ");
        tunjanganIstri = input.nextDouble();

        System.out.print("Tunjangan Anak       : ");
        tunjanganAnak = input.nextDouble();

        totalGaji = gajiPokok + tunjanganJabatan
                + tunjanganIstri + tunjanganAnak;

        pajak = 0.10 * (gajiPokok + tunjanganJabatan + tunjanganIstri);

        gajiBersih = totalGaji - pajak;

        System.out.println("\n===== DATA KARYAWAN =====");
        System.out.println("Nomor Induk       : " + npm);
        System.out.println("Nama              : " + nama);
        System.out.println("Alamat            : " + alamat);
        System.out.println("Jabatan           : " + jabatan);
        System.out.println("Gaji Pokok        : " + gajiPokok);
        System.out.println("Tunjangan Jabatan : " + tunjanganJabatan);
        System.out.println("Tunjangan Istri   : " + tunjanganIstri);
        System.out.println("Tunjangan Anak    : " + tunjanganAnak);
        System.out.println("Total Gaji        : " + totalGaji);
        System.out.println("Pajak Penghasilan : " + pajak);
        System.out.println("Gaji Bersih       : " + gajiBersih);
    }
}

