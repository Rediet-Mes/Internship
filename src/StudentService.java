import java.util.ArrayList;

public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
    }
    public Student findStudent(int id){
        for(Student student:students){
            if(student.getRegNo()==id){
                return student;
            }
        }
        return null;
    }
    public boolean updateStudent(int id, String name,Integer age,Double gpa){
        Student student = findStudent(id);
        if(student==null){
            return false;
        }
        else{
            if(name!=null){
                student.setName(name);
            }
            if(age!=null){
                student.setAge(age);
            }
            if(gpa!=null){
                student.setGpa(gpa);
            }
        }
        return true;
    }
    public boolean deleteStudent(int id){
        Student student=findStudent(id);
        if(student!=null){
            students.remove(student);
            return true;
        }
        return false;
    }
    public ArrayList<Student> viewAllStudents(){
        return students;
    }

}
