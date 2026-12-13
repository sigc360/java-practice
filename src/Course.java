public class Course {
    String courseCode;
    String title;
    int credits;

    public void displayCourse() {
        System.out.println(courseCode + ": " + title + " (" + credits + " credits)");
    }
}
