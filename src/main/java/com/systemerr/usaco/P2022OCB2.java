// 12/12

package com.systemerr.usaco;

import java.util.ArrayList;
import java.util.Scanner;

public class P2022OCB2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        ArrayList<Integer> pValues = new ArrayList<>();
        ArrayList<Boolean> GValues = new ArrayList<>();
        for (int n = 0; n < N; n++) {
            GValues.add(scanner.next().charAt(0) == 'G');
            pValues.add(scanner.nextInt());
        }
        int minLiars = N;
        for (Integer p : pValues) {
            int liars = 0;
            for (int n = 0; n < N; n++) {
                int pTemp = pValues.get(n);
                if ((GValues.get(n) && p < pTemp) || (!GValues.get(n) && p > pTemp)) liars++;
            }
            minLiars = Math.min(minLiars, liars);
        }
        System.out.println(minLiars);
    }
}
