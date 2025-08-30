//package com.og.KunalPracticesRECURSSION;

public class minandmax {
    public static void main(String[] args) {
        
    }
    static int max(int [] arr, int i ){
        int max = arr[0];
        if(i == arr.length - 1){
            return arr[i];
        }
        if(max <= arr[i] ){
            max = arr[i];
            i++;
        }
        return max(arr,i);
    }
   
    }
    
