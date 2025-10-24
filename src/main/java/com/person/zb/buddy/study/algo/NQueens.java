package com.person.zb.buddy.study.algo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class NQueens {

    private NQueens() {}

    public static List<List<String>> solveNQueens(int n) {
        if (n <= 0) {
            return Collections.emptyList();
        }
        List<List<String>> solutions = new ArrayList<>();
        long allOnes = (n == 64) ? ~0L : ((1L << n) - 1L);
        backtrackEnumerate(n, 0, 0L, 0L, 0L, allOnes, new int[n], solutions);
        return solutions;
    }

    public static long totalNQueens(int n) {
        if (n <= 0) {
            return 0L;
        }
        long allOnes = (n == 64) ? ~0L : ((1L << n) - 1L);
        return backtrackCount(0L, 0L, 0L, allOnes);
    }

    private static void backtrackEnumerate(int n,
                                           int row,
                                           long cols,
                                           long diags,
                                           long antiDiags,
                                           long allOnes,
                                           int[] queenColsByRow,
                                           List<List<String>> out) {
        if (row == n) {
            out.add(buildBoard(n, queenColsByRow));
            return;
        }
        long free = allOnes & ~(cols | diags | antiDiags);
        while (free != 0) {
            long bit = free & -free;
            free -= bit;
            int col = Long.numberOfTrailingZeros(bit);
            queenColsByRow[row] = col;
            long nextCols = cols | bit;
            long nextDiags = ((diags | bit) << 1) & allOnes;
            long nextAntiDiags = (antiDiags | bit) >> 1;
            backtrackEnumerate(n, row + 1, nextCols, nextDiags, nextAntiDiags, allOnes, queenColsByRow, out);
        }
    }

    private static long backtrackCount(long cols, long diags, long antiDiags, long allOnes) {
        if (cols == allOnes) {
            return 1L;
        }
        long count = 0L;
        long free = allOnes & ~(cols | diags | antiDiags);
        while (free != 0) {
            long bit = free & -free;
            free -= bit;
            long nextCols = cols | bit;
            long nextDiags = ((diags | bit) << 1) & allOnes;
            long nextAntiDiags = (antiDiags | bit) >> 1;
            count += backtrackCount(nextCols, nextDiags, nextAntiDiags, allOnes);
        }
        return count;
    }

    private static List<String> buildBoard(int n, int[] queenColsByRow) {
        List<String> board = new ArrayList<>(n);
        for (int r = 0; r < n; r++) {
            char[] rowChars = new char[n];
            for (int c = 0; c < n; c++) {
                rowChars[c] = '.';
            }
            rowChars[queenColsByRow[r]] = 'Q';
            board.add(new String(rowChars));
        }
        return board;
    }
}
