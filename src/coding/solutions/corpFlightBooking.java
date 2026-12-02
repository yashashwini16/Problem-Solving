//1109. Corporate Flight Bookings

class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diff=new int[n+1];
         for (int[] booking : bookings) {
            int from = booking[0] - 1;  // Convert to 0-indexed
            int to   = booking[1] - 1;
            int seats = booking[2];
            diff[from] += seats;         // Start of range
            if (to + 1 <= n) diff[to + 1] -= seats;  // End of range + 1
        }
        // Reconstruct: take prefix sum
        int[] result = new int[n];
        result[0] = diff[0];
        for (int i = 1; i < n; i++)
            result[i] = result[i - 1] + diff[i];
        return result;
        
    }
}
