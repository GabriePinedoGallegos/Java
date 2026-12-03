/*
 * Demonstrate the if.
 * call this file "IfSample.java".
 */

class IfSample {
        public static void main(String args[]) {
                int x, y;

                x = 10;
                y = 20;

                if (x < y) System.out.println("x is less than y");

                x = x * 2;
                if (x == y) System.out.println("x now equal to y");

                x = x * 2;
                if (x > y) System.out.println("x now greather than y");

                //This wont display anything
                if (x == y) System.out.println("you won't see this");
        }
}

/*
Testing:

[GAINWELL\gpinedo@oktstlbatch java]$ java IfSample
x is less than y
x now equal to y
x now greather than y
[GAINWELL\gpinedo@oktstlbatch java]$


*/
