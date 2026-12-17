

public class ReverseSegments {
    public static void main(String[] args) {
        String ip = "Hi@how#are";
        String s="";
        for(int i=0;i<ip.length();i++){
            char c=ip.charAt(i);
            if(Character.isAlphabetic(c)){
                s=c+s;
            }
        }
        char ch[]=ip.toCharArray();
        int index=0;
        for(int i=0;i<ch.length;i++){
            if(Character.isAlphabetic(ch[i])){
                ch[i]=s.charAt(index);
                index++;
            }
        }
        System.out.println(new String(ch));
    }
}
