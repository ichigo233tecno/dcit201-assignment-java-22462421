/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 4 - Abstraction
 */

public interface Schedulable {
    void schedule(String dateTime);

    void cancelSchedule();

    boolean isScheduled();

    String getScheduledTime();
}
