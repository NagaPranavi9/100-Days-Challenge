package DSAChallenge.Patterns;

class Solution {

    /*
    * * * * *
    * * * * *
    * * * * *
    * * * * *
    * * * * *
     */

    public void pattern1 (int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /*
    *
    * *
    * * *
    * * * *
    * * * * *
     */
    public void pattern2(int n){
        System.out.println();
        for (int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j<=i) {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }

    /*
    1
    1 2
    1 2 3
    1 2 3 4
    1 2 3 4 5
     */
    public void pattern3(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j<=i) {
                    System.out.print(j+" ");
                }
            }
            System.out.println();
        }
    }

    /*
    1
    2 2
    3 3 3
    4 4 4 4
    5 5 5 5 5
     */
    public void pattern4(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j<=i) {
                    System.out.print(i+" ");
                }
            }
            System.out.println();
        }
    }

    /*
    * * * * *
    * * * *
    * * *
    * *
    *
     */
    public void pattern5(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=n;j>0;j--){
                //or  for (int j = 1; j <= n - i + 1; j++) { -then if is not needed
                if(j>=i) {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
    /*
    1 2 3 4 5
    1 2 3 4
    1 2 3
    1 2
    1
     */
    public void pattern6(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                // or we can check j from 1 to j<= n -i+1;
                if(i+j<=n+1) {
                    System.out.print(j+" ");
                }
            }
            System.out.println();
        }
    }

    /*
             *
           * * *
         * * * * *
       * * * * * * *
     * * * * * * * * *
     */
    public void pattern7(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
/*
    * * * * * * * * *
      * * * * * * *
        * * * * *
          * * *
            *
 */
public void pattern8(int n){
    System.out.println();
    for (int i=1;i<=n;i++){
        for(int j=1;j<=i-1;j++){
            System.out.print("  ");
        }
        for(int j=1;j<=2*n-2*i+1;j++){
            System.out.print("* ");
        }
        System.out.println();
    }
}

    /*
         *
       * * *
     * * * * *
   * * * * * * *
 * * * * * * * * *
 * * * * * * * * *
   * * * * * * *
     * * * * *
       * * *
         *
     */
    public void pattern9(int n){
        System.out.println();
        for (int i=1;i<=n;i++) {
            //         spaces   stars
            //   1      4       1
            //   2      3       3
            //   3      2       5
            //   4      1       7
            //   5      0       9
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=1;i<=n;i++){
            //         spaces   stars
            //   1      0       9
            //   2      1       7
            //   3      2       5
            //   4      3       3
            //   5      4       1
            for(int j=1;j<=i-1;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=2*n-2*i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    /*
    *
    * *
    * * *
    * * * *
    * * * * *
    * * * *
    * * *
    * *
    *
     */
    public void pattern10(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i=1;i<n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /*
    1
    0 1
    1 0 1
    0 1 0 1
    1 0 1 0 1
     */
    public void pattern11(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print(1+" ");
                }else{
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }
    }
    /*
    1             1
    1 2         2 1
    1 2 3     3 2 1
    1 2 3 4 4 3 2 1
     */
    public void pattern12(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+ " ");
            }
            for(int j=1;j<=2*(n-i);j++) {
                System.out.print("  ");
            }
            for(int j=i;j>=1;j--) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    /*
    1
    2 3
    4 5 6
    7 8 9 10
    11 12 13 14 15
     */
    public void pattern13(int n){
        System.out.println();
        int count =1;
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(count++ + " ");
            }
            System.out.println();
        }
    }
    /*
    A
    A B
    A B C
    A B C D
    A B C D E
     */
    public void pattern14(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)('A'+j-1)+" ");
            }
            System.out.println();
        }
    }
    /*
    A B C D E
    A B C D
    A B C
    A B
    A
     */
    public void pattern15(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print((char)('A'+j-1)+" ");
            }
            System.out.println();
        }
    }
    /*
    A
    B B
    C C C
    D D D D
    E E E E E
     */
    public void pattern16(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)('A'+i-1)+" ");
            }
            System.out.println();
        }
    }

    /*
          A
        A B A
      A B C B A
    A B C D C B A
     */
    public void pattern17(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print((char)('A' + j -1) + " ");
            }
            for(int j=i-2;j>=0;j--){
                System.out.print((char)('A' + j) + " ");
            }
            System.out.println();
        }
    }

    /*
    E
    D E
    C D E
    B C D E
     */
    public void pattern18(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=n;j>n-i;j--){
                System.out.print((char)('A'+j-1)+" ");
            }
            System.out.println();
        }
    }
    /*
    * * * * * * * * * *
    * * * *     * * * *
    * * *         * * *
    * *             * *
    *                 *
    *                 *
    * *             * *
    * * *         * * *
    * * * *     * * * *
    * * * * * * * * * *
     */
    public void pattern19(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print("* ");
            }
            for(int j=1;j<=2*i-2;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=n-i+1;j++){
                System.out.print("* ");
            }

            System.out.println();
        }

        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            for(int j=1;j<=2*n-2*i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }

            System.out.println();
        }

    }

    /*
    *                 *
    * *             * *
    * * *         * * *
    * * * *     * * * *
    * * * * * * * * * *
    * * * *     * * * *
    * * *         * * *
    * *             * *
    *                 *
     */
    public void pattern20(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            for(int j=1;j<=2*n-2*i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }

            System.out.println();
        }

        for (int i=1;i<n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("* ");
            }
            for(int j=1;j<=2*i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=n-i;j++){
                System.out.print("* ");
            }

            System.out.println();
        }

    }
    /*
    * * * *
    *     *
    *     *
    * * * *
     */
    public void pattern21(int n){
        System.out.println();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==1 || i==n || j==1 || j==n) {
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    /*
    4 4 4 4 4 4 4
    4 3 3 3 3 3 4
    4 3 2 2 2 3 4
    4 3 2 1 2 3 4
    4 3 2 2 2 3 4
    4 3 3 3 3 3 4
    4 4 4 4 4 4 4
     */
    public void pattern22(int n) {
        System.out.println();
        for (int i=1;i<2*n;i++){
            for(int j=1;j<2*n;j++){
                int top = i-1;
                int left = j-1;
                int bottom = (2 * n - 1) - i;
                int right = (2 * n - 1) - j;

                int layer = Math.min(
                        Math.min(top, bottom),
                        Math.min(left, right)
                );

                System.out.print((n - layer) + " ");

            }
            System.out.println();
        }
    }


    public static void main(String[] args){
        Solution sl = new Solution();
        sl.pattern1(5);
        sl.pattern2(5);
        sl.pattern3(5);
        sl.pattern4(5);
        sl.pattern5(5);
        sl.pattern6(5);
        sl.pattern7(5);
        sl.pattern8(5);
        sl.pattern9(5);
        sl.pattern10(5);
        sl.pattern11(5);
        sl.pattern12(5);
        sl.pattern13(5);
        sl.pattern14(5);
        sl.pattern15(5);
        sl.pattern16(5);
        sl.pattern17(5);
        sl.pattern18(5);
        sl.pattern19(5);
        sl.pattern20(5);
        sl.pattern21(5);
        sl.pattern22(5);
    }
}