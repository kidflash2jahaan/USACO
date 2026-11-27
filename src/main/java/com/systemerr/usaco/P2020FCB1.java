// 10/10

package com.systemerr.usaco;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class P2020FCB1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("gymnastics.in"));
        int K = scanner.nextInt();
        int N = scanner.nextInt();
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();
        for (int k = 0; k < K; k++) {
            ArrayList<Integer> line = new ArrayList<>();
            for (int n = 0; n < N; n++) {
                line.add(scanner.nextInt());
            }
            lines.add(line);
        }

        int pairs = 0;
        for (int n1 = 1; n1 < N; n1++) {
            for (int n2 = n1 + 1; n2 <= N; n2++) {
                boolean isPair = true;
                for (int k = 1; k < K; k++) {
                    if (lines.get(0).indexOf(n1) > lines.get(0).indexOf(n2) != lines.get(k).indexOf(n1) > lines.get(k).indexOf(n2)) {
                        isPair = false;
                        break;
                    }
                }
                if (isPair) pairs++;
            }
        }

        System.out.println(lines);

        PrintWriter pw = new PrintWriter("gymnastics.out");
        pw.print(pairs);
        pw.close();
    }
}
