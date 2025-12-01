package marge;

import java.util.Arrays;

class MargeSort{
    private void marge(int[] array, int low, int mid, int high){
        int[] B=new int[high-low+1];
        int i=low;
        int j=mid+1;
        int k=0;
        while (i<=mid && j<=high) { 
            if(array[i]>array[j]){
            B[k]=array[j];
            j++;
            k++;
        }else{
            B[k]=array[i];
            k++;
            i++;
        }
        }
        if(j>high){
            while (i<=mid) { 
                B[k]=array[i];
                i++;
                k++;
            }
        }else if(i>mid){
            while (j<=high) { 
                B[k]=array[j];
                k++;
                j++;
            }
        }
        for(int s=low; s<=high; s++){
            array[s]=B[s-low];
        }
    }
    public void margeSort(int[] array, int low, int high){
        if(low>=high){
            return;
        }
        int mid=(low+high)/2;
        this.margeSort(array, low, mid);
        this.margeSort(array, mid+1, high);
        this.marge(array, low, mid, high);
    }
    public void display(int[] array){
        System.out.println(Arrays.toString(array));
    }
}
public class Marge {
    public static void main(String[] args) {
        MargeSort obj=new MargeSort();
        int[] array={5,2,1,4,3};
        //BEFORE MARGE SORT
        obj.display(array);
        //AFTER MARGE SORT 
        obj.margeSort(array, 0, array.length-1);
        obj.display(array);
    }
}
