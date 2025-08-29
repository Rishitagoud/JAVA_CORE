class AnagramString{ //not correct for all inputs
    public static void main(String args[]){
        String s1="listen";
        String s2="silent";
        boolean status=false;
        if(s1.length()==s2.length()){
        for(int i=0;i<s1.length();i++){
            for(int j=0;j<s2.length();j++){
                if(s1.charAt(i)==s2.charAt(j)){
                    status=true;
                    break;
                }
                else{
                    status=false;
                }
            }
        }
        }
        if(status==true){
            System.out.println("Anagram");
        }
        else{
            System.out.println("Not anagram");
        }
    }
}