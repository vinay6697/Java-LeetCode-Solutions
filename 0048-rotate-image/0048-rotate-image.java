class Solution {
    public void rotate(int[][] matrix) {
        transpose(matrix);
        rowReverse(matrix);
    }

    public static int[][] transpose(int[][] ar)
	{
		for (int i = 0; i < ar.length; i++) {
			for (int j = i + 1; j < ar[i].length; j++) {
				int temp = ar[i][j];
				ar[i][j] = ar[j][i];
				ar[j][i] = temp;
			}
		}
		return ar;
	}

    public static int[][] rowReverse(int[][] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			int k=arr[0].length-1;
			for(int j=0;j<arr[i].length/2;j++)
			{
				int temp=arr[i][j];
				arr[i][j]=arr[i][k];
				arr[i][k]=temp;
				k--;
			}
		}
		return arr;
	}
}