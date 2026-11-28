// 10/10

package com.systemerr.usaco;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class P2017TCB2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("circlecross.in"));
        String input = scanner.nextLine();

        ArrayList<String> cowsOut = new ArrayList<>();
        int matchingPairsCount = 0;
        for (char c : input.toCharArray()) {
            String cString = String.valueOf(c);
            if (cowsOut.contains(cString)) {
                matchingPairsCount += cowsOut.size() - cowsOut.indexOf(cString) - 1;
                cowsOut.remove(cString);
            } else {
                cowsOut.add(cString);
            }
//            System.out.println(cowsOut);
//            System.out.println(matchingPairsCount);
        }

        PrintWriter printWriter = new PrintWriter("circlecross.out");
        printWriter.print(matchingPairsCount);
        printWriter.close();
    }
}
