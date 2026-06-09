package org.app.strings;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class StringReversal {
    public static void main(String[] args) {
        String str = "This is a String";
        char[] c = str.toCharArray();
        int left = 0;
        int right = c.length-1;
        while(left<right){
            char ch = c[left];
            c[left] =c[right];
            c[right]=ch;
            left++;
            right--;
        }
        System.out.println(new String(c));
    }
}