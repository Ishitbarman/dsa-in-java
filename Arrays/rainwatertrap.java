import java.util.*;
public class rainwatertrap {
    public static void trapwater(int height[]){
        int leftmax[] = new int[height.length];
        int rightmax[] = new int [height.length];

        if(height.length <= 2){
            System.out.println("No water can be trapped");
            return;
        }


        boolean ascending = true;
        boolean descending = true;
        for(int i=0;i<height.length-1;i++){
            if(height[i]<height[i+1]){
                descending = false;
            }
            if(height[i]>height[i+1]){
                ascending = false;
            }
        }
        if(ascending || descending){
            System.out.println("No water can be trapped");
            return;
        }


        int leftmaxbound = height[0];
        int rightmaxbound = height[height.length-1];

        for(int i=0;i<height.length;i++){
            if(height[i]>=leftmaxbound){
                leftmaxbound = height[i];
            }
            leftmax[i] = leftmaxbound;
        }

        for(int i=0;i<height.length;i++){
            if(height[height.length - 1 - i] >= rightmaxbound){
            rightmaxbound = height[height.length - 1 -i];
            }
            rightmax[height.length - 1 - i] = rightmaxbound;
        }

        int width = 1;
        int trapped[] = new int[height.length];
        
        for(int i=0;i<height.length;i++){
            int waterlevel = Math.min(leftmax[i],rightmax[i]);
            int trapwater = (waterlevel - height[i])*width;
            if(trapwater<=0){
                trapwater = 0;
            }
            trapped[i] = trapwater;
        }
        int totalwater = 0;
        for(int i=0;i<trapped.length;i++){
            totalwater += trapped[i];
        }
        System.out.println("Total water trapped is : " + totalwater);
    }

    public static void main(String args[]){
        int height[] = {4,2,0,6,3,2,5};
        trapwater(height);
    }
}
