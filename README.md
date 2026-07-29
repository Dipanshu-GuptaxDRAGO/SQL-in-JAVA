## Usage info:
<hr>
Kindly see the respective action statement structure before using it..
<br>
I am like a begainner to Java, so the programs won't be upto professional level and may have some issues.
<br>
So, for i heartly welcome any modification/addition pull requests 
<br>
Important Notice:(It is under constant development, and any contribution is welcomed!)
<br>
    Now only select statement is available;
<br>
    Only a few conditions could be applied;
  <br>  
    You are advised to strictly go for given format to avoid any undesired result;
<br>
-------------------------------------------------------------------------------------------------------------------
<br>
Formats:# (You can use any name of the table, since there is only 1 table to workupon, and i havent deployed table_name verification!)
<br>
1) Select Statement:
<br>
    Format:(Select collumn_names[seperated by comma(,)]/*(for all) from table ;)#without any condition
<br>
    For with condition like OrderBy,Where:
<br>
        #Where(value could be something from the entries of the column_to_compare)
<br>
        Format:(Select collumn_names[seperated by comma(,)]/*(for all) from table where {column_to_compare} operator(=/</>) value ; )
<br>
        #OrderBy
<br>
        Format:(Select collumn_names[seperated by comma(,)]/*(for all) from table orderby coulumn desc/asc#asc by default)
<hr>
2) Insert Statement:
<br>
    #For all columns
<br>
    Format:(Insert into table values (val1,val2....) (another_rows)..... ;)
<br>
    #For a specific coulumn
<br>
    Format:(Insert into table collumn_name values(val1,val2.....) ;)
<hr>
3)Update Statement:
<br>
    #For making changes in all rows
<br>
    Format:(Update Table Set [Feild/Column to change] = Value ;)
<br>
    #For making changes at specific rows
<br>
    Format:(Update Table Set [Feild/Column to change] = Value Where [column_to_compare] operator(=/</>) value_to_compare ;)
<hr>
4)Alter Statement:
<br>
    #Adding Column
<br>
    Format:(Alter table table_name add collumn_name datatype(optinal#since by default all enteries are Strings) ;)
<br>
    #Deleting Column
<br>
    Format:(Alter table table_name drop coulumn collumn_name ;)
<hr>
5)Delete Statement:
<br>
    #For deleting all rows
<br>
    Format:(Delete from table ;)
<br>
    #For deleting a specific rows
<br>
    Format:(Delete from table where [column_to_compare] operator(=/</>) value ;)
