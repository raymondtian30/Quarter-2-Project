public class StopWatch {


    private long startTime;

    // Sets the current time
    public void start() {
        startTime = System.currentTimeMillis();
    }


    // Returns elapsed time in seconds
    // Returns how much time has elapsed since the startTime
    private double getElapsedSeconds() {
        long currentTime = System.currentTimeMillis();
        return (currentTime - startTime) / 1000.0;
    }


    //Returns a boolean indicating if the number of seconds passed in has passed since startTime
    public boolean hasTimePassed(double seconds) {
        return getElapsedSeconds() >= seconds;
    }
}
