package quiz1212.no12;

public class ReceiptApp {

    public static void main(String[] args) {

        // 상품 객체 생성
        ReceiptItem item1 = new ReceiptItem("우유", 2500, 2);
        ReceiptItem item2 = new ReceiptItem("빵", 1800, 3);

        // 상품별 정보 출력
        item1.printInfo();
        item2.printInfo();

        // 전체 금액 계산
        int total = item1.getAmount() + item2.getAmount();

        System.out.println("전체: " + total + "원");
    }
}
