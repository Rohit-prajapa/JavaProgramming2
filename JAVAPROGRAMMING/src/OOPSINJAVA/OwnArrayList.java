package OOPSINJAVA;

import java.util.ArrayList;

class Arraylist{
    int[] arr;
    int idx=0;
    int size=0;
    Arraylist(int capacity){
        arr=new int[capacity];
    }
    void add(int ele){
        if(idx==arr.length){
            int[] arr2=new int[arr.length*2];
            for(int i=0; i<arr.length; i++){
                arr2[i]=arr[i];
            }
            arr=arr2;
        }
        arr[idx]=ele;
        idx++;
        size++;

    }
    int capacity(){
        return arr.length;
    }
    void display(){
        for(int i=0; i<size; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    int get(int idx){
        return arr[idx];
    }
    void set(int idx,int val){
        arr[idx]=val;
    }
    void removefromend(){
        idx--;
        size--;
    }
    void addfromend(){
        idx++;
        size++;
    }
    void remove(int idx){
        if(idx < 0 || idx >= size){
            System.out.println("Invalid index");
            return;
        }
        for(int i = 0; i < size - 1; i++){
            arr[i] = arr[i + 1];
        }
        size--;
        this.idx--;
    }

    void insert(int idx, int val){
        if(idx < 0 || idx > size){
            System.out.println("Invalid index");
            return;
        }
        // resize if full
        if(size == arr.length){
            int[] arr2 = new int[arr.length * 2];
            for(int i = 0; i < arr.length; i++){
                arr2[i] = arr[i];
            }
            arr = arr2;
        }

        for(int i = size; i > idx; i--){
            arr[i] = arr[i - 1];
        }

        arr[idx] = val;
        size++;
        this.idx++;
    }


}
public class OwnArrayList {
    static void main() {
//        ArrayList<Integer> arr= new ArrayList<>();

        Arraylist arr=new Arraylist(8);
//        System.out.println(arr.capacity());
        arr.add(10);  arr.add(20);  arr.add(30);
        System.out.println(arr.size);
      arr.display();
        System.out.println(arr.get(1));

        arr.add(90);
        arr.display();
        arr.add(100);
        arr.display();

    }
}
