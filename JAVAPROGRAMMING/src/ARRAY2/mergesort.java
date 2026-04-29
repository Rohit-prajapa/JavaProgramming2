package ARRAY2;
import java.util.Scanner;
public class mergesort {
    public static void merge(int[] c, int[] a, int[] b){
        int i=0, j=0, k=0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j]){
                c[k++]=a[i++];
            }
            else{
                c[k++]=b[j++];
            }

            }
        while (i < a.length) {
            c[k++] = a[i++];
        }
        while (j < b.length) {
            c[k++] = b[j++];
        }

    }




    static void main() {
        Scanner sc=new Scanner(System.in);
        int a;
        System.out.println("enter the number of element in array one: ");
        a=sc.nextInt();

        int b;
        System.out.println("enter the number of element in array two: ");
        b=sc.nextInt();

        int[] arr= new int[a];
        int[] brr= new int[b];
        System.out.println("enter "+a+" element in array one: ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter "+b+" element in array 2: ");
        for(int i=0; i<brr.length; i++){
            brr[i]=sc.nextInt();
        }
        int[] c= new int[a+b];

        merge(c,arr,brr);

        for(int ele: c){
            System.out.print(ele+" ");
        }

    }
}
