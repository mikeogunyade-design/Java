package studentgrading;

import java.util.List;

 public class Student {
     protected String name;
     protected String studentId;

     public Student(String name, String studentId){
         this.name = name;
         this.studentId = studentId;
     }

     public void inputMarks(){

     }

     public double calculateAverage(){
         return 0;
     }
     public boolean isPromotable(){
         return calculateAverage() >=  50;
     }
     public void printResult(){
         System.out.println("\n Result for "+ name + "----");
         System.out.println("ID " + studentId);
         System.out.println("Average Marks: " + calculateAverage());
         System.out.println("Prromotable: " + (isPromotable() ? "Yes" : "NO"));

     }

     public void add(List<Student> students) {
     }
 }

