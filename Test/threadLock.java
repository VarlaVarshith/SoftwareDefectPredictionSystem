class ThreadedLockProgram {

    private static final Object lock = new Object();
    private static boolean isLocked = false;

    public static void main(String[] args) {
        Thread firstThread = new Thread(() -> {
            attemptToOpenLock("Thread 1");
        });

        Thread secondThread = new Thread(() -> {
            attemptToOpenLock("Thread 2");
        });

        firstThread.start();
        secondThread.start();
    }

    private static void attemptToOpenLock(String threadName) {
        synchronized (lock) {
            if (!isLocked) {
                System.out.println(threadName + " successfully opened the lock.");
                isLocked = true;
            } else {
                System.out.println(threadName + " couldn't open the lock as it is already locked.");
            }
        }
    }
}
