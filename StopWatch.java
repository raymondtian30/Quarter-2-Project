public class StopWatch {


    private long startTime;

    // sets the current time
    public void start() {
        startTime = System.currentTimeMillis();
    }


    // returns passed time in seconds

    private double getElapsedSeconds() {
        long currentTime = System.currentTimeMillis();
        return (currentTime - startTime) / 1000.0;
    }


    public boolean hasTimePassed(double seconds) {
        return getElapsedSeconds() >= seconds;
    }
}
