package oop.lsp;

public interface Flyable extends Moveable {
    // สืบทอดจาก Moveable ทำให้วัตถุที่เป็น Flyable ต้องเคลื่อนที่ได้ด้วย
    void fly();
}
