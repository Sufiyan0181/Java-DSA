public class ShortestPath {
    static float displacement(String str){
        int n= str.length();
        int y = 0;
        int x = 0;
        for (int i = 0; i < n; i++) {
            if(str.charAt(i)=='N') y++;
            else if(str.charAt(i)=='S') y--;
            else if(str.charAt(i)=='E') x++;
            else x--;
        }
        int x2 = x*x;
        int y2 = y*y;
        return (float)Math.sqrt(x2 + y2);
    }

    public static void main(String[] args) {
        String str = "WNEENESENNN";
        float ans = displacement(str);
        System.out.println(ans);
    }
}
