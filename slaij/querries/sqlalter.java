package slaij.querries;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class sqlalter {
    public static void alter(String querry, String[][] db) {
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
        String[][] result = new String[db.length][db[0].length];
        switch (actype.toLowerCase()) {
            case "add":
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
                result = new String[db.length][db[0].length+1];
                for (int i = 0; i < db.length; i++) {
                    for(int j=0;j<db[0].length;j++){
                        result[i][j]=db[i][j];
                    }
                }
                result[0][db[0].length]=clmn;
                break;
            case "drop":
                for(int i=0;i<querry.length();i++){
                    if(querry.charAt(i) == ' '){
                        querry=querry.substring(i);
                        querry=querry.stripLeading();
                        break;
                    }
                }
                clmn ="";
                for(int i=0;i<querry.length();i++){
                    if(querry.charAt(i) == ' '){
                        querry=querry.substring(i);
                        querry=querry.stripLeading();
                        break;
                    }else{
                        clmn+=querry.charAt(i);
                    }
                }
                result = new String[db.length][db[0].length-1];
                int citer=0;
                for (int i = 0; i < db.length; i++){
                    for(int j=0;j<db[0].length;j++){
                        if(clmn.equals(db[0][j])){
                            continue;
                        }else{
                            result[i][citer]=db[i][j];
                            citer++;
                        }
                    }
                    citer=0;
                }
                break;
            default:
                System.out.println("Output:\nInvalid Statement! ");
                break;
        }
        try{
            Path workingDir = Path.of("").toAbsolutePath();
            Path filePath = workingDir.resolve("slaij/table.txt");
            Files.writeString(filePath, "");
            for(int i=0;i<result.length;i++){
                for(int j=0;j<result[0].length;j++){
                    Files.writeString(filePath,result[i][j]+" ",StandardOpenOption.APPEND);
                }
                Files.writeString(filePath,"\n",StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            System.out.println("Output: ");
            System.out.println(e);
        }
    }
}
