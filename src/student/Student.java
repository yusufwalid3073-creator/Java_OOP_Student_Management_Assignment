package student;

public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    private static int studentCount;


    public Student(int id,String name){
        this(id,name,0.0,0.0);
    }

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id=id;
        this.name=name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;

    }



    public static int getStudentCount() {
        return studentCount;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade<0||mathGrade>100){
            System.out.println("Invalid Grade...");
            return;
        }
        this.mathGrade = mathGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade<0||scienceGrade>100){
            System.out.println("Invalid Grade...");
            return ;
        }
        this.scienceGrade = scienceGrade;
    }
    public double getAverage(){
        return (scienceGrade+mathGrade)/2;

    }
    public String getStatus(){
        if (getAverage()<60){
            return "Fail";

        }
        return "Pass";
    }
    public void displayInfo(){
        System.out.println("Student ID : "+id+" Student Name : "+name+" Grade In Math is : "+mathGrade+" Grade In Science is : "+scienceGrade+" Average Is : "+getAverage()+" Status Is "+getStatus());
    }

}

