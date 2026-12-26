import java.util.*;

public class MinPlatform {
    public static void main(String[] args) {
        int[] arrival={900, 910, 920};
        int[] departure={930, 940, 950};

        // Arrays.sort(arrival);
        // Arrays.sort(departure);

        int i=0; int j=0;

        int platform=0; int maxPlatform=0;

        while(i<arrival.length && j<departure.length){
            if(arrival[i]<departure[j]){
                platform++;
                maxPlatform=Math.max(maxPlatform, platform);
                i++;
            }
            else{
                platform--;
                j++;
            }
        }
        IO.println(maxPlatform);
    }
}
