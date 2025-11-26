package h3;

public class H3_Main {
public static void main(String[] args) {
	int[] a = {2,1,3,4,5};
	int[] b = {1,2,3,4,4};
	int[] a1 = {1,2,3};
	int[] b1 = {1,2,3};        // true

	int[] a2 = {5,5,5};
	int[] b2 = {5,5,5};        // true

	int[] a3 = {};
	int[] b3 = {};  
	System.out.println(compareArraysVal(a2, b2));
}
public static boolean compareArraysVal(int[] a, int[] b) {
	if (a.length!=b.length) return false;
	int[] used = new int[b.length];
	for (int i = 0; i < used.length; i++) {
		used[i] = 0;
	}
	for (int i = 0; i < b.length; i++) {
		boolean check = false;
		for (int j = 0; j < a.length; j++) {
			if (used[j] ==0 && b[i] == a[j]) {
				used[j]++;
				check = true;
				break;
			}
		}
		if (!check) return false; 
	}
	return true;
}
}
