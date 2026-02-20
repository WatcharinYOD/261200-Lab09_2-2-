package oop.lsp;

// คลาส Sparrow (นกกระจอก) เป็นนกที่บินได้
// จึง implements Flyable ซึ่งสืบทอดมาจาก Moveable
public class Sparrow implements Flyable {

    // การเคลื่อนที่ของนกกระจอก
    @Override
    public void move() {
        System.out.println("Sparrow hops and moves.");
    }

    // การบินของนกกระจอก
    @Override
    public void fly() {
        System.out.println("Sparrow is flying.");
    }

}
