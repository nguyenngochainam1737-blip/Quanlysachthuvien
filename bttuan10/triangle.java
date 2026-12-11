package bttuan10;

public class triangle extends shape {
    private int base, height;
    private triangle() {};
    public triangle(String color,int base,int height){ 
        super(color);
        this.base = base;
        this.height = height;
    }
public int getBase() {
        return base;
    }

public void setBase(int base) {
        this.base = base;
    }
public int getHeight() {
        return height;
    }
public void setHeight(int height) {
        this.height = height;
    }
@Override
public double getArea() {
    return 0.5 * base * height;
}
public String toString() {
    return "triangle base: " + getBase() + ", height: " + getHeight() + ", color: " + getColor() + ", area: " + getArea() + "]" ;
}
}