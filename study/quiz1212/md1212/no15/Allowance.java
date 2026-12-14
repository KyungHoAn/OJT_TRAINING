package quiz1212.md1212.no15;

public class Allowance {
	private int balance;

	public Allowance(int balance){
		this.balance = balance;
	}

	public boolean spend(int amount){
		if(amount <=0 || amount > balance) {
			return false;
		}

		balance -= amount;
		return true;
	}

	public int getBalance(){
		return balance;
	}
}
