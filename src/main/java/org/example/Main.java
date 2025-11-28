package org.example;

public class Main {
    public static void main(String[] args) {

        Solve solve = new Solve(Labyrinth.labyrinth);


        Person start = new Person(0, 0);
        Person end = new Person(3, 3);

        System.out.println("Boshlang'ich: (" + start.x + "," + start.y + ")");
        System.out.println("Chiqish: (" + end.x + "," + end.y + ")");
        System.out.println();

        solve.findShortestPathWithRoute(start, end);
    }
}