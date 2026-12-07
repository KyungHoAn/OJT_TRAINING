package jb03.part08;

public class Bank01Test {
    String userName;
    String bankName;
    int amount;

    public Bank01Test(String userName, String bankName, int amount) {
        this.userName = userName;
        this.bankName = bankName;
        this.amount = amount;
    }

    public String getUserName() {
        return userName;
    }

    public String getBankName() {
        return bankName;
    }

    public int getAmount() {
        return amount;
    }

    public static void main(String[] args) {
        Bank01Test bank01Test = new Bank01Test("홍길동", "국민은행", 100);

        System.out.println(bank01Test.getUserName() + "의 주거래은행은 "+bank01Test.getBankName() + "입니다.");
        System.out.println("현재 금액은 : "+bank01Test.getAmount() +"입니다.");
    }
}
