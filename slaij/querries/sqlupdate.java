package slaij.querries;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class sqlupdate {
    public static void update(String querry , String[][] db) {
        for(int c=0;c<2;c++){
            for(int i=0;i<querry.length();i++){
                if(querry.charAt(i) == ' '){
                    querry=querry.substring(i);
                    querry=querry.stripLeading();
                    break;
                }
            }
        }
        String clmn ="";
        for(int i=0;i<querry.length();i++){
            if(querry.charAt(i) == ' '){
                querry=querry.substring(i);
                querry=querry.stripLeading();
                break;
            }else{
                clmn+=querry.charAt(i);
            }
        }
        for(int i=0;i<querry.length();i++){
            if(querry.charAt(i) == ' '){
                querry=querry.substring(i);
                querry=querry.stripLeading();
                break;
            }
        }
        String val ="";
        for(int i=0;i<querry.length();i++){
            if(querry.charAt(i) == ' '){
                querry=querry.substring(i);
                querry=querry.stripLeading();
                break;
            }else{
                val+=querry.charAt(i);
            }
        }
        for(int i=0;i<querry.length();i++){
            if(querry.charAt(i) == ' '){
                querry=querry.substring(i);
                querry=querry.stripLeading();
                break;
            }
        }
        String cndclmn ="";
        for(int i=0;i<querry.length();i++){
            if(querry.charAt(i) == ' '){
                querry=querry.substring(i);
                querry=querry.stripLeading();
                break;
            }else{
                cndclmn+=querry.charAt(i);
            }
        }
        String op ="";
        for(int i=0;i<querry.length();i++){
            if(querry.charAt(i) == ' '){
                querry=querry.substring(i);
                querry=querry.stripLeading();
                break;
            }else{
                op+=querry.charAt(i);
            }
        }
        String cndval ="";
        for(int i=0;i<querry.length();i++){
            if(querry.charAt(i) == ' '){
                querry=querry.substring(i);
                querry=querry.stripLeading();
                break;
            }else{
                cndval+=querry.charAt(i);
            }
        }
        int nmtch=0;
        String rrow="";
        switch (op) {
            case "=":
                for(int i=0; i<db[0].length;i++){
                    if(cndclmn.equals(db[0][i])){
                        for(int j=0;j<db.length;j++){
                            if(cndval.equals(db[j][i])){
                                nmtch++;
                                rrow+=j+" ";
                            }
                        }
                    }
                }
                break;
            case "<":
                nmtch=0;
                rrow="";
                for(int i=0; i<db[0].length;i++){
                    if(cndclmn.equals(db[0][i])){
                        for(int j=1;j<db.length;j++){
                            try {
                                if(Double.parseDouble(cndval)>Double.parseDouble(db[j][i])){
                                    nmtch++;
                                    rrow+=j+" ";
                                }
                            } catch (Exception e) {
                                if(cndval.compareTo(db[j][i])>0){
                                    nmtch++;
                                    rrow+=j+" ";
                                }
                            }
                        }
                    }
                }
                break;
            case ">":
                nmtch=0;
                rrow="";
                for(int i=0; i<db[0].length;i++){
                    if(cndclmn.equals(db[0][i])){
                        for(int j=1;j<db.length;j++){
                            try {
                                if(Double.parseDouble(cndval)<Double.parseDouble(db[j][i])){
                                    nmtch++;
                                    rrow+=j+" ";
                                }
                            } catch (Exception e) {
                                if(cndval.compareTo(db[j][i])<0){
                                    nmtch++;
                                    rrow+=j+" ";
                                }
                            }
                        }
                    }
                }
                break;
            default:
                nmtch = db.length-1;
                for(int i=1;i<db.length;i++){
                    rrow+= i+" ";
                }
                break;
        }
        Character[] rrows =new Character[nmtch];
        int citer =0;
        for (int i=0;i<rrow.length();i++){
            if(rrow.charAt(i)!=' '){
                rrows[citer]=rrow.charAt(i);
                citer++;
            }
        }
        for(int i=0;i<db[0].length;i++){
            if(clmn.equals(db[0][i])){
                for(int j=0;j<rrows.length;j++){
                    db[Character.getNumericValue(rrows[j])][i] =val;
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
