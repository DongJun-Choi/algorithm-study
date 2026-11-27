import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int room = 1;
        int layer = 1;

        while (n > room) {
            room += 6 * layer;
            layer++;
        }

        System.out.println(layer);
    }

}