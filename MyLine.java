class MyLine {
    //Keith Justin Mandal Lab 14
    private MyPoint p1;
    private MyPoint p2;

    public MyLine() {
        p1 = new MyPoint();
        p2 = new MyPoint();
    }

    public MyLine(MyPoint p1, MyPoint p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public MyLine(int x1, int y1, int x2, int y2) {
        this.p1 = new MyPoint(x1, y1);
        this.p2 = new MyPoint(x2, y2);
    }

    public MyPoint getPoint1() {
        return p1;
    }
    public MyPoint getPoint2() {
        return p2;
    }

    public double distance() {
        double distance;
        int x1 = p1.getX(), y1 = p1.getY(), x2 = p2.getX(), y2 = p2.getY();
        distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        return distance;
    }

    public void display() {
        System.out.println("[(" + p1.getX() + ", " + p1.getY() + "), (" + p2.getX() + ", " + p2.getY() + ")]");
    }
}
