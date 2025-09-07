package StudentClass;

public class StudentDatabase{
    private Student[] students;
    private int studentCount;

    public StudentDatabase() {
        this.students = new Student[100];
        this.studentCount = 0;
    }

    public void addStudent(Student student){
        students[studentCount] = student;
        studentCount++;
    }

    public Student findStudentById(int id){
        for(int i = 0; i < studentCount; i++){
            if(students[i].getStudentId() == id){
                return students[i];
            }
        }
        return null;
    }

    public Student findBestStudent() {
        if (studentCount == 0) {
            return null;
        }
        Student bestStudent = students[0];
        for (int i = 1; i < studentCount; i++) {
            if (students[i].getAverageGrade() > bestStudent.getAverageGrade()) {
                bestStudent = students[i];
            }
        }
        return bestStudent;
    }

    public void printAllStudents(){
        if (studentCount == 0) {
            System.out.println("В базе данных пока нет ни одного студента.");
            return;
        }
        for (int i = 0; i < studentCount; i++) {
            System.out.println(students[i]);
        }
    }
}