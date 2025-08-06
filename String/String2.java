public class String2 {
    public static int getShortestPath(String path) {
        int x = 0, y = 0;
        for (int i = 0; i < path.length(); i++) {
            char dir = path.charAt(i);
            if (dir == 'S') {
                y--;
            } else if (dir == 'N') {
                y++;
            } else if (dir == 'E') {
                x++;
            } else {
                x--;
            }
        }
        return (int) Math.sqrt(x * x + y * y);
    }

    public static void main(String[] args) {
        String direction = "WNEENESENNN";
        System.out.println("Shortest route " + getShortestPath(direction));
    }
}
