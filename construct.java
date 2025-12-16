class student {
    private String name;
    private int age;

    student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getname() {
        return name;
    }

    public void setname(String name) {
        this.name = name;
    }

    public int getage() {
        return age;

    }

    public void setage(int age) {
        this.age = age;
    }

}

class construct {
    public static void main(String[] args) {
        student obj = new student("chetan", 25);

        String name = obj.getname();
        System.out.println(name);
        int age = obj.getage();
        System.out.println(age);

    }

}