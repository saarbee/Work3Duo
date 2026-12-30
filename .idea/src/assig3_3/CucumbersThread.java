package assig3_3;

public class CucumbersThread extends Thread {
    private SlicerMachine machine;

    public CucumbersThread(SlicerMachine machine) {
       this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!machine.isDone()) {
                machine.addOneCucumber();
            }
        } catch (InterruptedException e) {
            return;
        }
    }

}
