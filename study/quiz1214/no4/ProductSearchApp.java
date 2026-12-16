package quiz1214.no4;

import java.util.Scanner;

public class ProductSearchApp {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int[] codes = {101, 205, 310, 402};
        String[] names = {"노트", "볼펜", "파일", "지우개"};
        int[] prices = {2000, 1000, 1500, 500};


        System.out.print("상품 번호를 입력 하세요  ");
        int num = scanner.nextInt();


        for (int i = 0 ; i<codes.length ; i++){
            if (codes[i] == num){
                System.out.println("상품명 " + names[i]);
                System.out.println("가격 " + prices[i]);
                break;
            }
            else if (codes[i] != num){
                System.out.println("다르다");
                break;
            }
        }

    }
}
