/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RetailProgramme;

import java.io.ByteArrayInputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Locale;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Scanner;

/**
 * This class is responsible for general settings  on RetailProgramme like Format and date and time and so on.
 * @author omar
 */
public class Settings implements  Serializable{
    private LocalDateTime localDateTime = LocalDateTime.now();
    DateTimeFormatter dtf =  DateTimeFormatter.ofPattern("EEEE, dd/MM(MMM)/yyyy | hh:mm:ss a");
    public static Currency s = Currency.getInstance(Locale.of("AR", "EG"));
//    enum currency

    public LocalDateTime getLocalDateTimeNow() {
        return localDateTime;
    }
    public String getLocalDateTimeNowFormatted() {
        return LocalDateTime.now().format(dtf);
    }
    
    public static void saveTXT(ArrayList r, String path) throws FileNotFoundException
    {  File path1 = new File(path);
        path1.mkdir(); 
        path1.renameTo(new File("Retail Files"));
        /// note to make it overwrite ;
//        File f = new File(path1+".txt");
        PrintWriter pw = new PrintWriter(path1.getAbsolutePath()+"text.txt");
        
        pw.println(r);
        
    }
    
//    public static ArrayList getArrayList(String path) throws FileNotFoundException, IOException, ClassNotFoundException
//    {
//        File path1 = new File(path);
////        Scanner n = new Scanner(path1);
////        FileInputStream fis = new FileInputStream(path1);
////        ObjectInputStream ois = new ObjectInputStream(fis);
////        ois.readObject();
//
//
//        byte [] buf= new bam bais = new ByteArrayInputStream(buf);
////        buf=yte [new FileInputStream(path1).available()];;
////        ByteArrayInputStre
////        buf[]=bais.readAllBytes();
//
//    }


}
