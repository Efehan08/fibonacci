class  Fibonacci6{
    //Recursive Proje: Fibonacci Serisi
    // 1 1 2(1+1) 3(2+1) 5(3+2) ...
    //f(5) = f(4) + f(3)
    //f(4) = f(3) + f(2)
    //f(3) = f(2) + f(1)
    //f(2) = f(1)

    static int fibo(int n) {
        if (n == 1 || n == 2)
            return 1;
        return fibo(n - 1) + fibo(n - 2);
    }
    public static void main(String[] args) {

        System.out.println(fibo(6));

    }
}