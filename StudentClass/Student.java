package StudentClass;

public class Student extends Person {
    int studentID;
    String major;
    int[] grades;
    static int nextID = 1;
    int gradeCount;

    Student(String firstName, String lastName, int age, String major){
        super(firstName, lastName, age);
        this.major = major;
        this.studentID = nextID++;
        this.grades = new int[10];
        this.gradeCount = 0;

    }

    public int getStudentId() {
        return studentID;
    }

    public String getMajor() {
        return major;
    }

    public void addGrade(int grade){
        if(gradeCount < grades.length){
            grades[gradeCount] = grade;
            gradeCount++;
        }else{
            System.out.println("Список оценок полон");
        }
    }

    public double getAverageGrade(){
        double AverageGrade = 0;
        if(grades.length > 0){
            for(int i = 0; i < grades.length; i++){
                AverageGrade += grades[i];
            }
        }else{
            return AverageGrade;
        }
        return AverageGrade/grades.length;
    }

    @Override
    public String toString() {
        return super.toString() + " | ID: " + studentID +
                ", специальность: " + major +
                ", средний балл: " + getAverageGrade();
    }
}
