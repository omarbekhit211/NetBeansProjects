/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ADB_Helper;

import java.io.File;
import java.io.FileFilter;
import java.util.Scanner;

/**
 *
 * @author omar
 */
public class MyPC {
     private static  String save;

    public static String getSave() {
        return save;
    }
     
        static  File file = new File("/home/omar/");

     
       static FileFilter d = new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isFile()||pathname.isDirectory();
            }
        };
              static  File[] f1 = file.listFiles(d);
              static boolean check= true;

      static File ff = null;
          static Scanner input;
           static String in;
    public static void FileAndDirectory(){
       
       //            File[] f12 =   file.listFiles();
//            for (File f2 : f12)
//            { if (f2.isDirectory()){System.out.println(f2);}
//            }
        // OR\
        
        
        
      
       showListFileAndDirectory();
        
       check = true;
        while(check){
        try{
            String u= null;
        if(ff.getAbsoluteFile().isDirectory()){
        System.out.println("Are you want to access specific file from this folder (y or n) ");
         u= input.next();
         if(u.toLowerCase().contains("y"))
         {  //List of  inner files
              System.out.println("Your files list is :");File[]fff =ff.listFiles(d);
            for (File f2 : fff) {

                System.out.println(f2);}
                      System.out.println("Write your choice now (String  word only)");
                 
               in = input.next();
            //Search
               for (File f2:fff) {
                if (f2.getAbsolutePath().toLowerCase().contains(in.toLowerCase())) {
                    save = f2.getAbsolutePath();
                     System.out.println("Are you sure you want this path: "+ save+ " y or n");
                in = input.next();
                if(in.toLowerCase().contains("y")){
                System.out.println("Path Saved Successfully " + save); ff = f2.getAbsoluteFile();
                 check= false;      break;                             }
               
                    
                                                                                   
                                
        
           else if(in.toLowerCase().contains("n")) {System.out.println("If two paths has the same name write the unique name. Try again");check = true;break;}
                else {System.out.println("Try again");check = true;  showListFileAndDirectory();break;} } }}
        else if(u.toLowerCase().contains("n")){System.out.println("If two paths has the same name write the unique name. Try again in the preivous list");check= true;showListFileAndDirectory();break;}
        else {System.out.println("Try again"); check = true;showListFileAndDirectory();}  }
         
        }
        catch(NullPointerException e){System.out.println("e");}
        // this is the problem here it make me input twice or more
//        input.hasNext();
//            if(input.hasNextLine()){System.out.println("Saved Successfully");input.close();}
        }}
    public static void DirectoryOnly(){
//       File file = new File("/home/omar/");
//       FileFilter d = new FileFilter() {
//            @Override
//            public boolean accept(File pathname) {
//                return pathname.isDirectory();
//            }
//        };
       
       //            File[] f12 =   file.listFiles();
//            for (File f2 : f12)
//            { if (f2.isDirectory()){System.out.println(f2);}
//            }
        // OR
        
                FileFilter filefilter =new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isDirectory(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            }
        };
        f1 = file.listFiles(filefilter); 
        do{
            
         showList();
        Scanner input = new Scanner(System.in);
        String in;
        System.out.println("Write your choice now (String  word only)");

        in = input.next();
        // this is the problem here it make me input twice or more
//        input.hasNext();
//            if(input.hasNextLine()){System.out.println("Saved Successfully");input.close();}
      
                      
                 
               
            for (File f2:f1) {
                if (f2.getAbsolutePath().toLowerCase().contains(in.toLowerCase())) {
                    save = f2.getAbsolutePath();
                     System.out.println("Are you sure you want this path: "+ save+ " y or n");
                 in = input.next();
                if(in.toLowerCase().contains("y")){
                System.out.println("Path Saved Successfully " + save); File ff = f2.getAbsoluteFile();
                 check= false;                                }
                else if(in.toLowerCase().contains("n")) {System.out.println("If two paths has the same name write the unique name. Try again");check = true; break;}
                else {System.out.println("Try again");check = true; break;}
                  }  }
        } while(check);
}
    public static  void showList()
    {
          System.out.println("Your files list is :");
        for (File f2 : f1) {
            System.out.println(f2);
        }
    }
    public static void showListFileAndDirectory()
    {
          do{
        showList();
      
        input = new Scanner(System.in);
        
       
        System.out.println("Write your choice now (String  word only)");
        
        in = input.next();
        for (File f2 : f1) {
            if (f2.getAbsolutePath().toLowerCase().contains(in.toLowerCase())) {
                save = f2.getAbsolutePath();
                System.out.println("Are you sure you want this path: "+ save+ " y or n");
                in = input.next();
                if(in.toLowerCase().contains("y")){
                ff = f2.getAbsoluteFile();
                    if(!ff.isDirectory()){System.out.println("Path Saved Successfully " + save);} check = false;break;
            }
                else if(in.toLowerCase().contains("n")) {System.out.println("If two paths has the same name write the unique name. Try again");check= true;break;}
                else {System.out.println("Try again"); check = true;break;}
            }
        }} while(check);
    }
    public static void ShowInnerList()
    {
               System.out.println("Your files list is :");File[]fff =ff.listFiles(d);
            for (File f2 : fff) {

                System.out.println(f2);}
                      System.out.println("Write your choice now (String  word only)");
                 
               in = input.next();
            for (File f2:fff) {
                if (f2.getAbsolutePath().toLowerCase().contains(in.toLowerCase())) {
                    save = f2.getAbsolutePath();
                     System.out.println("Are you sure you want this path: "+ save+ " y or n");
                in = input.next();
                if(in.toLowerCase().contains("y")){
                System.out.println("Path Saved Successfully " + save); ff = f2.getAbsoluteFile();
                 check= false;      break;           }}}                  
      
    }
}
