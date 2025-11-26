package h1;

public class H1_main {
public static void main(String[] args) {
	int[] a = {1,2,3,4,5};
	int[] b = {5,4,3,2,1,1};
	int[] a1 = {1,2,3};
	int[] b1 = {1,2,3};        // true

	int[] a2 = {5,5,5};
	int[] b2 = {5,5,5};        // true

	int[] a3 = {};
	int[] b3 = {};  
	System.out.println(isMirrorArray(a3, b3));
}
public static boolean isMirrorArray(int[] a, int[] b) {
	if (a.length != b.length) return false;
		for (int i = 0; i < b.length; i++) {
			if (a[i]!=b[b.length-1-i]) {
				return false;
			}
		}
		return true;

}
}
