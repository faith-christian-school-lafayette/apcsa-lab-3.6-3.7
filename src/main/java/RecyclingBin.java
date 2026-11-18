/**
 * AP CSA Lab 3.6-3.7 - References and Class Members
 *
 * Finish the class RecyclingBin. Each classroom has one RecyclingBin in the
 * school's can drive. RecyclingBinRunner.java makes RecyclingBin objects and
 * calls their methods, the same way LunchDesk uses LunchAccount in your
 * Unit 3 notes (Appendix A).
 *
 * Do not rename anything, do not change the parameter lists, and do not
 * change the return types. The grader compiles against these exact
 * signatures.
 *
 * Two kinds of variables live in this class:
 *
 *   - INSTANCE variables (no static): each bin has its own copy. Every bin
 *     has its own id, its own room and its own number of cans.
 *   - CLASS variables (static): ONE copy, shared by every bin. How many
 *     bins have been made is a fact about all the bins together, so it
 *     belongs to the class, not to any one bin.
 *
 * Run the program with:  mvn -q compile exec:java
 * Or from your IDE, run main in RecyclingBinRunner.java.
 */
public class RecyclingBin
{
    // A bin holds at most this many cans. It is public, so other classes
    // can read it as RecyclingBin.CAPACITY, and final, so nothing can
    // change it. (LunchAccount line 9: public static final int LOW_BALANCE)
    public static final int CAPACITY = 200;

    // TODO Part 2: declare the class variable binsMade here
    // TODO Part 4: declare the class variable totalCollected here

    // Instance variables: each bin has its own copy
    private int id;
    private String room;
    private int cans;

    // ---------------------------------------------------------------
    // PART 1: the constructor and the accessors
    //
    // A new bin belongs to the room roomName and starts with 0 cans.
    // Finish getRoom and getCans: each returns one instance variable.
    //
    // Example: new RecyclingBin("Room 104").getRoom()  is "Room 104"
    //          new RecyclingBin("Room 104").getCans()  is 0
    //
    // PART 2: number the bins with a class variable
    //
    // Every bin gets its own id: the first bin made is 1, the second is 2,
    // and so on. To do that, the class needs ONE counter that every bin
    // shares:
    //
    //   1. Declare  private static int binsMade = 0;  at the TODO above.
    //   2. In the constructor, add 1 to binsMade, then set this bin's id
    //      to binsMade.
    //   3. Finish getId, and the class method getBinsMade.
    //
    // LunchAccount numbers its accounts the same way (lines 10-11, 23-24):
    //
    //     private static final int FIRST_NUMBER = 1001;
    //     private static int nextNumber = FIRST_NUMBER;
    //     ...
    //     number = nextNumber;
    //     nextNumber++;
    //
    // Example: the first three bins made have ids 1, 2 and 3, and then
    //          RecyclingBin.getBinsMade() is 3.
    //
    // Careful: if binsMade is not static, every bin gets its own counter,
    // and the class method getBinsMade cannot use it at all -- a class
    // method cannot touch instance variables.
    // ---------------------------------------------------------------
    public RecyclingBin(String roomName)
    {
        // TODO Part 1: set room and cans
        // TODO Part 2: count this bin in binsMade, and give it its id
    }

    public String getRoom()
    {
        // TODO Part 1: return the room
        return "";
    }

    public int getCans()
    {
        // TODO Part 1: return the number of cans in this bin
        return 0;
    }

    public int getId()
    {
        // TODO Part 2: return this bin's id
        return 0;
    }

    // A class method: call it as RecyclingBin.getBinsMade()
    public static int getBinsMade()
    {
        // TODO Part 2: return how many bins have been made
        return 0;
    }

    // ---------------------------------------------------------------
    // PART 3: addCans
    //
    // Put count cans into this bin. A bin never holds more than CAPACITY
    // cans: put in as many as fit, and return how many did NOT fit. If
    // count is 0 or negative, change nothing and return 0.
    //
    // Example: an empty bin, addCans(30):   returns 0,  bin has 30
    // Example: a bin with 150, addCans(80): returns 30, bin has 200
    // Example: a full bin, addCans(1):      returns 1,  bin has 200
    //
    // (Part 4 adds one more line to this method.)
    // ---------------------------------------------------------------
    public int addCans(int count)
    {
        // TODO Part 3: add the cans that fit; return how many did not
        return 0;
    }

    // ---------------------------------------------------------------
    // PART 4: a class variable that every bin adds to
    //
    // The school wants the total number of cans collected by ALL the bins
    // together.
    //
    //   1. Declare  private static int totalCollected = 0;  at the TODO
    //      near the top.
    //   2. In addCans, add the number of cans that went INTO the bin to
    //      totalCollected. Cans that did not fit were not collected.
    //   3. Finish the class method getTotalCollected.
    //
    // Example: bin a gets addCans(30) and bin b gets addCans(45): the
    //          total goes up by 75, no matter which bin was used.
    // Example: an empty bin gets addCans(250): only 200 fit, so the total
    //          goes up by 200.
    // ---------------------------------------------------------------
    public static int getTotalCollected()
    {
        // TODO Part 4: return the total collected by all bins
        return 0;
    }

    // ---------------------------------------------------------------
    // PART 5: pourInto -- change another object through a parameter
    //
    // Pour this bin's cans into the bin other. Move as many as fit in
    // other; any that do not fit stay in this bin. Return how many moved.
    //
    // other holds a copy of the REFERENCE, so it refers to the caller's
    // own bin, not a copy of it. Changing other.cans changes that bin.
    // And because other is a RecyclingBin -- the same class this method
    // is in -- this method may use other's private variables directly.
    //
    // LunchAccount's transferTo does the same (lines 68-77):
    //
    //     balance -= cents;
    //     other.balance += cents;
    //
    // Example: this bin has 120, other has 0:    returns 120,
    //          this bin has 0, other has 120
    // Example: this bin has 120, other has 150:  returns 50,
    //          this bin has 70, other has 200
    //
    // Careful: write to other.cans itself. Copying it into a local
    // variable first (int otherCans = other.cans;) and changing the local
    // variable changes nothing in the other bin -- an int variable holds a
    // copy of the value.
    //
    // Do not call addCans here. Pouring moves cans that were already
    // collected, so totalCollected must not change.
    // ---------------------------------------------------------------
    public int pourInto(RecyclingBin other)
    {
        // TODO Part 5: move as many cans as fit into other; return how many
        return 0;
    }

    // ---------------------------------------------------------------
    // PART 6: fuller -- a class method that returns a reference
    //
    // Return the bin, a or b, that holds more cans. If they hold the same
    // number, return a.
    //
    // fuller is a class method, so it has no bin of its own. It can only
    // reach instance variables through the bins it is passed: a.cans and
    // b.cans.
    //
    // Return a or b ITSELF -- the reference -- not a new bin. The caller
    // then holds the same object, so adding cans to the bin that fuller
    // returned adds them to a (or b).
    //
    // Example: a has 50 cans, b has 20:  fuller(a, b) returns a
    // Example: a has 30 cans, b has 30:  fuller(a, b) returns a
    // ---------------------------------------------------------------
    public static RecyclingBin fuller(RecyclingBin a, RecyclingBin b)
    {
        // TODO Part 6: return the bin with more cans (a on a tie)
        return null;
    }
}
