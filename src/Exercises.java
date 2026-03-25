/*
 * Copyright 2014, Michael T. Goodrich, Roberto Tamassia, Michael H. Goldwasser
 *
 * Developed for use with the book:
 *
 *    Data Structures and Algorithms in Java, Sixth Edition
 *    Michael T. Goodrich, Roberto Tamassia, and Michael H. Goldwasser
 *    John Wiley & Sons, 2014
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */


/**
 * Code for end-of-chapter exercises on asymptotics.
 *
 * @author Michael T. Goodrich
 * @author Roberto Tamassia
 * @author Michael H. Goldwasser
 */
class Exercises {

  /** Returns the sum of the integers in given array. */
  public static int example1(int[] arr) {
    int n = arr.length, total = 0;
    for (int j=0; j < n; j++)       // loop from 0 to n-1
      total += arr[j];
    return total;
  }
/*
Big-Oh characterization: O(n)
 This method iterates through the array once, performing a
 constant-time operation (addition) in each iteration.  Therefore,
 the running time is directly proportional to the size of the array (n).
 */

  /** Returns the sum of the integers with even index in given array. */
  public static int example2(int[] arr) {
    int n = arr.length, total = 0;
    for (int j=0; j < n; j += 2)    // note the increment of 2
      total += arr[j];
    return total;
  }
/*
Big-Oh characterization: O(n)
 Although the loop increments by 2, it still iterates through
 roughly half of the array elements.  The dominant factor is still the
 single loop that scales linearly with the input size n.  Constant
 factors are dropped in Big-Oh notation.
 */

  /** Returns the sum of the prefix sums of given array. */
  public static int example3(int[] arr) {
    int n = arr.length, total = 0;
    for (int j=0; j < n; j++)       // loop from 0 to n-1
      for (int k=0; k <= j; k++)    // loop from 0 to j
        total += arr[j];
    return total;
  }
/*
Big-Oh characterization: O(n^2)
 This method has nested loops. The outer loop runs n times.
 The inner loop runs from 0 to j, meaning it runs a maximum of n
 times (when j is n-1).  The total number of operations is proportional
 to 1 + 2 + 3 + ... + n, which is a well-known sum that equals n(n+1)/2.
 This simplifies to O(n^2).
*/

  /** Returns the sum of the prefix sums of given array. */
  public static int example4(int[] arr) {
    int n = arr.length, prefix = 0, total = 0;
    for (int j=0; j < n; j++) {     // loop from 0 to n-1
      prefix += arr[j];
      total += prefix;
    }
    return total;
  }
/*
Big-Oh characterization: O(n)
This method has a single loop that iterates through the array once.
Inside the loop, the operations are constant time.  Therefore, the
running time is linear with respect to n.
*/

  /** Returns the number of times second array stores sum of prefix sums from first. */
  public static int example5(int[] first, int[] second) { // assume equal-length arrays
    int n = first.length, count = 0;
    for (int i=0; i < n; i++) {     // loop from 0 to n-1
      int total = 0;
      for (int j=0; j < n; j++)     // loop from 0 to n-1
        for (int k=0; k <= j; k++)  // loop from 0 to j
          total += first[k];
      if (second[i] == total) count++;
    }
    return count;
  }
/*
Big-Oh characterization: O(n^3)
This method has three nested loops. The outermost loop runs n times.
The middle loop also runs n times. The innermost loop runs from 0 to j,
 meaning it runs a maximum of n times. Therefore, the overall running time
 is proportional to n * n * n, which is O(n^3).
*/

}
