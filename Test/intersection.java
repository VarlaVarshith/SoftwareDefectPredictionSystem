import java.util.Scanner;
public class intersection {
    public static void main(String args[]){
            try (Scanner sc = new Scanner(System.in)) {
                for (int t=0;t<sc.nextInt(); t++){
                    int n= sc.nextInt();
                    
                    int[] arr = new int[n];
                    
                    int[] res = new int[10];
                    int[] fin = new int[10];

                    for(int i=0; i<n; i++){
                        arr[i]=sc.nextInt();}
                    int m=sc.nextInt();
                    int[] arr2 = new int[m];
                    for(int i=0; i<m; i++){
                        arr2[i]=sc.nextInt(); }         
                    int f=0;
                    
                    for(int i=0; i<arr.length; i++){
                        for(int j=0; j<arr2.length; j++){
                        if(arr[i] == arr2[j]){
                            res[f]=arr[i];
                            f++;
                        }}}
                    f=1;;    
                    for(int i=0; i<res.length; i++){
                        for(int j=0; j<fin.length;j++){
                            if (res[i]==fin[j] && i!=j){
                                f=0;
                                break;}}
                        if(f==1){
                            System.out.print(res[i]+" ");
                            fin[i]=res[i];
                          }else{f=1;}  }
                         }}}} 

                    
                

