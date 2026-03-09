public class Main {
    public static void main(String[] args) {
        //Задание 1
        int[] arreyOne = new int[3];
        arreyOne[0] = 1;
        arreyOne[1] = 2;
        arreyOne[2] = 3;

        double[] arreyTwo = {1.57, 7.654, 9.986};

        char[] arreyThree = new char[4];
        arreyThree[0] = '%';
        arreyThree[1] = '&';
        arreyThree[2] = '~';
        arreyThree[3] = '@';

        //Задание 2
        for (int i = 0; i < arreyOne.length; i++) {
            if (i == arreyOne.length - 1) {
                System.out.println(arreyOne[i]);
                break;
            }
            System.out.print(arreyOne[i] + ", ");
        }
        for (int i = 0; i < arreyTwo.length; i++) {
            if (i == arreyTwo.length - 1) {
                System.out.println(arreyTwo[i]);
                break;
            }
            System.out.print(arreyTwo[i] + ", ");
        }

        for (int i = 0; i < arreyThree.length; i++) {
            if (i == arreyThree.length - 1) {
                System.out.println(arreyThree[i]);
                break;
            }
            System.out.print(arreyThree[i] + ", ");
        }

        //Задание 3
        for (int i = arreyOne.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(arreyOne[i]);
                break;
            }
            System.out.print(arreyOne[i] + ", ");
        }

        for (int i = arreyTwo.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(arreyTwo[i]);
                break;
            }
            System.out.print(arreyTwo[i] + ", ");
        }

        for (int i = arreyThree.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(arreyThree[i]);
                break;
            }
            System.out.print(arreyThree[i] + ", ");
        }
        // Задание 4
        for (int i = 0; i < arreyOne.length; i++) {
            if (arreyOne[i] % 2 == 0) {
                if (i == arreyOne.length - 1) {
                    System.out.println(arreyOne[i]);
                    break;
                }
                System.out.print(arreyOne[i] + ", ");
            } else {
                if (i == arreyOne.length - 1) {
                    System.out.println(arreyOne[i] + 1);
                    break;
                }
                System.out.print(arreyOne[i] + 1 + ", ");
            }
        }
    }
}