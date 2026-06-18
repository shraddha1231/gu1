package com.example;

import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import com.google.common.collect.ImmutableList;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ImmutableList<String> fruit=ImmutableList.of("Apple","Banana");
       System.out.println(fruit);
       
       File src = new File ("src.txt");
       File dest = new File("dest.txt");
       
       try{
       		FileUtils.copyFile(src, dest);
       		System.out.println("s");
       	}
       	catch(IOException e){
       	System.out.println("f"+e.getMessage());
    }
    }
}
