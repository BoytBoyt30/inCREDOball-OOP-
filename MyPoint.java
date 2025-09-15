class MyPoint {
    //Keith Justin C. Mandal lab 13
    private int x, y;

    public MyPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public MyPoint() {
        this.x = 0;
        this.y = 0;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof MyPoint) {
            MyPoint p = (MyPoint) obj;

            if (this.x == p.x && this.y == p.y) {
                return true;
            }
        }
        return false;
    }
}
