package assig3_1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("Please Type How Many Salads To Prepare:");
		Scanner scan = new Scanner(System.in);
		final int numOfSaladsToPrepare = scan.nextInt();
		System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");
		Account a1 = new Account(0,1000);
		Account a2 = new Account(1,1000);
		Thread[] threads = new Thread[numOfSaladsToPrepare];
		Transaction[] trans = new Transaction[numOfSaladsToPrepare];
		for (int i = 0; i < threads.length; i++) {
			trans[i] = new Transaction(a1,a2,150);
			threads[i] = new Thread(trans[i]);
			threads[i].start();
		}
		for (Thread t : threads) {
			try {
				t.join();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}


		System.out.println("Done1");
		scan.close();
	}
}