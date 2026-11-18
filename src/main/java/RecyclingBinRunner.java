/**
 * Runs RecyclingBin so you can see your own results.
 *
 * This file is NOT graded and you do not turn it in. Change it however you
 * like -- try your own rooms and can counts.
 *
 * Run it with:  mvn -q compile exec:java
 */
public class RecyclingBinRunner
{
    public static void main(String[] args)
    {
        // Parts 1 and 2: the constructor, the accessors and the ids
        RecyclingBin art = new RecyclingBin("Room 104");
        RecyclingBin gym = new RecyclingBin("Gym");
        System.out.println("Part 1: " + art.getRoom() + " has " + art.getCans()
                           + " cans (expect Room 104 has 0 cans)");
        System.out.println("Part 2: ids " + art.getId() + " and " + gym.getId()
                           + " (expect 1 and 2)");
        System.out.println("Part 2: bins made: " + RecyclingBin.getBinsMade()
                           + " (expect 2)");

        // Part 3: addCans
        System.out.println("Part 3: " + art.addCans(150) + " did not fit (expect 0)");
        System.out.println("Part 3: " + art.addCans(80) + " did not fit (expect 30)");
        System.out.println("Part 3: Room 104 has " + art.getCans() + " (expect 200)");

        // Part 4: totalCollected, shared by every bin
        gym.addCans(45);
        System.out.println("Part 4: total collected: "
                           + RecyclingBin.getTotalCollected() + " (expect 245)");

        // Part 5: pourInto
        RecyclingBin office = new RecyclingBin("Office");
        System.out.println("Part 5: moved " + gym.pourInto(office)
                           + " (expect 45)");
        System.out.println("Part 5: Gym has " + gym.getCans() + ", Office has "
                           + office.getCans() + " (expect 0 and 45)");
        System.out.println("Part 5: total collected: "
                           + RecyclingBin.getTotalCollected() + " (expect 245)");

        // Part 6: fuller
        RecyclingBin most = RecyclingBin.fuller(gym, office);
        if (most == null)
        {
            System.out.println("Part 6: fuller returned null -- not written yet");
        }
        else
        {
            System.out.println("Part 6: the fuller bin is " + most.getRoom()
                               + " (expect Office)");
            most.addCans(5);
            System.out.println("Part 6: Office has " + office.getCans()
                               + " (expect 50 -- most and office are the same bin)");
        }
    }
}
