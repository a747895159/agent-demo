package com.person.zb.buddy.test;

import com.person.zb.buddy.study.algo.NQueens;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class NQueensTest {

    @Test
    public void testCount() {
        Assertions.assertEquals(0L, NQueens.totalNQueens(0));
        Assertions.assertEquals(1L, NQueens.totalNQueens(1));
        Assertions.assertEquals(0L, NQueens.totalNQueens(2));
        Assertions.assertEquals(0L, NQueens.totalNQueens(3));
        Assertions.assertEquals(2L, NQueens.totalNQueens(4));
        Assertions.assertEquals(10L, NQueens.totalNQueens(5));
        Assertions.assertEquals(4L, NQueens.totalNQueens(6));
        Assertions.assertEquals(40L, NQueens.totalNQueens(7));
        Assertions.assertEquals(92L, NQueens.totalNQueens(8));
    }

    @Test
    public void testSolutionsShape() {
        List<List<String>> sols = NQueens.solveNQueens(4);
        Assertions.assertEquals(2, sols.size());
        for (List<String> board : sols) {
            Assertions.assertEquals(4, board.size());
            for (String row : board) {
                Assertions.assertEquals(4, row.length());
                long q = row.chars().filter(ch -> ch == 'Q').count();
                Assertions.assertEquals(1, q);
            }
        }
    }
}
