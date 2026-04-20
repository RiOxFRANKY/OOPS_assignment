import java.util.Scanner;

class Instructor {
    private String name;
    private String phoneNumber;

    public void setInstructorData(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public void viewInstructorData() {
        System.out.println(name);
        System.out.println(phoneNumber);
    }
}

class TextBook {
    private String title;
    private String authorName;
    private String publisher;

    public void setTextBookData(String title, String authorName, String publisher) {
        this.title = title;
        this.authorName = authorName;
        this.publisher = publisher;
    }

    public void viewTextBookData() {
        System.out.println(title);
        System.out.println(authorName);
        System.out.println(publisher);
    }
}

class Course {
    private String courseName;
    private Instructor instructor;
    private TextBook textBook;

    public void setCourseData(String courseName, Instructor instructor, TextBook textBook) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.textBook = textBook;
    }

    public void viewCourseData() {
        System.out.println(courseName);
        instructor.viewInstructorData();
        textBook.viewTextBookData();
    }
}

public class p8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Instructor inst = new Instructor();
        String iName = sc.nextLine();
        String iPhone = sc.nextLine();
        inst.setInstructorData(iName, iPhone);
        
        TextBook tb = new TextBook();
        String tTitle = sc.nextLine();
        String tAuthor = sc.nextLine();
        String tPublisher = sc.nextLine();
        tb.setTextBookData(tTitle, tAuthor, tPublisher);
        
        Course c = new Course();
        String cName = sc.nextLine();
        c.setCourseData(cName, inst, tb);
        
        tb.viewTextBookData();
        inst.viewInstructorData();
        c.viewCourseData();
        
        sc.close();
    }
}
