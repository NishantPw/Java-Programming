
        System.out.println(name);
        System.out.println(Thread.currentThread().getPriority());
       
       Thread t=Thread.currentThread();
       t.setName("Physics wallah");
       t.setPriority(7);
       
        String name2 = Thread.currentThread().getName();
         System.out.println(name2);
        System.out.println(Thread.currentThread().getPriority());
       
    }
}