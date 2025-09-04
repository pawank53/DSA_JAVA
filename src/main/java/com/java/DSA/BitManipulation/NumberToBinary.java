package com.java.DSA.BitManipulation;

public class NumberToBinary {

    // Method 1
    public static void numberToBinary(int num){
        StringBuilder str= new StringBuilder();
        while(num>0){
            int temp= num%2;
            num= num/2;
            str.insert(0, temp);
        }
        System.out.println(str);
    }

    // Method 2
    public static void numberToBinary2(int n){
        StringBuilder str= new StringBuilder();
        while(n>0){
            int lastBit= n%2;
            str.append(lastBit);
            n=n/2;
        }
        System.out.println(str.reverse());
    }
    public static void main(String[] args) {
        int num=25;
        numberToBinary(num);
        numberToBinary2(num);
    }
}
