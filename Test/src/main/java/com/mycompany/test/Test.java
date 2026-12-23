/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.test;

import  java.util.Scanner;
import  java.time.DayOfWeek;
import java.util.EnumMap;
import java.util.EnumSet;
/**
 *
 * @author omar
 */
public class Test
{
public static void main (String[]args)
{
         bew dg = new bew();
         var gf = new newClass("hello")
         {
             public void name(){System.out.println("name");}
         };
         
         gf.fdd();
         gf.name();
        bew.sd();
        bew.fd();
        dg.sd();
        dg.fd();
     enum WEEk 
     {
         SUNDAY{
             @Override
             public void status(String status) {
                 System.out.println("print");
             }
         },
         FRIDAY
                 {
             @Override
             public void status(String Status) {
                 System.out.println("prut"); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
             }
           
         } ;
         
         String status;
         private WEEk(String name){status= name;}
         private WEEk(){}
         public String toString(){return WEEk.this.name()+" "+status ;}
         public abstract void status(String Status);
     }
    WEEk day = WEEk.SUNDAY;
    System.out.println(WEEk.FRIDAY.name());
     System.out.println(WEEk.FRIDAY.ordinal());
     System.out.println(WEEk.SUNDAY);
     WEEk.SUNDAY.status("Working day");
    System.out.println(WEEk.FRIDAY.name());
    System.out.println(WEEk.FRIDAY.toString());
    System.out.println(WEEk.FRIDAY.compareTo(WEEk.SUNDAY));
    System.out.println(WEEk.valueOf("SUNDAY"));
    for(WEEk g: WEEk.values()){System.out.println(g);}
    
    EnumSet<DayOfWeek> allDays= EnumSet.range(DayOfWeek.FRIDAY,DayOfWeek.FRIDAY);
    System.out.println(allDays);
    EnumMap<DayOfWeek, String >allp = new  EnumMap<>(DayOfWeek.class);
    System.out.println(allp.hashCode());
    allp.put(DayOfWeek.MONDAY, "hello");
    System.out.println(allp.values());
 }}

