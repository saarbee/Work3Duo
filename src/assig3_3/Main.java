package assig3_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Please Type How Many Salads To Prepare:");
        Scanner scan = new Scanner(System.in);
        final int numOfSaladsToPrepare = scan.nextInt();
        System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");

        // YOUR CODE HERE: use threads to prepare N salads (as the user requested)
        SlicerMachine machine = new SlicerMachine(numOfSaladsToPrepare);

        CucumbersThread cucumbers = new CucumbersThread(machine);
        TomatoesThread tomatoes = new TomatoesThread(machine);
        OnionThread onions = new OnionThread(machine);
        SlicerThread slicer = new SlicerThread(machine);

        cucumbers.start();
        tomatoes.start();
        onions.start();
        slicer.start();

        cucumbers.join();
        tomatoes.join();
        onions.join();
        slicer.join();

        System.out.println("Done");
        scan.close();
    }
}
