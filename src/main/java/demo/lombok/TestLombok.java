package demo.lombok;

public class TestLombok
{
    public static void main(String[] args)
    {
        Student student = new Student();
        student.setId(589);
        student.setName("Jyothish R");
        student.setGender("male");
        student.setAge(21);
        student.setAddress("Kuppam");

        System.out.println(student);
    }
}
