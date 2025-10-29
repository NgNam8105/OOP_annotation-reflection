public class Mathcheck {
    private boolean snt(int n){
        if(n < 2){
            return false;
        }
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
    private int thuaso(int n){
        if(n == 0){
            return 1;
        }
        else{
            return n * thuaso(n-1);
        }
    }
    private int fb(int n){
        if(n <= 1) return n;
        else{
            return fb(n-1) + fb(n-2);
        }
    }
    private boolean stn(String n){
        int l = 0;
        int r = n.length() - 1;
        while(l < r){
            if(n.charAt(l) != n.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    @Before
    public void setup(){
        System.out.println("Bat dau chay test Mathcheck ");
    }
    @Mytest
    public void testsnt(){
        if(!snt(7))
            throw new RuntimeException("snt check failed ");

    }
    @Mytest
    public void testfb(){
        if(fb(6) != 8){
            throw new RuntimeException("fb check failed");
        }
    }
    @Mytest
    public void testthuaso(){
        int result = thuaso(5);
        if(result != 120)
            throw new RuntimeException("thuaso check failed ");

    }
    @Mytest
    public void teststn(){
        String n = "244432";
        if(!stn(n)){
            throw new RuntimeException("stn check failed");
        }

    }
    @After
    public void tearDown(){
        System.out.println("Ket thuc test Mathcheck \n");
    }
}
