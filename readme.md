## CPSC 233 W24 A3
## Author and student Details

Author: Jonathan Hudson
Name: Hamza Ata
email: hamza.ata@ucalgary.ca
tutorial: t14
TA: Tejas Shrestha


## Robot Wars Map Editor

Describe the map editor

## How to run on computer 

It is sufficient to run your GUI through your IDE as a JavaFX program.
However, it is also possible to run it with something like the following if you only use the base JavaFX components.
java --module-path "C:\Program Files\Java\javafx-sdk-21.0.2\lib" --add-modules javafx.controls,javafx.fxml rw.app.Main
I executed this in myprojectname\target\classes folder after building my project.
Your --module-path will be different than mine. I downloaded the latest JavaFX sdk from https://gluonhq.com/products/javafx/ for Windows (my OS) and installed it.
Then I used the location of installation "C:\Program Files\Java\javafx-sdk-21.0.1\lib" to run my program.

## run using the CPSC233W24A3.jar file

open command prompt from the folder that contains the .jar file and use:
java --module-path "C:\Program Files\Java\javafx-sdk-21.0.1\lib" --add-modules javafx.controls,javafx.fxml -jar CPSC233W24A3.jar


## Running through IDE

You can also run the application using an IDE such as intelliJ 
The application consists of the following:
Title 
Menu Bar 
Menu Bar Load Operation 
Menu Bar Save Operation 
Menu Bar Quit Operation 
Menu Bar About Operation (all my details are in here)
Create World 
Add Maximal/PredaCon 
Add Maximal/PredaCon 
Delete Entity 
View World 
View details of Entity 
Status (bottom left and right)

## Running using main.java in SHELL

You can also run the game using the main.java in the shell package however you would
need to give it atleast three arguments. For testing purposes you can use 
battle.txt log.txt 12345
Alternatively you could also create a configuration in your IDE to run using the custom
configuration.