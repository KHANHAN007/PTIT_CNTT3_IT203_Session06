public class Student {
    private String mSV;
    private String name;
    private int year;
    private double diemTB;

    public Student (String mSv, String name, int year, double diemTB){
        this.mSV = mSv;
        this.name = name;
        this.year = year;
        this.diemTB = diemTB;
    }

    public void displayInfo(){
        System.out.println("Mã SV: " + mSV);
        System.out.println("Họ tên: " + name);
        System.out.println("Năm sinh: " + year);
        System.out.println("Điểm TB: " + diemTB);
        System.out.println("----------------------");
    }

    static void main() {
        Student student1 = new Student("101", "", 2000, 8.5);
        Student student2 = new Student("102", "", 2000, 7.5);
        student1.displayInfo();
        student2.displayInfo();
    }
}
