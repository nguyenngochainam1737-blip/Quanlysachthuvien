package bttuan10;
public abstract class shape {
    private String color;
    public shape(){};
    public shape(String color){
        this.color = color;
    };  
public String getcolor(){
    return color;
}
public void setcolor(String color){
    this.color = color;
}   
public abstract double getarea();
@Override
public String toString() {
    return "color: " + color;
}
}