package com.Try;

public class Bankpojo_encryption {

		double money;
		double with;
		double dep;
		
		void SetMoney(double money) {
			this.money=money;
			}
		double getMoney() {
			return money;
		}
		
		void SetWith(double with) {
			this.with=with;
			}
		double getWith() {
			if(money > with) {
				with=money-with;
				System.out.println("Withdraw is successfully completed!");
			}else {
				System.out.println("You dont have "+with+"This Amount On Your Account");
			}
			return with;
		}
		void SetDep(double dep) {
			this.dep=dep;
			}
		double getDep() {
			money=dep+money;
			System.out.println("deposited successfully");
			return money;
		}
		

	}


