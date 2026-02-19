/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guillermoraine.setacademic;

/**
 *
 * @author Guillermo-Lo
 */
public class Student {
    private int age;
    private String name;
    
    public void setAge(int age){
        this.age = age;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public void setDetails(){
        System.out.println("This student username is " + name + " and the students age is " + age );
        
    }
    
   
    
}
