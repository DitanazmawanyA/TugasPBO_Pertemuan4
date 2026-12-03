package pertemuan_3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class no_2 {
    public static void main(String[] args) throws IOException {

        DataInputStream input = new DataInputStream(System.in);
        DataOutputStream output = new DataOutputStream(System.out);

        String nama;
        double totalBelanja;
        double diskon;
        double total;
        double bayar;
        double kembalian;

        output.writeBytes("Nama Belanja : ");
        output.flush();
        nama = input.readLine();

        output.writeBytes("Total Belanja : ");
        output.flush();
        totalBelanja = Double.parseDouble(input.readLine());

        output.writeBytes("Diskon (%) : ");
        output.flush();
        diskon = Double.parseDouble(input.readLine());

        total = totalBelanja - (totalBelanja * diskon / 100);

        output.writeBytes("Bayar : ");
        output.flush();
        bayar = Double.parseDouble(input.readLine());

        kembalian = bayar - total;

        output.writeBytes("\n===== HASIL PEMBELIAN =====\n");
        output.writeBytes("Nama Belanja : " + nama + "\n");
        output.writeBytes("Total        : " + total + "\n");
        output.writeBytes("Bayar        : " + bayar + "\n");
        output.writeBytes("Kembalian    : " + kembalian + "\n");

        output.flush();
    }
}