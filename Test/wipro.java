class U {

    public int findKey(int input1, int input2, int input3){

        String s1 = input1+""
        String s2 = input2+""
        String s3 = input3+""

        int i = Integer.parseInt(s1.charAt(0));
        int j = Integer.parseInt(s2.charAt(1));

        int k=input3.charAt(0);
        for (int i=1; i<input3.length(); i++){
            if (k > Integer.parseInt(input3.charAt(i))){
                k = Integer.parseInt(input3.charAt(i));
            }
        }
        
        return (i*j)+k;

    }
}

class M {
    public static void main(String args[]){
        U o = new U();
        System.out.println(o.findKey(3521,2452,1352));
    }
}