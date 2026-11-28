// 10/10

package com.systemerr.usaco;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class P2017OCB2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("cownomics.in"));

        int N = scanner.nextInt();
        int M = scanner.nextInt();
        ArrayList<char[]> spottyGenomes = new ArrayList<>();
        ArrayList<char[]> plainGenomes = new ArrayList<>();
        for (int i = 0; i < N; i++) spottyGenomes.add(scanner.next().toCharArray());
        for (int i = 0; i < N; i++) plainGenomes.add(scanner.next().toCharArray());

        int nonMutationCount = 0;
        for (int i = 0; i < M; i++) {
            ArrayList<Character> spottyLettersAtPosition = new ArrayList<>();
            ArrayList<Character> plainLettersAtPosition = new ArrayList<>();
            for (int j = 0; j < N; j++) {
                if (!spottyLettersAtPosition.contains(spottyGenomes.get(j)[i])) {
                    spottyLettersAtPosition.add(spottyGenomes.get(j)[i]);
                }
                if (!plainLettersAtPosition.contains(plainGenomes.get(j)[i])) {
                    plainLettersAtPosition.add(plainGenomes.get(j)[i]);
                }
            }


            for (Character c : plainLettersAtPosition) {
                if (spottyLettersAtPosition.contains(c)) {
                    nonMutationCount++;
                    break;
                }
            }
        }

        int possibleMutationCount = M - nonMutationCount;
        System.out.println(possibleMutationCount);

        PrintWriter pw = new PrintWriter("cownomics.out");
        pw.print(possibleMutationCount);
        pw.close();
    }
}
