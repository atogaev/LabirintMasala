package org.example;

/**
 * @author Abduhoshim
 * @since 27/11/2025
 */
public class Labyrinth {

    public static int[][] labyrinth = {
            {0, 1, 0, 0},
            {0, 0, 0, 1},
            {1, 0, 1, 0},
            {0, 0, 0, 0}
    };

    public static int x = labyrinth.length;
    public static int y = labyrinth[0].length;
}
