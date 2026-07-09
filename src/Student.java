public class Student {

    private int regNo;
    private String name;
    private int age;
    private double gpa;

    public Student(int regNo,String name,int age,double gpa){
        this.regNo=regNo;
        this.name=name;
        this.age=age;
        this.gpa=gpa;
    }

    public int getRegNo() {
        return regNo;
    }

    public void setRegNo(int regNo) {
        this.regNo = regNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public void displayInformation(){
        System.out.println("Student Details");
        System.out.println("===============");
        System.out.println("Student ID : "+getRegNo());
        System.out.println("Name : "+getName());
        System.out.println("Age : "+getAge());
        System.out.println("GPA : "+getGpa());
    }
}
