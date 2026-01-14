package classandobjects;

class student{
    int marks;
    String name;
    int rollno;
}
public class arrobj {
    public static void main(String[] args) {
        student s1=new student();
        s1.marks=100;
        s1.name="harsh";
        s1.rollno=100;

        student s2=new student();
        s2.marks=90;
        s2.name="harshi ";
        s2.rollno=101;

        student s3=new student();
        s3.marks=80;
        s3.name="harsha ";
        s3.rollno=102;

        student students[] =new student[3];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;

        for(student n: students){
            System.out.println(n.name+" : "+n.rollno);
        }

    }
}
