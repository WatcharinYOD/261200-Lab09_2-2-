package oop.lsp;

public class Main {

    public static void makeBirdMove(Moveable bird) {
        bird.move(); // เมธอดสำหรับให้วัตถุที่เป็น Moveable เคลื่อนที่ได้และรับได้ทั้งนกที่บินได้และบินไม่ได้
    }

    public static void makeBirdFly(Flyable bird) {
        bird.fly(); // เมธอดสำหรับนกที่สามารถบินได้เท่านั้น (Flyable)
    }

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow();
        Eagle eagle = new Eagle();
        Penguin penguin = new Penguin();
        Ostrich ostrich = new Ostrich();

        // เก็บนกทั้งหมดในรูปแบบ Moveable
        Moveable[] birds = { sparrow, eagle, penguin, ostrich };

        System.out.println(" - All birds moving -");
        // ให้นกทุกตัวเคลื่อนที่
        for (Moveable bird : birds) {
            bird.move();
        }

        System.out.println("\n - Flyable used as Moveable -");

        // แสดงว่า Flyable สามารถใช้แทน Moveable ได้ (LSP)
        makeBirdMove(sparrow);
        makeBirdMove(eagle);

        System.out.println("\n- Flying birds -");

        // เก็บเฉพาะนกที่บินได้
        Flyable[] flyingBirds = { sparrow, eagle };

        //ให้นกที่บินได้ทำการบิน
        for (Flyable bird : flyingBirds) {
            bird.fly();
        }

    }
}