public class HelloProgram {
    //system.out.println('Hello World')

    public static String studentName="Raja";
    public Boolean isAvailble=Boolean.TRUE;
    public int Age=28;
    public String Name="Rakesh";
    private int productNumber = 567890;
    public String getStudentName(){
        return Name;
    }
    public int getProductNumber(){
        //int productNumber = 567890;
        return productNumber;
    }
    public static void main(String[] args) {
        HelloProgram h= new HelloProgram();
        System.out.println(h.getProductNumber());
        System.out.println(h.getStudentName());
        System.out.println(h.Age);
        System.out.println(h.isAvailble);
        System.out.println("Hello world"+HelloProgram.studentName);
        // The main method now calls the testable method
        System.out.println("Hello world");
    }
}
