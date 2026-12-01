public class Main {
    public static void main(String[] args) {
        Solutions s = new Solutions();

        int[] ans = s.productExceptSelf(new int[]{1, 2, 3, 4});
        for (int i : ans) {
            System.out.println(i);
        }
    }
}