/********************************************
*	AUTHOR:	JANELLE YAMBAO
* COLLABORATORS: RECIEVED HELP FROM DISCORD
*	COURSE:	CS 111 Intro to CS I - Java
*	LAST MODIFIED: 16 APRIL 2025
********************************************/

/********************************************
*	ArrayMethods
*********************************************
*	PROGRAM DESCRIPTION:
*	Collection of useful methods for int arrays.
*********************************************
*	ALGORITHM:
* FOR i = 0 to array.length - 1
*   SET minIndex = CALL indexOfMin(array, i)
*
*   IF minIndex != i
*     CALL swap (array, i, minIndex)
*   END IF
* END FOR
*
*********************************************

/* UML CLASS DIAGRAM:
-----------------------------------------
ArrayMethods
-----------------------------------------
-----------------------------------------
+ arrayString(array : int[]) : String //static
+ swap(array : int[], a : int, b : int) : void //static
+ indexOfMin(array : int[], startIndex : int) : int //static
+ reverse(array : int[]) : void //static
+ selectionSort(array : int[]) : void //static
-----------------------------------------
*/

public class ArrayMethods
{
  /**DESCRIPTION: Returns the array as a String to output something like { 1, 2, 3 } */
  public static String arrayString(int[] a)
  {
    String result = "{ ";

    for(int i = 0; i < a.length; i++)
    {
      result += a[i];

      if(i < a.length - 1)
      {
        result += ", ";
      }
    }

    result += " }";
    return result;

  }
  
  /**DESCRIPTION: Swaps values at indexes a and b in the array */
  public static void swap(int[] array, int a, int b)
  {
    int temp = array[a];
    array[a] = array[b];
    array[b] = temp;
  }
	
	/**DESCRIPTION: Returns index of smallest value */
  public static int indexOfMin(int[] array, int startIndex)
  {
    int minIndex = startIndex;

    for(int i = startIndex + 1; i < array.length; i++)
    {
      if(array[i] < array[minIndex])
      {
        minIndex = i;
      }
    }

    return minIndex;
  }

	/**DESCRIPTION: Reverses array in place using swap() */
  public static void reverse(int[] array)
  {
    for(int i = 0; i < array.length / 2; i++)
    {
      int oppositeIndex = array.length - 1 - i;
      swap(array, i, oppositeIndex);
    }
  }

	/**DESCRIPTION: Sorts the array using selection sort by ascending order*/
  public static void selectionSort(int[] array)
  {
    for(int i = 0; i < array.length - 1; i++)
    {
      int minIndex = indexOfMin(array, i);

      if(minIndex != i);
      {
        swap(array, i, minIndex);
      }
    }
  }

}

