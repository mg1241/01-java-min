package ch06;

public class OperatorPriorityTest {
    public static void main(String[] args){
        //1.산술연산자 우선 순위: 곱셈이 덧셈보다 우선함
        int result1 = 5 + 3 * 2; // 11
        System.out.println("result1 = " + result1);

        //괄호를 사용하면 우선순위를 1순위로 높일 수 있음
        int result2 = (5 + 3) * 2; // 16
        System.out.println("result2 = " + result2);

        //2.비교연산자와 논리연산자의 우선순위는 비교연산자가 우선함
        boolean result3 = 10 > 5 && 3 < 1; //false
        System.out.println("result3 = " + result3);



    }

}
