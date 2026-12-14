class Human{
    private  int age;
    private String name;
    public Human(int age,String name)
    {
        this.age=age;
        this.name=name;
    }
    public static void main (String[]args){
        Human obj=new Human(20,"pavan");
       obj.display();
    }

}