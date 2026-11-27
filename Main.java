import java.io.*;

public class Main {

    static void copyFile(String src, String dst) throws IOException {
        FileReader fr = new FileReader(src);
        BufferedReader br = new BufferedReader(fr);
        PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(dst)));
        String line;
        while ((line = br.readLine()) != null) {
            pw.println(line);
        }
        br.close();
        pw.close();
    }

    static void makeFile(String name) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(name));
        int i = 0;
        while (i < 200000) {
            bw.write(«Строка номер « + i + «. Тестовые данные для проверки копирования.»);
            bw.newLine();
            i++;
        }
        bw.close();
    }

    public static void main(String[] args) throws Exception {
        makeFile(«file1.txt»);
        makeFile(«file2.txt»);

        // по очереди
        long start = System.currentTimeMillis();
        copyFile(«file1.txt», «copy1.txt»);
        copyFile(«file2.txt», «copy2.txt»);
        long seq = System.currentTimeMillis() - start;
        System.out.println(«Время последовательного копирования: « + seq + « мс»);

        // одновременно в двух потоках
        start = System.currentTimeMillis();
        CopyThread t1 = new CopyThread(«file1.txt», «copy1.txt»);
        CopyThread t2 = new CopyThread(«file2.txt», «copy2.txt»);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        long par = System.currentTimeMillis() - start;
        System.out.println(«Время параллельного копирования: « + par + « мс»);
    }
}

class CopyThread extends Thread {
    String src;
    String dst;

    CopyThread(String src, String dst) {
        this.src = src;
        this.dst = dst;
    }

    public void run() {
        try {
            Main.copyFile(src, dst);
        } catch (IOException e) {
            System.out.println(«Ошибка: « + e.getMessage());
        }
    }
}
