public class StopWatch {


    private long startTime;

    // Sets the current time
    public void start() {
        startTime = System.currentTimeMillis();
    }


    // Returns passed time in seconds

    private double getElapsedSeconds() {
        long currentTime = System.currentTimeMillis();
        return (currentTime - startTime) / 1000.0;
    }


    public boolean hasTimePassed(double seconds) {
        return getElapsedSeconds() >= seconds;
    }
}
