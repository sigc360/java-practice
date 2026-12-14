public class Program {
    public static void main(String[] args){
        new Program();
    }

    public Program(){
        Student student1 = new Student();
        student1.name = "Alex";
        student1.studentId = "S1001";
        student1.gpa = 3.8;

        Student student2 = new Student();
        student2.name = "Jordan";
        student2.studentId = "S1002";
        student2.gpa = 3.5;

        Course javaCourse = new Course();
        javaCourse.courseCode = "CS201";
        javaCourse.title = "Object-Oriented Programming";
        javaCourse.credits = 4;

        javaCourse.displayCourse();
        student1.displayInfo();
        student2.displayInfo();
    }
}