public class main53 {
    public static void main(String[] args) {
        int[]a = {1,2,3,4,4,5};
    int d = sumArray(a);
        System.out.println(d + " сума масиву");
    }
    public static int sumArray(int[]a) {
        int dsum = 0;
    for (int i = 0; i<a.length;i++){
        dsum = dsum + a[i];
    }
    return dsum;
    }
}