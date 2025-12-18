// Translate the following Python code to Java

/* Python code to be translated:
def main():
    basic_list = [1, 2, 3, 4, 5] # One-dimensional list

        two_d_list = [ # Two-dimensional list
            [1, 2, 3],
            [4, 5, 6]
        ]

        three_d_list = [ # Three-dimensional list
            [
                [1, 2], [3, 4]
            ],
            [
                [5, 6], [7, 8]
            ],
            [
                [9, 10], [11, 12]
            ]
        ]

        # Variables that classify the list based on their dimensions
        length = basic_list[1] + basic_list[2]
        area = two_d_list[0][1] * two_d_list[1][2]
        volume = three_d_list[0][1][0] * three_d_list[1][0][1] * three_d_list[2][1][1]

        print(f"The 1D list is {basic_list} and the length variable is {length}.")
        print(f"The 2D list is {two_d_list} and the area variable is {area}.")
        print(f"The 3D list is {three_d_list} and the volume variable is {volume}.")
    main()
*/

import java.util.Arrays;

public class Translate {
    public static void main(String[] args) {
        int[] basicList = {1, 2, 3, 4, 5}; // One-dimensional list
        int[][] twoDList = { // Two-dimensional list
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][][] threeDList = { // Three-dimensional list
            {
                {1, 2}, 
                {3, 4}
            },
            {
                {5, 6}, 
                {7, 8}
            },
            {
                {9, 10}, 
                {11, 12}
            }
        };

        int length = basicList[1] + basicList[2];
        int area = twoDList[0][1] * twoDList[1][2];
        int volume = threeDList[0][1][0] * threeDList[1][0][1] * threeDList[2][1][1];

        System.out.println("The 1D list is " + Arrays.toString(basicList) + " and the length variable is " + length + ".");
        System.out.println("The 2D list is " + Arrays.deepToString(twoDList) + " and the area variable is " + area + ".");
        System.out.println("The 3D list is " + Arrays.deepToString(threeDList) + " and the volume variable is " + volume + ".");
    }
}