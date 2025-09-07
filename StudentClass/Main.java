package StudentClass;

import java.util.*;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StudentDatabase database = new StudentDatabase();
        while(true){
            System.out.println("Список доступных функций:");
            System.out.println("1: Добавить нового студента.\n" +
                    "\n" +
                    "2: Найти студента по ID.\n" +
                    "\n" +
                    "3: Показать всех студентов.\n" +
                    "\n" +
                    "4: Показать студента с лучшей успеваемостью.\n" +
                    "\n" +
                    "5: (Дополнительно) Зачислить студенту случайную оценку.\n" +
                    "\n" +
                    "6: Выход");
            int answer = scan.nextInt();
            scan.nextLine();
            switch (answer){
                case 1 -> {
                    System.out.println("Введите имя студента: ");
                    String firstName = scan.nextLine();
                    System.out.println("Введите фамилию студента: ");
                    String lastName = scan.nextLine();
                    System.out.println("Введите специальность студента: ");
                    String major = scan.nextLine();
                    System.out.println("Введите возраст студента: ");
                    int age = scan.nextInt();
                    scan.nextLine();
                    Student newStudent = new Student(firstName, lastName, age, major);
                    newStudent.addGrade(4);
                    newStudent.addGrade(4);
                    newStudent.addGrade(5);
                    database.addStudent(newStudent);
                    System.out.printf("Студент %s %s успешно добавлен", newStudent.getFirstName(), newStudent.getLastName());
                }
                case 2 -> {
                    System.out.println("Введите ID студента: ");
                    int findStudentById = scan.nextInt();
                    scan.nextLine();
                    Student findedStudent = database.findStudentById(findStudentById);
                    if (findedStudent != null){
                        System.out.println(findedStudent.toString());
                    }else{
                        System.out.println("Такого студента не существует");
                    }
                }
                case 3 -> {
                    database.printAllStudents();
                }
                case 4 -> {
                    Student best = database.findBestStudent();

                    if (best != null) {
                        System.out.println("Студент с лучшей успеваемостью:");
                        System.out.println(best);
                    } else {
                        System.out.println("В базе данных нет студентов для определения лучшего.");
                    }
                }
                case 5 -> {
                    System.out.println("Введите ID студента: ");
                    int findStudentById = scan.nextInt();
                    scan.nextLine();
                    Student findedStudent = database.findStudentById(findStudentById);
                    if (findedStudent != null){
                        findedStudent.addGrade(5);
                    }else{
                        System.out.println("Такого студента не существует");
                    }
                }
                case 6 -> {
                    System.out.println("Выход из системы");
                    return;
                }
                default -> {
                    System.out.println("Введите другое число от 1 до 6!!!");
                }
            }
        }
    }
}