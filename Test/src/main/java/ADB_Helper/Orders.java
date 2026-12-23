/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ADB_Helper;

import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author omar
 */
public class Orders extends Object {
    String command;
    ProcessBuilder processBuilder = new  ProcessBuilder(command);
    public static void adb() throws IOException
    {
        ProcessBuilder processBuilder = new ProcessBuilder("adb");
        Process process = processBuilder.start();
        InputStreamReader inputStreamReader= new InputStreamReader(process.getInputStream());
        System.out.println(inputStreamReader.readAllAsString());
        // write here
//        if (inputStreamReader.readAllAsString().contains(s)){}
    
        
    }
    public static void adbDevices() throws IOException
    {
        ProcessBuilder processBuilder = new ProcessBuilder("adb ");
        Process process = processBuilder.start();
        InputStreamReader inputStreamReader= new InputStreamReader(process.getInputStream());
        System.out.println(inputStreamReader.readAllAsString());
         if (inputStreamReader.readAllAsString().contains("List of devices attached\n")){System.out.println("Make sure to plug USB to Your Phone and activate USB debugging in Developer Option in Settings");}
    }
    
    public static void Push() throws IOException
    
    {   System.out.println("Push ,but before choose your Pc Path "); 
        MyPC.FileAndDirectory();
        System.out.println("Choose your phone path now");
//         ProcessBuilder processBuilder = new ProcessBuilder("adb push " + MyPC.getSave() + " /sdcard/Movies");
//        Process process = processBuilder.start();
//        InputStreamReader inputStreamReader= new InputStreamReader(process.getInputStream());
//        System.out.println(inputStreamReader.readAllAsString());
    }
    public static void Pull() throws IOException
    
    {   System.out.println("Pull ,but before choose your Pc Path "); 
        MyPC.DirectoryOnly();
        System.out.println("Choose your phone path now");
//         ProcessBuilder processBuilder = new ProcessBuilder("adb pull " + MyPC.getSave() + " /sdcard/Movies");
//        Process process = processBuilder.start();
//        InputStreamReader inputStreamReader= new InputStreamReader(process.getInputStream());
//        System.out.println(inputStreamReader.readAllAsString());
    }
    
}
