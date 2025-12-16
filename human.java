class human{
int age;

void demo(){
age=20;
System.out.printf("this is base class");


}
class student extends human{


System.out.printf("this is derived class");

}

public static void main(String[] args){

    student s=new student();
    s.demo();
}











}