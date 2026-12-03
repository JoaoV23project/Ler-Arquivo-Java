import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.FileInputStream;

public class LerArquivo {
    public static void main(String[] args) throws IOException {
        InputStream is = new FileInputStream("teste.txt");
        InputStreamReader isr = new InputStreamReader(is);
        BufferedReader br = new BufferedReader(isr);
        String s;
        s = br.readLine();
        System.out.println(s);
        while (s != null) {
            System.out.println(s);
            s = br.readLine();
        }
        br.close();
    }
}