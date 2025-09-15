class Rectangle {
    //Mandal lab 10
    private double width, length;

    public Rectangle() {
        this.width = 1;
        this.length = 1;
    }

    public void setLength(double length) {
        if (length >= 0.0 && length < 20.0) {
            this.length = length;
        } else System.out.println("invalid value: " + length + " (Enter: 20 > length >= 0.0)");
    }
    public void setWidth(double width) {
        if (width >= 0.0 && width < 20.0) {
            this.width = width;
        } else  System.out.println("invalid value: " + width + " (Enter: 20 > width >= 0.0)");
    }
    public double getLength() {
        return length;
    }
    public double getWidth() {
        return width;
    }
    public double getArea() {
        return length * width;
    }
    public double getPerimeter() {
        return 2 * (length + width);
    }

}
