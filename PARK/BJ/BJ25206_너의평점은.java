package BJ;

import java.io.*;
import java.util.*;

public class BJ25206_너의평점은 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        Map<String,Float> score = new HashMap(){};
        score.put("A+",4.5f);
        score.put("A0",4.0f);
        score.put("B+",3.5f);
        score.put("B0",3.0f);
        score.put("C+",2.5f);
        score.put("C0",2.0f);
        score.put("D+",1.5f);
        score.put("D0",1.0f);
        score.put("F",0.0f);
        String text = "";
        float sbject = 0;
        float point = 0;
        while( (text = br.readLine()) != null ){
            if (text.isBlank()) {
                continue;
            }
            st = new StringTokenizer(text);

            st.nextToken(); // 과목명
            float tmp = Float.parseFloat(st.nextToken());
            String tmpS = st.nextToken();

            if (tmpS.equals("P")) continue;
            //학점
            sbject += tmp;
            //점수
            point += score.get(tmpS)*tmp;
        }

        System.out.print(point/sbject);
        System.out.printf("%.6f%n", point / sbject);
    }
}
