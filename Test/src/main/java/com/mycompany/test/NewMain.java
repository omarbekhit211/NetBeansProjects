
/*



 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.test;
import java.awt.FileDialog;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 *
 * @author omar
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        // TODO code application logic here
        var dghrb = "moa";
        IO.println("DFgfg");
        System.out.println(dghrb);
//        ObjectOutputStream oo = new ObjectOutputStream(new FileOutputStream("text.txt",false));
//        String name = "fgd";
//        
//        oo.writeObject(name);
//        ObjectInputStream oi = new ObjectInputStream(new FileInputStream("text.txt"));
          File f = new File("text.txt");
        
          
          FileOutputStream fos = new FileOutputStream(f, true);
          FileInputStream fis = new FileInputStream(f);
          byte [] b = new byte[2];
          b[0]='s';
          b[1]=97;
          fos.write(b);
          fos.write('c');
          fos.write("or".getBytes());
          fos.flush();
          
          byte []bb = fis.readNBytes(2);
          for (int i=0; i<bb.length; i++) {System.out.println(bb[i]);}
          int data ;
          while((data= fis.read()) !=-1) {System.out.println(data); }
          System.out.println("\n");
          //
          
          FileReader fileReader = new FileReader(f);
          FileWriter fileWriter = new FileWriter(f, true);
          fileWriter.write("hi,");
          fileWriter.write(97);
          char[] cbuf= new char[3];
          cbuf[0]='O';
          cbuf[1]='M';
          cbuf[2]='A';
          fileWriter.write(cbuf);
          fileWriter.flush();
//          for(int i=0; i<cbuf.length; i++){System.out.println();}
// printed 3 , why??
          System.out.println(fileReader.read(cbuf));
          
          // print (or) which is the previous message above that read already
          System.out.println(fileReader.readAllAsString()+"\n");
          
          //
          BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
          BufferedReader bufferedReader = new BufferedReader(fileReader);
          bufferedWriter.write("Hi,");
          bufferedWriter.newLine();
          bufferedWriter.write(cbuf, 0, 2);
          bufferedWriter.write(97);
          bufferedWriter.flush();
          // supposed be OMa
          
          
          System.out.println(bufferedReader.readLine());
          System.out.println(bufferedReader.readAllAsString());
          
          PrintWriter pw = new PrintWriter(fileWriter, true){@Override public String toString(){return "hii";}};
          pw.println(pw.toString());
          pw.print("hrllo,omar");
          pw.write("hello,omar\n Text:");
          pw.println(pw);
          pw.println(".");
          pw.flush();
          Scanner sc = new Scanner(f);
         
          sc.useDelimiter(",");
          System.out.println(sc.nextLine());
          
          ObjectOutputStream oos = new ObjectOutputStream(fos);
          oos.writeObject(oos);
          ObjectInputStream ois = new ObjectInputStream(fis);
          ois.readObject();
          
          
         
                  
          
        
}
}