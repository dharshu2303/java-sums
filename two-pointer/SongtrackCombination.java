import java.util.*;
public class SongtrackCombination {
    public static int songtrack(int airtime, int[] songs, int n) {
        Arrays.sort(songs);
        int count = 0;
        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;
            while (left < right) {
                int sum = songs[i] + songs[left] + songs[right];
                if (sum == airtime) {
                    count++;
                    left++;
                    right--;
                }
                else if (sum < airtime) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int airtime = sc.nextInt();
        int n = sc.nextInt();
        int[] songs = new int[n];
        for (int i = 0; i < n; i++) {
            songs[i] = sc.nextInt();
        }

        System.out.println(songtrack(airtime, songs, n));
    }
}