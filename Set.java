class Set { //BIT VECTOR
    //Mandal Lab 12
    private int max;
    private boolean[] set;

    public Set(int max) {
        this.max = max;
        set = new boolean[max + 1];
    }
    public Set() {
        this(10);
    }
    public void add(int x) {
        if (x >= 0 && x <= max) {
            set[x] = true;
        }
    }
    public int cardinality() {
        int count = 0;
        for (int i = 0; i < set.length; i++) {
            if (set[i]) count++;
        }
        return count;
    }
    public void getIntersection(Set s1, Set s2) {
        for (int i = 0; i <= max; i++) {
            this.set[i] = s1.set[i] && s2.set[i];
        }
    }
    public void getDifference(Set s1, Set s2) {
        for  (int i = 0; i <= max; i++) {
            this.set[i] = s1.set[i] && !s2.set[i];
        }
    }
    public boolean areDisjoint(Set s) {
        for (int i = 0; i <= max; i++) {
            if (this.set[i] && s.set[i]) return false;
        }
        return true;
    }
    public boolean isSubset(Set s) {
        for (int i = 0; i <= max; i++) {
            if (this.set[i] && !s.set[i]) return false;
        }
        return true;
    }
    public void getUnion(Set s1, Set s2) {
        for (int i = 0; i <= max; i++) {
            this.set[i] = s1.set[i] || s2.set[i];
        }
    }
    public boolean isEmpty() {
        boolean empty = true;
        for (int i = 0; i < max; i++) {
            if (set[i]) return false;
        }
        return empty;
    }
    public void display(String s) {
        System.out.print(s + ": ");
        for (int i = 0; i < max; i++) {
            if (set[i]) System.out.print(i + " ");
        }
        System.out.println();
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < max; i++) {
            if (set[i]) s.append(i + " ");
        }
        return s.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Set)) return false;
        Set s = (Set) obj;
        if (this.max == s.max) return false;
        for (int i = 0; i < max; i++) {
            if (this.set[i] != s.set[i]) return false;
        }
        return true;
    }
}
