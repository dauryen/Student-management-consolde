package org.example;

public class Student {
    int id;
    String name;
    int age;
    String email;

    Student(int id, String name, int age, String email){
        this.id=id;
        this.name=name;
        this.age=age;
        this.email=email;

    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getEmail(){
        return email;
    }

}
