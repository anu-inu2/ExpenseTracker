public class Person {
    String name;
    String id;
    
    public Person(String name,String id){
        this.name= name;
        this.id= id;
    }

    public void info(){
        System.out.println("The person has the following info :\n"+ "name:" +name +"\n" + "id:"+id);
    }
}
