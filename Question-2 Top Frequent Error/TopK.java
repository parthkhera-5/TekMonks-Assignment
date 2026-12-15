import java.util.*;
public class TopK{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of N");
        int n = sc.nextInt();
        System.out.println("Enter the top k value");
        int k = sc.nextInt();

        System.out.println("Enter the error codes:");
        String arr[] = new String[n];
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.next();
        }
        HashMap<String, Integer> map = new HashMap<>();
        
        for(int i=0; i<arr.length; i++){
            String key = arr[i].toUpperCase();
            map.put(key, map.getOrDefault(key, 0)+1);
        }

        System.out.println("The error codes with frequency greater than K are:");
        for(String ele:map.keySet()){
            if(map.get(ele)>k){
                System.out.println(ele+" "+map.get(ele));
            }
        }
    }
}