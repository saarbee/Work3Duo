package assig3_3;

public class TomatoesThread extends Thread {
    private SlicerMachine machine;

    public TomatoesThread(SlicerMachine machine) {
       this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!machine.isDone()) {
                machine.addOnetomato();
            }
        } catch (InterruptedException e) {
            return;
        }
    }

}
