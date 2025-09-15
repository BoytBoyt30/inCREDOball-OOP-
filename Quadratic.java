public class Quadratic {
    //Mandal lab 11
    private int a, b, c;
    private String name;

    public Quadratic(int a, int b, int c, String name) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.name = name;
    }
    public Quadratic() {}
    public void setA(int a) {
        this.a = a;
    }
    public void setB(int b) {
        this.b = b;
    }
    public void setC(int c) {
        this.c = c;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getA() {
        return a;
    }
    public int getB() {
        return b;
    }
    public int getC() {
        return c;
    }
    public String getName() {
        return name;
    }
    public double discriminant() {
        return b * b - 4 * a * c;
    }
    public double firstRoot() {
        return (-b + Math.sqrt(discriminant())) / (2 * a);
    }
    public double secondRoot() {
        return (-b - Math.sqrt(discriminant())) / (2 * a);
    }
    public boolean isImaginary() {
        return (discriminant() < 0);
    }
    public boolean isPerfectSquare() {
        return (firstRoot() == secondRoot());
    }
    public void addQuadratic(Quadratic q1) {
        this.a += q1.getA();
        this.b += q1.getB();
        this.c += q1.getC();
    }
    public void addQuadratic(Quadratic q1, Quadratic q2) {
        this.a = q1.getA() + q2.getA();
        this.b = q1.getB() + q2.getB();
        this.c = q1.getC() + q2.getC();
    }
    public void subQuadratic(Quadratic q1) {
        this.a -= q1.getA();
        this.b -= q1.getB();
        this.c -= q1.getC();
    }
    public void subQuadratic(Quadratic q1, Quadratic q2) {
        this.a = q1.getA() - q2.getA();
        this.b = q1.getB() - q2.getB();
        this.c = q1.getC() - q2.getC();
    }

    @Override
    public String toString() {
        return String.format("%s: %dx^2 + %dx + %d", name, a, b, c);

    }
    @Override
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        if(!(obj instanceof Quadratic))
            return false;
        Quadratic q = (Quadratic)obj;
        return this.a == q.a && this.b == q.b && this.c == q.c;
    }
    public Quadratic derivative() {
        Quadratic q = new Quadratic();
        q.a = this.a * 2;
        q.b = this.b;
        q.c = 0;
        q.name = this.name;
        return q;
    }
    public int getValue(int x){
        return a * (x * x) + b * x + c;
    }
}
