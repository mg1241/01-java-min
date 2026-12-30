package ch08;

public class ForSolve {
    public static void main(String[] args) {
        // 1~100 합계
        int sum = 0;
        for(int i = 1; i <= 100; i++){
            sum += i;
        }
        System.out.println(sum);

        // 1~100 홀수 합계
        int sum1 = 0;
        for(int i = 1; i <= 100; i += 2){
            sum1 += i;
        }
        System.out.println(sum1);

        // 1~100 짝수 합계
        int sum2 = 0;
        for (int i = 2; i <= 100; i += 2){
            sum2 += i;
        }
        System.out.println(sum2);
    }
}
