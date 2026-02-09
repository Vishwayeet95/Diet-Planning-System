@echo off
echo Compiling Java files...
javac -d bin -cp "lib/mysql-connector-j-9.1.0.jar" src/Main.java src/db/*.java src/model/*.java src/ui/*.java

echo Running the application...
java -cp "bin;lib/mysql-connector-j-9.1.0.jar" Main

pause 