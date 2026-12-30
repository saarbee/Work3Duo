package assig3_3;

public class OnionThread extends Thread {
    private SlicerMachine machine;

    public OnionThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!machine.isDone()) {
                machine.addOneonion();
            }
        } catch (InterruptedException e) {
            return;
        }
    }

}
