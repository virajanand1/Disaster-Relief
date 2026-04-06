import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class Testing {

    @Test
    @DisplayName("STUDENT TEST - Case #1")
    public void testCase1() {
        Region r1 = new Region("Region #1", 500);
        Region r2 = new Region("Region #2", 700);
        Region r3 = new Region("Region #3", 900);
        Region r4 = new Region("Region #4", 400);
        Region r5 = new Region("Region #5", 300);
        Region r6 = new Region("Region #6", 800);

        r1.addConnection(r2, 2000);
        r1.addConnection(r4, 1500);
        r1.addConnection(r5, 1800);

        r2.addConnection(r1, 2000);
        r2.addConnection(r3, 1500);
        r2.addConnection(r4, 500);
        r2.addConnection(r5, 700);

        r3.addConnection(r2, 1500);

        r4.addConnection(r1, 1500);
        r4.addConnection(r2, 500);
        r4.addConnection(r5, 1400);
        r4.addConnection(r6, 200);

        r5.addConnection(r1, 1800);
        r5.addConnection(r2, 700);
        r5.addConnection(r4, 1400);

        r6.addConnection(r4, 200);

        List<Region> sites = new ArrayList<>();
        sites.add(r1);
        sites.add(r2);
        sites.add(r3);
        sites.add(r4);
        sites.add(r5);
        sites.add(r6);

        Path result = Client.findPath(sites);

        List<Region> expectedPath = new ArrayList<>();
        expectedPath.add(r1);
        expectedPath.add(r4);
        expectedPath.add(r5);
        expectedPath.add(r2);
        expectedPath.add(r3);

        assertTrue(result.getRegions().equals(expectedPath), "Best path is incorrect.");
    }

    @Test
    @DisplayName("STUDENT TEST - Case #2")
    public void testCase2() {
        Region r1 = new Region("Region #1", 1200);
        Region r2 = new Region("Region #2", 9000);
        Region r3 = new Region("Region #3", 4500);
        Region r4 = new Region("Region #4", 4600);
        Region r5 = new Region("Region #5", 1300);
        Region r6 = new Region("Region #6", 7800);
        Region r7 = new Region("Region #7", 2400);

        r1.addConnection(r2, 2900);
        r1.addConnection(r4, 2400);

        r2.addConnection(r1, 2900);
        r2.addConnection(r3, 1600);
        r2.addConnection(r4, 1300);
        r2.addConnection(r5, 3100);

        r3.addConnection(r2, 1600);
        r3.addConnection(r5, 900);

        r4.addConnection(r1, 2400);
        r4.addConnection(r2, 1300);
        r4.addConnection(r6, 1700);
        r4.addConnection(r7, 1200);

        r5.addConnection(r2, 3100);
        r5.addConnection(r3, 900);

        r6.addConnection(r4, 1700);
        r6.addConnection(r7, 600);

        r7.addConnection(r4, 1200);
        r7.addConnection(r6, 600);

        List<Region> sites = new ArrayList<>();
        sites.add(r1);
        sites.add(r2);
        sites.add(r3);
        sites.add(r4);
        sites.add(r5);
        sites.add(r6);
        sites.add(r7);

        Path result = Client.findPath(sites);

        List<Region> expectedPath = new ArrayList<>();
        expectedPath.add(r1);
        expectedPath.add(r2);
        expectedPath.add(r4);
        expectedPath.add(r7);
        expectedPath.add(r6);

        assertTrue(result.getRegions().equals(expectedPath), "Best path is incorrect.");
    }

    @Test
    @DisplayName("STUDENT TEST - DIY")
    public void testCase3() {
        Region a = new Region("A", 100);
        Region b = new Region("B", 200);
        Region c = new Region("C", 300);
        Region d = new Region("D", 400);

        a.addConnection(b, 50);
        a.addConnection(c, 100);
        b.addConnection(d, 200);
        c.addConnection(d, 150);

        List<Region> sites = new ArrayList<>();
        sites.add(a);
        sites.add(b);
        sites.add(c);
        sites.add(d);

        Path result = Client.findPath(sites);

        List<Region> expectedPath = new ArrayList<>();
        expectedPath.add(a);
        expectedPath.add(c);
        expectedPath.add(d);
        
        assertTrue(result.getRegions().equals(expectedPath), "Best path is incorrect.");
    }
}
