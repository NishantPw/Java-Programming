/**
 * prac
 */
public class prac {
public static void main(String[] args) {
    int num,num2;
    num=1;
    num2=0;
   
    int c=0;
    try{
        c=num/num2;

    }
    catch(Exception e){
System.out.println("Number can not divisile by zero");
    }
    System.out.println(c);
}
    
}