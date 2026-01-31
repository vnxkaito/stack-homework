package com.ga.stack;

public class Exercise1 {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5};
        int[] rotArr = rotate(arr, 2);
        for(int i = 0; i<rotArr.length; i++){
            System.out.println(rotArr[i]);
        }
    }

    public static int[] rotate(int[] arr, int d){
        int n = arr.length;
        int[] rotArr = new int[n];
        for(int i = 0; i < n; i++){
            rotArr[i] = arr[(i+d)%n];
        }
        return rotArr;
    }

}
