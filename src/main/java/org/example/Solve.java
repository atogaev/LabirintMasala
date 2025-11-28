package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * @author Abduhoshim
 * @since 28/11/2025
 */
public class Solve {
    private int[][] maze;
    private int mazeWidth;
    private int mazeHeight;

    public Solve(int[][] maze) {
        this.maze = maze;
        this.mazeHeight = maze.length;
        this.mazeWidth = maze[0].length;
    }

    private static class Node {
        int x, y, distance;
        List<int[]> path;

        Node(int x, int y, int distance, List<int[]> path) {
            this.x = x;
            this.y = y;
            this.distance = distance;
            this.path = new ArrayList<>(path);
            this.path.add(new int[]{x, y});
        }
    }

    public int findShortestPath(Person start, Person end) {
        if (maze[start.y][start.x] == 1 || maze[end.y][end.x] == 1) {
            return -1;
        }

        Queue<Solve.Node> queue = new LinkedList<>();
        boolean[][] visited = new boolean[Labyrinth.y][Labyrinth.x];

        queue.add(new Solve.Node(start.x, start.y, 0, new ArrayList<>()));
        visited[start.y][start.x] = true;

        int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

        while (!queue.isEmpty()) {
            Solve.Node current = queue.poll();

            if (current.x == end.x && current.y == end.y) {
                System.out.println("Yo'l topildi!");
                printPath(current.path);
                return current.distance;
            }

            for (int[] dir : directions) {
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];

                if (isValid(newX, newY) && !visited[newY][newX] && maze[newY][newX] == 0) {
                    visited[newY][newX] = true;
                    queue.add(new Solve.Node(newX, newY, current.distance + 1, current.path));
                }
            }
        }

        return -1;
    }

    public void findShortestPathWithRoute(Person start, Person end) {
        int distance = findShortestPath(start, end);
        if (distance == -1) {
            System.out.println("Yo'l topilmadi!");
        } else {
            System.out.println("Eng qisqa yo'lning uzunligi: " + distance);
        }
    }

    private void printPath(List<int[]> path) {
        System.out.print("Yo'l: ");
        for (int[] pos : path) {
            System.out.print("(" + pos[0] + "," + pos[1] + ") ");
        }
        System.out.println();
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < mazeWidth && y >= 0 && y < mazeHeight;
    }
}
