import java.util.*;
public class unique{
    public static void main(String args[]){
            try (Scanner sc = new Scanner(System.in)) {
                for (int t=0;t<sc.nextInt(); t++){
                    int n=sc.nextInt();
                    int[] arr = new int[n];
                    for(int i=0; i<n; i++){
                        arr[i]=sc.nextInt();
                    }
                    int found;
                    for(int i=0; i<n; i++){
                        found=0;
                        for(int j=0; j<n; j++)
                        {
                            if(arr[i]==arr[j] && i != j){
                                found=1;
                                break;   
                            }
                        }
                        if(found==0)
                        {
                            System.out.println(arr[i]);
                            break;
                        }}}}}}