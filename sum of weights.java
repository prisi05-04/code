2. Given a set of numbers like &lt;10, 36, 54,89,12&gt; we want to find sum of weights based on the
following conditions
    1. 5 if a perfect square
    2. 4 if multiple of 4 and divisible by 6
    3. 3 if even number
And sort the numbers based on the weight and print it as follows
&lt;10,its_weight&gt;,&lt;36,its weight&gt;&lt;89,its weight&gt;
Should display the numbers based on increasing order.


public class Main
{
	public static void main(String[] args) {
		int[] number = {10, 36, 54, 89, 12};
		int n=number.length;
		
		int[] w=new int[n];
		for(int i=0;i<n;i++){
		    int num=number[i];
		    int cw=0;
		    double sqrt = Math.sqrt(num);
		    if(sqrt == (int) sqrt){
		        cw+=5;
		    }
		    if(num%4==0 && num%6==0){
		        cw+=3;
		    }
		    if(num%2==0){
		        cw+=4;
		    }
		    w[i]=cw;
		    
		}
		for(int i=0;i<n;i++){
		    for(int j=0;j<n-i-1;j++){
		        if(w[j]>w[j+1]){
		            int temp = w[j];
		            w[j]=w[j+1];
		            w[j+1]=temp;
		          
		            
		            int tempnum= number[j];
		            number[j] = number[j+1];
		            number[j+1] = tempnum;
		        }
		        
		        
		    }
		}
		
		for(int i=0;i<n;i++){
		    System.out.println("<" + number[i] + "," + w[i] +">");
		    
		if(i<n-1){
		    System.out.println(",");
		    
		}
	}
}
}
