/*
Print out times tables from 0 to 12

@author Bert
@author Alfredo
@date 02/24/26
*/

public class LoopWritingInClass {
    
    public static void main(String[] args) 
    {
        // nested for loop
        
        // outer loop: all the rows
        
        // inner loop: one entire row correct
        for (int row = 0; row<13; row++)
        {

            
        for (int column = 0; column<13; column++)
            
        {
            System.out.print(" "+row * column+" "); 
        
        }
            System.out.print("\n");
    }        


    }    
}
