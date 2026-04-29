package OOPSINJAVA;

public class Marks {
    public static class StudentData{
        String name;
        int roll_no;
        int[] marks;
        StudentData(int[] x){
            marks=x;
        }
    }
    static void main() {
        int[] arr={76,45,90,43};
        StudentData s1=new StudentData(arr);
        s1.marks[0]=90;
        System.out.println(arr[0]);
//        StudentData s2=new StudentData(8);
//        StudentData s3=new StudentData(2);
//        s1.marks[0]=87;
//        s1.marks[1]=90;
//        s1.marks[2]=76;
//        s1.marks[3]=49;
    }
}
