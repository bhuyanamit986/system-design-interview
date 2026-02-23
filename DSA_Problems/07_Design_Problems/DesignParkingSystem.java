/**
 * LeetCode 1603: Design Parking System
 *
 * APPROACH: Simple Counter Array
 * - Track available spots for each car type (big=1, medium=2, small=3).
 * - addCar: decrement the count if available, return success/failure.
 *
 * Time: O(1)   Space: O(1)
 */
public class DesignParkingSystem {

    private int[] spots;

    public DesignParkingSystem(int big, int medium, int small) {
        spots = new int[]{0, big, medium, small};
    }

    public boolean addCar(int carType) {
        if (spots[carType] > 0) {
            spots[carType]--;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        DesignParkingSystem ps = new DesignParkingSystem(1, 1, 0);
        System.out.println(ps.addCar(1)); // true  (big)
        System.out.println(ps.addCar(2)); // true  (medium)
        System.out.println(ps.addCar(3)); // false (no small spots)
        System.out.println(ps.addCar(1)); // false (big full)
    }
}
