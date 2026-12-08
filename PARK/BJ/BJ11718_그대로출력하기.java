package BJ;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.util.*;

public class BJ11718_그대로출력하기 {
    public static void main (String[] args) throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    //StringTokenizer st = new StringTokenizer(br.readLine());
    StringBuilder sb = new StringBuilder();
    String text = "";
    while( ( text = br.readLine()) != null ) {
        sb.append(text).append("\n");
    }
    System.out.print(sb);
    }
}
