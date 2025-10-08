// 원본
/*public class A11_RectSquare {
    public static void main(String[] args) {
        Rectangle r = new Square();

        System.out.println("[Before] " + r.getWidth() + ", " + r.getHeight());

        r.setWidth(10);
        System.out.println("[After setWidth(10)] " + r.getWidth() + ", " + r.getHeight());

        r.setHeight(5);
        System.out.println("[After setHeight(5)] " + r.getWidth() + ", " + r.getHeight());
    }
}

class Rectangle {
    private int width, height;

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public void setWidth(int w) { this.width = w; }
    public void setHeight(int h) { this.height = h; }
}

class Square extends Rectangle {
    @Override
    public void setWidth(int w) {

        super.setWidth(w);
        super.setHeight(w);
    }
    @Override
    public void setHeight(int h) {

        super.setHeight(h);
        super.setWidth(h);
    }
}
*/

// 리펙토링

 public class A11_RectSquare {
    public static void main(String[] args) {

        Rect r = new Rect(0, 0);
        r.setWidth(10);
        r.setHeight(5);
        System.out.println("[Rect] " + r.getWidth() + ", " + r.getHeight());

        SquareByComposition sq = new SquareByComposition(0);
        sq.setSide(10);
        System.out.println("[Square] " + sq.getWidth() + ", " + sq.getHeight());

        sq.setSide(5);
        System.out.println("[Square] " + sq.getWidth() + ", " + sq.getHeight());
    }
}

class Rect {
    private int width, height;

    public Rect(int w, int h) { this.width = w; this.height = h; }

    public int  getWidth()  { return width; }
    public int  getHeight() { return height; }

    public void setWidth(int w)  { this.width = w; }
    public void setHeight(int h) { this.height = h; }
}

class SquareByComposition {
    private final Rect r;

    public SquareByComposition(int side) {
        this.r = new Rect(side, side);
    }

    public void setSide(int side) {
        r.setWidth(side);
        r.setHeight(side);
    }

    public int getWidth()  { return r.getWidth(); }
    public int getHeight() { return r.getHeight(); }
}
