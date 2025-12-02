
public class WaterFlowing 
{
    static int[][] map1 = {
            { 100,  200,  200,  200,   200,   200,   200,   200,   200,  200 },
            { 200,  200,  200,  200,   200,   200,   200,   200,   200,  200 },
            { 200,  10,   200,  200,   200,   200,   200,   200,   200,  200 },
            { 200,  11,   10,   200,   200,   6,     85,    84,    83,   200 },
            { 200,  200,  14,   15,    59,    200,   86,    200,   82,   200 },
            { 200,  11,   12,   200,   200,   200,   87,    200,   81,   200 },
            { 200,  10,   200,  200,   90,    89,    88,    200,   200,  200 },
            { 200,  9,    8,    200,   200,   200,   200,   200,   200,  200 },
            { 200,  200,  7,    200,   200,   200,   200,   200,   200,  200 },
            { 200,  98,   6,    200,   200,   200,   200,   200,   200,  200 }
    };
    static int[][] map2 = {
            { 100,  99,  200,  200,  200,  200,  200,  200,  200,  200 },
            { 200,  98,  200,  200,  200,  200,  200,  200,  200,  200 },
            { 200,  97,  96,   200,  200,  200,  200,  200,  200,  200 },
            { 200,  200, 95,   200,  200,  200,  85,   84,   83,   200 },
            { 200,  200, 94,   93,   92,   200,  86,   200,  82,   200 },
            { 200,  150, 200,  200,  91,   200,  87,   200,  81,   200 },
            { 200,  200, 200,  200,  90,   89,   88,   200,  80,   200 },
            { 200,  150, 100,  200,  200,  200,  200,  200,  79,   200 },
            { 200,  200, 200,  200,  200,  200,  200,  200,  78,   77  },
            { 200,  98,  200,  200,  200,  200,  200,  200,  200,  76  }
    };

    public static void main(String[] args) {
        System.out.println("ANSWER ---> " + canFlowOff(map1, 4, 5)); // True
        System.out.println("ANSWER ---> " + canFlowOff(map2, 2, 2)); // True
        System.out.println("ANSWER ---> " + canFlowOff(map1, 1, 4)); // False
    }

    public static boolean canFlowOff(int[][] map, int row, int col)
    {
        // First, check if the current coordinates are on an edge
        if(row == 0 || row == map.length - 1 || col == 0 || col == map[row].length - 1)
        {
            return true;
        } else if (!(map[row][col] <= map[row - 1][col] && map[row][col] <= map[row + 1][col] && map[row][col] <= map[row][col - 1] && map[row][col] <= map[row][col + 1]))
        {
            // As long as there are possible moves, look at each POSSIBLE PATH
            if (map[row - 1][col] < map[row][col])
            {
                if (canFlowOff(map, row - 1, col))
                {
                    System.out.println("Going left");
                    return true;
                }
            }
            if (map[row + 1][col] < map[row][col]) {
                if(canFlowOff(map, row + 1, col))
                {
                    System.out.println("Going right");
                    return true;
                } 
            }
            if (map[row][col - 1] < map[row][col]){
                if(canFlowOff(map, row, col - 1))
                {
                    System.out.println("Going up");
                    return true;
                } 
            }
            if (map[row][col + 1] < map[row][col])
            {
                if (canFlowOff(map, row, col + 1))
                {
                    System.out.println("Going down");
                    return true;
                } 
            } 

            // If we reach a dead end...
            System.out.println("ENDED");
            return false;
        } else {
            System.out.println("No known moves");
            return false;
        }
    }
}