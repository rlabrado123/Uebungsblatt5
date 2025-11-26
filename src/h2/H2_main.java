package h2;

public class H2_main {
public static void main(String[] args) {
	int[] a = {1,2,3,4,5};
	int[] b = {1,2,3,4,5,6};
	int[] a1 = {1,2,3};
	int[] b1 = {1,2,3};        // true

	int[] a2 = {5,5,5};
	int[] b2 = {5,5,5};        // true

	int[] a3 = {};
	int[] b3 = {};  
	System.out.println(compareArrays(a3, b3));
}
public static boolean compareArrays(int[] a, int[] b) {
	if (a.length!=b.length) return false;
	for (int i = 0; i < b.length; i++) {
		if (a[i]!=b[i]) {
			return false;
		}
	}
	return true;
}
}
