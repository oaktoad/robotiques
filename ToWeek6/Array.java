package ToWeek6;



public class Array {
    public static void main(String[] b)
    {
        int reverb[][] = new int[1][3];
        reverb[0][0] = 5;
        reverb[0][1] = 10;
        reverb[0][2] = 15;
        // Using Enhanced For Loop
        for(int[] n: reverb) 
        {
            for(int m: n)
            {
                System.out.println(m);
            }
        }
        
}
        
       
}
