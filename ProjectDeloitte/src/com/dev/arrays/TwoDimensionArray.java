package com.dev.arrays;

public class TwoDimensionArray {
    public static void main(String[] args) {
        int intArr[][] = new int[3][3];  // 3 rows, 3 columns

        intArr[0][0] = 100;
        intArr[1][0] = 200;
        intArr[2][0] = 300;

        intArr[0][1] = 1000;
        intArr[1][1] = 2000;
        intArr[2][1] = 3000;

        System.out.println(intArr.length);        // rows
        System.out.println(intArr[0].length);     // columns

        for (int i = 0; i < intArr.length; i++) {
            for (int j = 0; j < intArr[i].length; j++) {
                System.out.println(intArr[i][j]);
            }
        }
        
        String StrArray[][]=new String[3][2];
        //category
        StrArray[0][0]="Books";
        StrArray[1][0]="Electronics";

        StrArray[2][0]="furniture";

        StrArray[0][1]="hi";
        StrArray[1][1]="phone";

        StrArray[2][1]="chair";
        
        System.out.println(StrArray.length);        // rows
        System.out.println(StrArray[0].length);     // columns

        for (int i = 0; i < StrArray.length; i++) {
            for (int j = 0; j < StrArray[i].length; j++) {
                System.out.println(StrArray[i][j]);
            }
        }
        Object objArr[][]=new Object[5][1];
        objArr[0][0]="ROSHINI";
        objArr[1][0]=111;

        objArr[2][0]=344.78;

        objArr[3][0]='M';

        objArr[4][0]=true;

        System.out.println(objArr.length);        // rows
        System.out.println(objArr[0].length);     // columns

        for (int i = 0; i < objArr.length; i++) {
            for (int j = 0; j < objArr[i].length; j++) {
                System.out.println(objArr[i][j]);
            }
        }
    }
}
