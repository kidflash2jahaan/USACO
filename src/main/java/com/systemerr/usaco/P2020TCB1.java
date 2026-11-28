// 10/10

package com.systemerr.usaco;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class P2020TCB1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("triangles.in"));
        int N = scanner.nextInt();
        ArrayList<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            coordinates.add(new int[]{scanner.nextInt(), scanner.nextInt()});
        }

        int maxAreaTimes2 = 0;
        for (int i1 = 0; i1 < N - 1; i1++) {
            int x1 = coordinates.get(i1)[0];
            int y1 = coordinates.get(i1)[1];
            for (int i2 = i1 + 1; i2 < N; i2++) {
                int x2 = coordinates.get(i2)[0];
                int y2 = coordinates.get(i2)[1];

                boolean s12Xaxis = x1 == x2;
                boolean s12Yaxis = y1 == y2;
                if (s12Xaxis || s12Yaxis) {
                    for (int i3 = 0; i3 < N; i3++) {
                        if (i3 != i1 && i3 != i2) {
                            int x3 = coordinates.get(i3)[0];
                            int y3 = coordinates.get(i3)[1];

                            boolean s13Xaxis = x1 == x3;
                            boolean s13Yaxis = y1 == y3;

                            boolean s23Xaxis = x2 == x3;
                            boolean s23Yaxis = y2 == y3;

//                            System.out.print(x1);
//                            System.out.print(y1);
//                            System.out.print(x2);
//                            System.out.print(y2);
//                            System.out.print(x3);
//                            System.out.println(y3);

                            boolean validTriangle = (s12Xaxis && s13Yaxis) || (s12Yaxis && s13Xaxis) || (s12Xaxis && s23Yaxis) || (s12Yaxis && s23Xaxis);
                            if (validTriangle) maxAreaTimes2 = Math.max(maxAreaTimes2, Math.abs(x3 * y2 + y3 * x1 + y1 * x2 - y2 * x1 - y3 * x2 - x3 * y1));
                        }
                    }
                }
            }
        }

        PrintWriter printWriter = new PrintWriter("triangles.out");
        printWriter.print(maxAreaTimes2);
        printWriter.close();
    }
}
