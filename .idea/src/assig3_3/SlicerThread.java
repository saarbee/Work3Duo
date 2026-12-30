package assig3_3;

public class SlicerThread extends Thread {

    private SlicerMachine machine;

    public SlicerThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!machine.isDone()) {
                machine.sliceVegetables();
            }
        } catch (InterruptedException e) {
            return;
        }
    }

}
