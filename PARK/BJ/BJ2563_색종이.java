package BJ;

import java.io.*;
import java.util.*;
public class BJ2563_색종이 {

    public static void main (String[] args) throws Exception{

    int size, result = 0;
    int[][] map = new int [101][101];

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    size = Integer.parseInt(br.readLine());


    StringTokenizer st;

    for(int i = 0; i< size; i++){
        st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());

        for(int r = x; r< x+10; r++){
            for(int c = y; c<y+10; c++){
                map[r][c]++;
            }
        }


    }
    for(int r = 1; r< 101; r++){
         for(int c = 1; c<101; c++){
             if(map[r][c]!=0)
             result ++;
         }
    }
    System.out.print(result);
    }
}
