package JavaFundementals21;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JavaFundamentals2 {

    public static void main(String[] args) {

        int[] arr2 = {1,2,4,5,6,7,8,9,10,122};

        for(int i = 0; i < arr2.length; i++)
        {
            if (arr2[i] % 2 == 0)
            {
                System.out.println(arr2[i]);
                break;
            }
            else
            {
            	System.out.println(arr2[i] +"is not an even number");
            }
        }
        
        ArrayList<String> a = new ArrayList<String>();
        a.add("Martins");
        a.add("Jekabsons");
        a.add("Java");
        a.add("training");
        
        System.out.println(a.get(2));
        
        for(int i = 0; i<a.size();i++)
        {
        	System.out.println(a.get(i));
        }
        System.out.println("**********");
        for( String val:a)
        {
        	System.out.println(val);
        }
        
        //Is item present in array list
        System.out.println(a.contains("Selenium"));
        String{} name = {"Martin", "Jekabsons", "Java", "Training"}l
        List<String> nameArrayList = Arrays.asList(name)
        nameArrayList.contains("Training")

        
         
        
        //Create object of the class - object.method
    }
}