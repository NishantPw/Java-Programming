interface Nagpur{
    void time();
}

class wardha implements Nagpur{

    public void time(){
        System.out.println("Bus time are after 1hour in per day and faster bus ticket is high in wardha route");
    }
}

class kon implements Nagpur{
    public void time(){
        System.out.println("bus at 12pm,3pm,and,6pm in kondali route and ticket is at minimum");
    }
}

class talegaon{
    
    public void bustime(Nagpur wd) {
       // kon ob=new kon();
       System.out.println("there will be two route to going to the talegaon");
       wd.time();
       //
      
    }
    
    public void bustie(Nagpur ob)
    {
ob.time();
    }
    

}


public class Demo98 {
    public static void main(String[] args) {
        talegaon tl=new talegaon();
        Nagpur ob=new kon();
        
        Nagpur wd=new wardha();
       tl.bustime(wd);
       tl.bustime(ob);
    }
}
