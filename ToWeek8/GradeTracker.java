package ToWeek8;

class Student
{
    String name;
    int age;
    int testScores[][] = new int[1][];
   
}
public class GradeTracker {
    public static void main(String[] b)
    {
        Student student1 = new Student();
        student1.name = "Memetaa";
        student1.age = 3;
        student1.testScores[0] = new int[3];
        student1.testScores[0][0] = 10;
        student1.testScores[0][1] = 70;
        student1.testScores[0][2] = 50;

        Student student2 = new Student();
        student2.name = "Santana";
        student2.age = 2000;
        student2.testScores[0] = new int[3];
        student2.testScores[0][0] = 100;
        student2.testScores[0][1] = 90;
        student2.testScores[0][2] = 95;


        Student student3 = new Student();
        student3.name = "Erina";
        student3.age = 73;
        student3.testScores[0] = new int[3];
        student3.testScores[0][0] = 100;
        student3.testScores[0][1] = 100;
        student3.testScores[0][2] = 80;

        Student students[] = new Student[3];
        students[0] = student1;
        students[1] = student2;
        students[2] = student3;


        
        
            for(Student n : students) 
            {
                System.out.println("Student : " + n.name.toUpperCase() + ", Age : " + n.age);
                for(int[] t : n.testScores)
                {   
                    for(int e : t)
                    {
                        System.out.print(e + " ");
                    }
                    System.out.println();
                }
            }
            
        
    }
    
}
