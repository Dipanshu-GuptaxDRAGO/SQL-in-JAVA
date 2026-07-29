## Usage info:
Kindly see the respective action statement structure before using it..

I am like a begainner to Java, so the programs won't be upto professional level and may have some issues.
So, for i heartly welcome any modification/addition pull requests 
Important Notice:(It is under constant development, and any contribution is welcomed!)
    Now only select statement is available;
    Only a few conditions could be applied;
    You are advised to strictly go for given format to avoid any undesired result;
-------------------------------------------------------------------------------------------------------------------
Formats:# (You can use any name of the table, since there is only 1 table to workupon, and i havent deployed table_name verification!)
1) Select Statement:
    Format:(Select collumn_names[seperated by comma(,)]/*(for all) from table ;)#without any condition
    For with condition like OrderBy,Where:
        #Where(value could be something from the entries of the column_to_compare)
        Format:(Select collumn_names[seperated by comma(,)]/*(for all) from table where {column_to_compare} operator(=/</>) value ; )
        #OrderBy
        Format:(Select collumn_names[seperated by comma(,)]/*(for all) from table orderby coulumn desc/asc#asc by default)
2) Insert Statement:
    #For all columns
    Format:(Insert into table values (val1,val2....) (another_rows)..... ;)
    #For a specific coulumn
    Format:(Insert into table collumn_name values(val1,val2.....) ;)
3)Update Statement:
    #For making changes in all rows
    Format:(Update Table Set [Feild/Column to change] = Value ;)
    #For making changes at specific rows
    Format:(Update Table Set [Feild/Column to change] = Value Where [column_to_compare] operator(=/</>) value_to_compare ;)
4)Alter Statement:
    #Adding Column
    Format:(Alter table table_name add collumn_name datatype(optinal#since by default all enteries are Strings) ;)
    #Deleting Column
    Format:(Alter table table_name drop coulumn collumn_name ;)
5)Delete Statement:
    #For deleting all rows
    Format:(Delete from table ;)
    #For deleting a specific rows
    Format:(Delete from table where [column_to_compare] operator(=/</>) value ;)