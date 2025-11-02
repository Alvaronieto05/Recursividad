
public class Perfecto {
//	private static int sumaPerfecto(int perf) {
//		int sum = 0;
//		for(int i = 1;i<perf;i++)
//			if(perf%i==0)
//				sum+=i;
//		return sum;
//	}
	
	private static int sumaPerfecto(int perf) {
		return sumaPerfecto(1,perf);
	}
	
	private static int sumaPerfecto(int factor, int perf) {
		if(factor >= perf)
			return 0;
		if(perf%factor!=0)
			return sumaPerfecto(factor+1,perf);
		return factor+sumaPerfecto(factor+1,perf);
	}
	
	public static boolean esPerfecto(int perf) {
		return perf == sumaPerfecto(perf);
	}
	
	public static void main(String[] args) {
		int N = 100000;
		for(int i = 0;i<N;i++)
			if(esPerfecto(i))
				System.out.println(i);
	}
}
