class launch{
    private String name;
    private int age;
    private int roll;

     public void setAge(int age) {
        this.age = age;
    }
    public void setName(String name){
this.name=name;
    }
    public void setRoll(int roll){
        this.roll=roll;
    }
        public String getName(){
            return name;
        }
    public int getAge(){
        return age;
    }
    public int getRoll(){
        return roll;
    }

}


public class Demo4 {
    public static void main(String[] args) {
        launch obj=new launch();
        obj.setName("Nishant");
        obj.setAge(21);
        obj.setRoll(25);

        System.out.println("First name of person:  "+obj.getName());
        System.out.println("Age of the person:  "+obj.getAge());
        System.out.println("Roll No in college:  "+ obj.getRoll());
    }
}
