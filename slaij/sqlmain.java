package slaij;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import slaij.querries.*;
public class sqlmain {
    public static String[][] load(){
        int  coll=0;
        int row=0;
        try {
            String content = Files.readString(Path.of("slaij\\table.txt"));
            for(int i =0;i<content.length();i++){
                if(content.charAt(i)!='\n'){
                    if(content.charAt(i)==' '){
                        coll+=1;
                    }
                }else{
                    row+=1;
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        coll=coll/row;
        String[][] db= new String[row][coll];
        try(Scanner reader = new Scanner(new File("slaij\\table.txt"))){
            int citer =0;
            int riter=0;
            while (reader.hasNext()) {
                String word = reader.next();
                if(citer%coll==0 && citer!=0){
                    riter+=1;
                    citer=0;
                }
                db[riter][citer]=word;
                    citer+=1;
            }
        }catch(FileNotFoundException e){
            System.out.println(e);
        }
        return db;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                HELLO THERE, THIS IS A SQL KINDA THING!

                JUST EXPLORE AND FIND IT CAN DO INSTEAD OF A BORING INTRODUCTION

                # WHAT YOU CAN DO:
                """);
        System.out.println("""
                    > EXTRACT TABLE
                    > ADD Rows,Columns
                    > CHANGE Data
                    > DELETE Rows,Columns
                # Note each of them can be used with standard sql querries(Advised to use them as suggested in readme.txt to avoid any error)!!
                """);
        boolean st = true;
        while(st == true){
            System.out.print("  : ");
            String querry = sc.nextLine();
            querry=querry.stripLeading();
            String actype="";
            for(int i=0;i<querry.length();i++){
                if(querry.charAt(i) == ' '){
                    querry=querry.substring(i);
                    querry=querry.stripLeading();
                    break;
                }else{
                    actype+=querry.charAt(i);
                }
            }
            if(querry.endsWith(";")==false){
                System.out.println("Missing ';' at the end.");
                continue;
            }
            switch (actype.toLowerCase()) {
                case "select":
                    sqlselect.select(querry,load());
                    break;
                case "insert":
                    sqlinsert.insert(querry,load());
                    break;
                case "update":
                    sqlupdate.update(querry,load());
                    break;
                case "delete":
                    sqldelete.delete(querry,load());
                    break;
                case "alter":
                    sqlalter.alter(querry,load());
                    break;
                default:
                    System.out.println("Can't perform the specified function(please review on readme.txt for accurate usage guide!)");
                    break;
           }
        }
        sc.close();
    }
}
