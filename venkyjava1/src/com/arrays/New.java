package com.arrays;

public class New {

		    public static void moveZerosToEnd(int[] nums) {
		        int index = 0;
 // Move non-zero elements forward
		        for (int num : nums) {
		            if (num != 0) {
		        nums[index++] = num;
		              
		            }
		        }
		    }
//		        // Fill remaining positions with zeros
//		        while (index < nums.length) {
//		            nums[index++] = 0;
//		        }
//		    }

		    public static void main(String[] args) {
		        int[] arr = {0, 1, 0, 3, 12};
		        moveZerosToEnd(arr);

//		        for (int n : arr) {
//		            System.out.print(n + " ");
//		        }
		    }
		}



