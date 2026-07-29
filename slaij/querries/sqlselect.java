package slaij.querries;

import java.util.Arrays;
public class sqlselect {
    public static boolean contains(int[] array, int target) {
        for (int num : array) {
            if (num == target) {
                return true; // Found the element
            }
        }
        return false; // Element not found
    }
    public static String[][] extract(String[][] db,String[] clmn){
        String[][] etb =new String[db.length][clmn.length];
        for(int i=0;i<clmn.length;i++){
            etb[0][i]=clmn[i];
        }
        if(clmn[0]!="all"){
            int citer =0;
            for(int c=0; c<clmn.length;c++){
                for (int i =0;i<db[0].length;i++){
                    if(db[0][i].equals(clmn[c])){
                        for (int j=0;j<db.length;j++){
                            etb[j][citer]=db[j][i];
                        }
                        citer++;
                    }
                }
            }
        }else{
            etb=db;
        }
        return etb;
    }
    public static String[][] wextract(String[][] db, String[] clmn,String cndclmn,String op, String val){
        String[][] etb =new String[db.length][clmn.length];
        if(clmn[0]!="all"){
            for(int i=0;i<clmn.length;i++){
                etb[0][i]=clmn[i];
            }
        }else{
            etb=db;
        }
        int citer =0;
        for(int c=0; c<clmn.length;c++){
            for (int i =0;i<db[0].length;i++){
                if(db[0][i].equals(etb[0][c])){
                    for (int j=0;j<db.length;j++){
                        etb[j][citer]=db[j][i];
                    }
                    citer++;
                }
            }
        }
        String[][] edb =new String[1][1];
        switch (op) {
            case "=":
                int nmtch=0;
                String rrow="";
                for(int i=0; i<db[0].length;i++){
                    if(cndclmn.equals(db[0][i])){
                        for(int j=0;j<db.length;j++){
                            if(val.equals(db[j][i])){
                                nmtch++;
                                rrow+=j+" ";
                            }
                        }
                    }
                }
                Character[] rrows =new Character[nmtch+1];
                rrows[0]='0';
                citer=1;
                for (int i=0;i<rrow.length();i++){
                    if(rrow.charAt(i)!=' '){
                        rrows[citer]=rrow.charAt(i);
                        citer++;
                    }
                }
                edb =new String[nmtch+1][clmn.length];
                for(int i=0;i<clmn.length;i++){
                    edb[0][i]=etb[0][i];
                }
                for(int i=1;i<nmtch+1;i++){
                    for(int j=0;j<clmn.length;j++){
                        edb[i][j]=etb[Character.getNumericValue(rrows[i])][j];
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
                                if(Double.parseDouble(val)>Double.parseDouble(db[j][i])){
                                    nmtch++;
                                    rrow+=j+" ";
                                }
                            } catch (Exception e) {
                                if(val.compareTo(db[j][i])>0){
                                    nmtch++;
                                    rrow+=j+" ";
                                }
                            }
                        }
                    }
                }
                rrows =new Character[nmtch+1];
                rrows[0]='0';
                citer=1;
                for (int i=0;i<rrow.length();i++){
                    if(rrow.charAt(i)!=' '){
                        rrows[citer]=rrow.charAt(i);
                        citer++;
                    }
                }
                edb =new String[nmtch+1][clmn.length];
                for(int i=0;i<clmn.length;i++){
                    edb[0][i]=etb[0][i];
                }
                for(int i=1;i<nmtch+1;i++){
                    for(int j=0;j<clmn.length;j++){
                        edb[i][j]=etb[Character.getNumericValue(rrows[i])][j];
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
                                if(Double.parseDouble(val)<Double.parseDouble(db[j][i])){
                                    nmtch++;
                                    rrow+=j+" ";
                                }
                            } catch (Exception e) {
                                if(val.compareTo(db[j][i])<0){
                                    nmtch++;
                                    rrow+=j+" ";
                                }
                            }
                        }
                    }
                }
                rrows =new Character[nmtch+1];
                rrows[0]='0';
                citer=1;
                for (int i=0;i<rrow.length();i++){
                    if(rrow.charAt(i)!=' '){
                        rrows[citer]=rrow.charAt(i);
                        citer++;
                    }
                }
                edb =new String[nmtch+1][clmn.length];
                for(int i=0;i<clmn.length;i++){
                    edb[0][i]=etb[0][i];
                }
                for(int i=1;i<nmtch+1;i++){
                    for(int j=0;j<clmn.length;j++){
                        edb[i][j]=etb[Character.getNumericValue(rrows[i])][j];
                    }
                }
                break;
            default:
                break;
        }
        return edb;
    }
    public static String[][] oextract(String[][] db, String[] clmn, String cndclmn,String order){
        String[][] etb =new String[db.length][clmn.length];
        if(clmn[0]!="all"){
            for(int i=0;i<clmn.length;i++){
                etb[0][i]=clmn[i];
            }
        }else{
            etb=db;
        }
        int citer =0;
        for(int c=0; c<clmn.length;c++){
            for (int i =0;i<db[0].length;i++){
                if(db[0][i].equals(etb[0][c])){
                    for (int j=0;j<db.length;j++){
                        etb[j][citer]=db[j][i];
                    }
                    citer++;
                }
            }
        }
        String[][] edb = new String[db.length][clmn.length];
        for(int i=0;i<clmn.length;i++){
            edb[0][i]=etb[0][i];
        }
        switch (order.toLowerCase()) {
            case "desc":
                int[] aiter=new int[db.length-1];
                String[] arr= new String[db.length-1];
                citer=0;
                for(int i=0;i<db[0].length;i++){
                    if(db[0][i].equals(cndclmn)){
                        for(int j=1;j<db.length;j++){
                            arr[citer]=db[j][i];
                            citer++;
                        }
                    }
                }
                double[] ari =new double[db.length];
                try{
                    for(int i=0;i<db.length;i++){
                        ari[i]=Double.parseDouble(arr[i]);
                    }
                    arr=new String[db.length];
                } catch (Exception e) {
                    ari=null;
                }
                if(ari==null){
                    Arrays.sort(arr);
                }else{
                    Arrays.sort(ari);
                    for(int i=0;i<db.length;i++){
                        arr[i]=Double.toString(ari[i]);
                    }
                    ari=null;
                }
                citer=0;
                for(int i=0;i<db[0].length;i++){
                    if(db[0][i].equals(cndclmn)){
                        for(int j=0;j<arr.length;j++){
                            for(int c=1;c<db.length;c++){
                                if(arr[j].equals(db[c][i]) && contains(aiter,c)==false){
                                    aiter[citer]=c;
                                    citer++;
                                }
                            }
                        }
                    }
                }
                citer=1;
                for(int i=0;i<db.length-1;i++){
                    for(int j=0;j<clmn.length;j++){
                        edb[citer][j]=etb[aiter[aiter.length-i-1]][j];
                    }
                    citer++;
                }
                break;
            default:
                aiter=new int[db.length-1];
                arr= new String[db.length-1];
                citer=0;
                for(int i=0;i<db[0].length;i++){
                    if(db[0][i].equals(cndclmn)){
                        for(int j=1;j<db.length;j++){
                            arr[citer]=db[j][i];
                            citer++;
                        }
                    }
                }
                ari =new double[db.length];
                try{
                    for(int i=0;i<db.length;i++){
                        ari[i]=Double.parseDouble(arr[i]);
                    }
                    arr=new String[db.length];
                } catch (Exception e) {
                    ari=null;
                }
                if(ari==null){
                    Arrays.sort(arr);
                }else{
                    Arrays.sort(ari);
                    for(int i=0;i<db.length;i++){
                        arr[i]=Double.toString(ari[i]);
                    }
                    ari=null;
                }
                citer=0;
                for(int i=0;i<db[0].length;i++){
                    if(db[0][i].equals(cndclmn)){
                        for(int j=0;j<arr.length;j++){
                            for(int c=1;c<db.length;c++){
                                if(arr[j].equals(db[c][i]) && contains(aiter,c)==false){
                                    aiter[citer]=c;
                                    citer++;
                                }
                            }
                        }
                    }
                }
                citer=1;
                for(int i=0;i<db.length-1;i++){
                    for(int j=0;j<clmn.length;j++){
                        edb[citer][j]=etb[aiter[i]][j];
                    }
                    citer++;
                }
                break;
        }
        return edb;
    }
    public static void select(String querry, String[][] db){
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
        String[] clmn = new String[1];
        switch (actype) {
            case "*":
                clmn=new String[db[0].length];
                for(int i=0;i<db[0].length;i++){
                    clmn[i]="all";
                }
                break;
            default:
                if (actype.contains(",")){
                    int clno =1;
                    for(int i=0;i<actype.length();i++){
                        if(actype.charAt(i)==','){
                            clno+=1;
                        }
                    }
                    clmn = new String[clno];
                    String clnm = "";
                    clno=0;
                    for(int i =0;i<actype.length();i++){
                        clnm+=actype.charAt(i);
                        if(actype.charAt(i)==','|| i==actype.length()-1){
                            if(clnm.charAt(clnm.length()-1)==','){
                                clnm=clnm.substring(0, clnm.length() - 1);
                            }
                            clmn[clno]=clnm;
                            clnm="";
                            clno++;
                        }
                    }
                }else{
                    clmn[0] =actype;
                }
                break;
        }
        for(int j=0;j<2;j++){
            for(int i=0;i<querry.length();i++){
                if(querry.charAt(i) == ' '){
                    querry=querry.substring(i);
                    querry=querry.stripLeading();
                    break;
                }
            }
        }
        if(querry.startsWith(";")==false){
            String cndtype="";
            for(int i=0;i<querry.length();i++){
                if(querry.charAt(i) == ' '){
                    querry=querry.substring(i);
                    querry=querry.stripLeading();
                    break;
                }else{
                    cndtype+=querry.charAt(i);
                }
            }
            switch (cndtype.toLowerCase()) {
                case "where":
                    String cndclmn="";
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
                    System.out.println("Output: ");
                    String[][] edb = wextract(db,clmn,cndclmn,op,val);
                    for(int i=0; i<edb.length;i++){
                        for(int j=0;j<edb[0].length;j++){
                            System.out.print(edb[i][j]+" ");
                        }
                        System.out.println();
                    }
                    break;
                case "orderby":
                    cndclmn ="";
                    for(int i=0;i<querry.length();i++){
                        if(querry.charAt(i) == ' '){
                            querry=querry.substring(i);
                            querry=querry.stripLeading();
                            break;
                        }else{
                            cndclmn+=querry.charAt(i);
                        }
                    }
                    String order ="";
                    for(int i=0;i<querry.length();i++){
                        if(querry.charAt(i) == ' '){
                            querry=querry.substring(i);
                            querry=querry.stripLeading();
                            break;
                        }else{
                            order+=querry.charAt(i);
                        }
                    }
                    System.out.println("Output: ");
                    edb = oextract(db,clmn,cndclmn,order);
                    for(int i=0; i<edb.length;i++){
                        for(int j=0;j<edb[0].length;j++){
                            System.out.print(edb[i][j]+" ");
                        }
                        System.out.println();
                    }
                    break;
                default:
                    break;
            }
        }else{
        //extraction
            System.out.println("Output: ");
            String[][] edb = extract(db, clmn);
            for(int i=0; i<edb.length;i++){
                for(int j=0;j<edb[0].length;j++){
                    System.out.print(edb[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
}
