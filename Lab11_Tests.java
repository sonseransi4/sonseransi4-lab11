import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import java.util.*;

public class Lab11_Tests {
    
    @Before
    public void resetShared() {
        //clears data before tests
        new Lab11_Thread("testThread", 0).getData().clear();
    }

    /*
        Complete the test case below that checks to see that threads A and B have both contributed 100 entries respectively
        to the shared ArrayList when they have both finished running.
    */
    @Test
    public void test1() {
    Lab11_Thread threadA = new Lab11_Thread("A1", 100);
    Lab11_Thread threadB = new Lab11_Thread("B1", 100);
    //clears list, fails if doesn't have this line
    threadA.getData().clear();

    threadA.start();
    threadB.start();

    try {
        threadA.join();
        threadB.join();
    } 
    catch (Exception e){
        e.printStackTrace();
    }

    ArrayList<String> data = threadA.getData();
    for (int i = 0; i < 100; i++) {
        assertTrue(data.contains("A1 " + i));
    }
    for (int i = 0; i < 100; i++) {
        assertTrue(data.contains("B1 " + i));
    }

}


    /*
        Complete the test case below that checks to see if the shared ArrayList has at least 10 entries after 500ms of system time
    */
    @Test
    public void test2() {
        Lab11_Thread threadA = new Lab11_Thread("A2", 500);
        Lab11_Thread threadB = new Lab11_Thread("B2", 500);

        threadA.start();
        threadB.start();

        try {
            Thread.sleep(500);
        } catch (Exception e){
            e.printStackTrace();
        }

        ArrayList<String> data = threadA.getData();
        assertTrue(data.size() >= 10);
        try {
            threadA.join();
            threadB.join();
        } 
        catch(Exception e){
            e.printStackTrace();
        }
    }

    /*
        Complete the test case below that checks to see if thread A finishes adding its 10 entries before thread B was allowed to 
        add anything to the shared ArrayList
    */
    @Test
    public void test3() {
        Lab11_Thread threadA = new Lab11_Thread("A3", 10);
        Lab11_Thread threadB = new Lab11_Thread("B3", 10);

        threadA.start();

        try {
            threadA.join();
        } catch (Exception e){
            e.printStackTrace();
        }

        //tests size of the "A" thread
        ArrayList<String> dataAfterA = threadA.getData();
        assertEquals(10, dataAfterA.size());

        threadB.start();

    }

}