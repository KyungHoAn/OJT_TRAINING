package jb03.pratice;

/**
 * 숫자를 입력받아 소수인지 판별하는 프로그램
 */
public class Prime {

    int number = 2;

    public static void main(String[] args) {
        Prime prime = new Prime();

        // 소수 : 2, 3, 5 ,7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71...
        // 소수 1과 자기 자신만 약수로 갖는 수
        /**
         * 2 : 1,2
         * 3 : 1,2,3
         * 4 : 1,2,3,4
         * 5 : 1,2,3,4,5
         * 6 : 1,2,3,4,5,6
         * 7 : 1,2,3,4,5,6,7
         * 8 : 1,2,3,4,5,6,7,8
         * 9 : 1,2,3,4,5,6,7,8,9
         * 10 : 1,2,3,4,5,6,7,8,9,10
         */
        int i;
        boolean isPrime = true;

        if (1 != prime.number) {
            for (i = 2; i <= prime.number; i++) {
                int checkNum = i * i;

                // i*i = prime.number 일 때, 소수 x
                if (checkNum == prime.number) {
                    isPrime = false;
                    continue;
                }

                // j가 1씩 증가할 때, i*j = prime.number 가 나오면 소수 x
                for (int j = 1; j <= prime.number; j++) {
                    if (i * (i + j) == prime.number) {
                        isPrime = false;
                        continue;
                    }
                }
            }
        } else {
            isPrime = false;
        }

        if (isPrime) {
            System.out.println("소수입니다.");
        } else {
            System.out.println("소수가 아닙니다.");
        }
    }
}
