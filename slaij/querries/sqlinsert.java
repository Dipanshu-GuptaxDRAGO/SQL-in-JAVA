package slaij.querries;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class sqlinsert {
    public static void insert(String querry,String[][] db){
        for(int c=0;c<2;c++){
            for(int i=0;i<querry.length();i++){
                if(querry.charAt(i) == ' '){
                    querry=querry.substring(i);
                    querry=querry.stripLeading();
                    break;
                }
            }
        }
        String actype ="";
        for(int i=0;i<querry.length();i++){
            if(querry.charAt(i) == ' '){
                querry=querry.substring(i);
                querry=querry.stripLeading();
                break;
            }else{
                actype+=querry.charAt(i);
            }
        }
        if(actype.toLowerCase()=="values"){
            while(querry.startsWith(";")==false){
                String val ="";
                if(querry.startsWith("(")){
                    for(int i=1;i<querry.length();i++){
                        if(querry.charAt(i) == ',' || querry.charAt(i)==')'){
                            val+=" ";
                            if(querry.charAt(i)==')'){
                                val+='\n';
                                break;
                            }
                        }else{
                            val+=querry.charAt(i);
                        }
                    }   
                }
                try {
                    Path workingDir = Path.of("").toAbsolutePath();
                    Path filePath = workingDir.resolve("slaij/table.txt");
                    Files.writeString(filePath, val, StandardOpenOption.APPEND);
                } catch (IOException e){
                    System.out.println("Output: ");
                    System.out.println(e);
                    System.out.println("Table_Not_Found");
                }
                for(int i=0;i<querry.length();i++){
                    if(querry.charAt(i) == ' '){
                        querry=querry.substring(i);
                        querry=querry.stripLeading();
                        break;
                    }
                }
            }
        }else{
            String clmn = actype;
            for(int i=0;i<querry.length();i++){
                if(querry.charAt(i) == ' '){
                    querry=querry.substring(i);
                    querry=querry.stripLeading();
                    break;
                }
            }
            String[] result =new String[db.length-1];
            String val ="";
            int citer =0;
            if(querry.startsWith("(")){
                for(int i=1;i<querry.length();i++){
                    if(querry.charAt(i) == ',' || querry.charAt(i)==')'){
                        result[citer]=val;
                        val="";
                        citer++;
                    }else{
                        val+=querry.charAt(i);
                    }
                }   
            }
            for(int i=0;i<db[0].length;i++){
                if(clmn.equals(db[0][i])){
                    for(int j=1;j<db.length;j++){
                        db[j][i]=result[j-1];
                    }
                }
            }
            try{
                Path workingDir = Path.of("").toAbsolutePath();
                Path filePath = workingDir.resolve("slaij/table.txt");
                Files.writeString(filePath, "");
                for(int i=0;i<db.length;i++){
                    for(int j=0;j<db[0].length;j++){
                        Files.writeString(filePath,db[i][j]+" ",StandardOpenOption.APPEND);
                    }
                    Files.writeString(filePath,"\n",StandardOpenOption.APPEND);
                }
            } catch (IOException e) {
                System.out.println("Output: ");
                System.out.println(e);
            }
        }
    }
}
