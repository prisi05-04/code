 Java program that prints a diamond star pattern for the given input size = 3.


public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=0;i<n;i++){
		    for(int j=1;j<n-1;j++){
		        for(int k=0;k<i*2-1;k++){
		        System.out.println(" ");
		    }
		}
		}
		for(int i=n-1;i>=n;i--){
		    for(int j=1;j<n-1;j++){
		        for(int k=0;k<i*2-1;k++){
		           System.out.println("*");
		    }
		}
		}
	}
}