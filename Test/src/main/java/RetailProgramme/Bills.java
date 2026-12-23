/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RetailProgramme;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.io.*;
import java.sql.SQLOutput;

/**
 *
 * @author omar
 */

//when i should make the class static or not!!
public  class Bills {
    private  static int count=1;
    private static int   ID;
    private LocalDateTime dateAndTime = LocalDateTime.now();
    
            public static int getID() {
                return ID;
            }

            public static void setID(int ID) {
                Bills.ID = ID;
            }


            public LocalDateTime getDateAndTime() {
                return dateAndTime;
            }

            public void setDateAndTime(LocalDateTime dateAndTime) {
                this.dateAndTime = dateAndTime;
            }
//    public static int sales( Products p)
            
//    {}
            
           
            
//          public static void reader(String filePath)
//          {
//              try{
//           FileInputStream fis = new FileInputStream(filePath);
//           File f = new File(filePath);
//           byte[] b = new byte[fis.available()];
//           byte []bb = new byte[(int)f.length()];
//          
//          int data = fis.read();
//           while(data !=-1){System.out.print((char)data);data = fis.read();}
//           System.out.format(" ","-------------------------------");
//                  System.out.println((char)fis.read(bb));
//why it show 8 when sout this line??
//                  fis.readNBytes(bb, 1,7 );
//                  
//                  
//                  byte [] bbd = fis.readAllBytes();
//                  
//                  
//                 for(int i =0;i<bbd.length;i++){System.out.print((char)bbd[i]);}
//             fis.close();
//           fis.read(b);
//            System.out.println("Reader method :"+(char)b[9]);
//                }
//            catch (FileNotFoundException e)
//            {
//            System.out.println(e +" Try Again later");
//            }
//            catch (IOException e)
//            {
//            System.out.println(e +" Try Again later");
//            }
//              catch(NullPointerException e){System.out.println(e);}
//          }

//          public static void writer(String filePath, int numberBinary)
//          {   try{ 
//              FileOutputStream fos = new FileOutputStream(filePath);
//              byte []c = new byte[10];
//              c[0]= 97;
//              c[1]= 98;
//              c[2]= 99;
//              fos.write(c);
//              
//              fos.write(numberBinary);
//              fos.flush();
//              
//                 }
//                 catch (FileNotFoundException e)
//                 {
//                     System.out.println(e);
//                 }
//                 catch (IOException e)
//                 {
//                     System.out.println(e);
//                 }
//          }
          
    
    
}
