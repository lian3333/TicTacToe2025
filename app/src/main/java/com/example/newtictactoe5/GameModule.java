package com.example.newtictactoe5;

public class GameModule {
    //public static int xwin=0;
    //public static int owin=1;

    public int isWin(Cell[][] arr)
    {
        for (int i = 0; i < 2; i++) {
            for (int k = 0; k < 5; k++) {
                if (arr[i][k].getval()== 1 &&
                        arr[i + 1][k].getval() == 1 &&
                        arr[i + 2][k].getval() == 1 &&
                        arr[i + 3][k].getval() == 1) {
                    return 1;
                }
                if (arr[i][k].getval() == 0 &&
                        arr[i + 1][k].getval() == 0 &&
                        arr[i + 2][k].getval() == 0 &&
                        arr[i + 3][k].getval() == 0) {
                    return 0;
                }
            }
        } // עמודות בדיקה


        for (int i = 0; i < 5; i++) {
            for (int k = 0; k < 2; k++) {
                if (arr[i][k].getval() == 1 &&
                        arr[i][k + 1].getval() == 1 &&
                        arr[i][k + 2].getval() == 1 &&
                        arr[i][k + 3].getval() == 1) {
                    return 1;
                }
                if (arr[i][k].getval() == 0 &&
                        arr[i][k + 1].getval() == 0 &&
                        arr[i][k + 2].getval() == 0 &&
                        arr[i][k + 3].getval() == 0) {
                    return 0;
                }
            }
        } // שורות בדיקה


        if (arr[0][0].getval()==1&&
                arr[1][1].getval()==1&&
                arr[2][2].getval()==1&&
                arr[3][3].getval()==1) {
            return 1;
        }
        if (arr[1][1].getval()==1&&
                arr[2][2].getval()==1&&
                arr[3][3].getval()==1&&
                arr[4][4].getval()==1) {
            return 1;
        }
        if (arr[0][1].getval()==1&&
                arr[1][2].getval()==1&&
                arr[2][3].getval()==1&&
                arr[3][4].getval()==1) {
            return 1;
        }
        if (arr[1][0].getval()==1&&
                arr[2][1].getval()==1&&
                arr[3][2].getval()==1&&
                arr[4][3].getval()==1) {
            return 1;
        }




        if (arr[0][0].getval()==0&&
                arr[1][1].getval()==0&&
                arr[2][2].getval()==0&&
                arr[3][3].getval()==0) {
            return 0;
        }
        if (arr[1][1].getval()==0&&
                arr[2][2].getval()==0&&
                arr[3][3].getval()==0&&
                arr[4][4].getval()==0) {
            return 0;
        }
        if (arr[0][1].getval()==0&&
                arr[1][2].getval()==0&&
                arr[2][3].getval()==0&&
                arr[3][4].getval()==0) {
            return 0;
        }
        if (arr[1][0].getval()==0&&
                arr[2][1].getval()==0&&
                arr[3][2].getval()==0&&
                arr[4][3].getval()==0) {
            return 0;
        } // בדיקה אלכסונים שמאל

        if (arr[0][4].getval()==1&&
                arr[1][3].getval()==1&&
                arr[2][2].getval()==1&&
                arr[3][1].getval()==1) {
            return 1;
        }
        if (arr[1][3].getval()==1&&
                arr[2][2].getval()==1&&
                arr[3][1].getval()==1&&
                arr[4][0].getval()==1) {
            return 1;
        }
        if (arr[0][3].getval()==1&&
                arr[1][2].getval()==1&&
                arr[2][1].getval()==1&&
                arr[3][0].getval()==1) {
            return 1;
        }
        if (arr[1][4].getval()==1&&
                arr[2][3].getval()==1&&
                arr[3][2].getval()==1&&
                arr[4][1].getval()==1) {
            return 1;
        }




        if (arr[0][4].getval()==0&&
                arr[1][3].getval()==0&&
                arr[2][2].getval()==0&&
                arr[3][1].getval()==0) {
            return 0;
        }
        if (arr[1][3].getval()==0&&
                arr[2][2].getval()==0&&
                arr[3][1].getval()==0&&
                arr[4][0].getval()==0) {
            return 0;
        }
        if (arr[0][3].getval()==0&&
                arr[1][2].getval()==0&&
                arr[2][1].getval()==0&&
                arr[3][0].getval()==0) {
            return 0;
        }
        if (arr[1][4].getval()==0&&
                arr[2][3].getval()==0&&
                arr[3][2].getval()==0&&
                arr[4][1].getval()==0) {
            return 0;
        } // בדיקה אלכסונים ימין



        return 2;

    }
}


