package identifier;
public class StudentInfo {

    public String showStudentInfo(String name, int age, double gpa) {
    //showStudentInfo menerima name, age, dan gpa.
        return "Name: " + name + "\n" + // Menampilkan nama
               "Age : " + age + "\n" + // Menampilkan umur
               "GPA : " + gpa + "\n"; // Menggabungkan variabel gpa (double) ke string akan menghasilkan 3.50 menjadi 3.5
    }
}
