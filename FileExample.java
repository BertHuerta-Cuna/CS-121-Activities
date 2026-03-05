import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileExample 
{
public static void main(String[] args) 
{
File file = new File("data.txt");
ArrayList<String> lines = new ArrayList<String>();

try
{
    Scanner fileScan = new Scanner(file);
    while(fileScan.hasNextLine())
    {
        String line = fileScan.nextLine();
        lines.add(line);
    }
    fileScan.close(); 
}

    catch(FileNotFoundException e)
    {
        System.err.println("There was a problem!" + e);
    }
  
    for(String s: lines)
    {
        System.out.println(s);
    }   

}
    
public void openFile(String fileName) throws FileNotFoundException
{
    Scanner newScnr = new Scanner(new File("tmp.txt"));

}




}
