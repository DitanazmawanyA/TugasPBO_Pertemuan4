package pertemuan_6;

class Proses extends Thread {

    public void run() {
        System.out.println("Thread sedang berjalan");
    }
}

public class no_7 {
     public static void main(String[] args) {

        Proses proses = new Proses();

        proses.start();
    }
}
