package quiz1215.no4;

import com.sun.security.jgss.GSSUtil;

public class SavingApp {
	public static void main(String[] args) {
		int target = 100000;
		int firstDeposit = 10000;
		int increase = 5000;

		int week = 1;
		int total = 0;

		while (total < target) {
			total += firstDeposit;
			System.out.println(week + " 주차 : 저축" + firstDeposit + "원 / 누적" + total + "원");

			if(total >= target){
				break;
			}

			firstDeposit += increase;
			week++;
		}
		System.out.println("목표 달성 : " + week + "주차");
	}
}
