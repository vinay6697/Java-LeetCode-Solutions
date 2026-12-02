class Solution {
    public int[][] flipAndInvertImage(int[][] image)
    {
        for(int[] row:image)
        {
            //reverse the array
            for(int i=0;i<(image[0].length+1)/2;i++)
            {
                //swap
                int temp=row[i] ^ 1;
                row[i]=row[image[0].length-i-1]^1;
                row[image[0].length-i-1]=temp;
                
            }
        }
        return image;
    }
    public int[][] flipAndInvertImage12(int[][] image) {

        for(int i=0;i<image.length;i++)
        {
            isReverse(image[i]);
        }

        for(int i=0;i<image.length;i++)
        {
            for(int j=0;j<image[i].length;j++)
            {
                if(image[i][j]==1)
                    image[i][j]=0;
                else
                    image[i][j]=1;
            }
        }

        return image;
        
    }

    public static int[] isReverse(int[] ar)
    {
        int i=0;
        int j=ar.length-1;
        while(i<j)
        {
            int temp=ar[i];
            ar[i]=ar[j];
            ar[j]=temp;

            i++;
            j--;
        }
        return ar;
    }
}