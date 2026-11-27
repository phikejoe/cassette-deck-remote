package cn.yuantuo.rmj701;
import java.util.Arrays;
public final class VerifySirc {
    static void check(boolean ok){ if(!ok)throw new AssertionError(); }
    public static void main(String[] args) {
        int[][] cases={{14,22},{14,75},{14,15},{14,14},{14,23},{14,48},{14,49},
            {14,30},{14,27},{14,28},{14,31},{14,24},{14,26},{14,25},{17,57},{17,48},{17,49},{17,50}};
        for(int[] input : cases){
            int[] p=Sirc.encode(input[0],input[1]);
            check(p.length==78);
            for(int i=0;i<p.length;i+=26){
                check(p[i]==2400 && p[i+1]==600);
                StringBuilder code=new StringBuilder();
                for(int j=i+2;j<i+26;j+=2){
                    check(p[j]==600 || p[j]==1200);
                    if(j<i+24)check(p[j+1]==600);
                    code.append(p[j]==1200?'1':'0');
                }
                code.reverse();
                check(Integer.parseInt(code.substring(0,5),2)==input[0]);
                check(Integer.parseInt(code.substring(5),2)==input[1]);
                check(Arrays.stream(p,i,i+26).sum()==45000);
            }
        }
        int[] play=Sirc.encode(14,26);
        check(Arrays.equals(Arrays.copyOf(play,14),new int[]{2400,600,600,600,1200,600,600,600,1200,600,1200,600,600,600}));
        try{Sirc.encode(32,0);throw new AssertionError();}catch(IllegalArgumentException expected){}
        try{Sirc.encode(0,128);throw new AssertionError();}catch(IllegalArgumentException expected){}
        System.out.println("18 key codes, 54 frames, Sony12 bit order and 45 ms period verified");
    }
}
