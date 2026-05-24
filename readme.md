<!-- latest java -->
sudo apt update
sudo apt install openjdk-17-jdk -y

<!-- Set Java 17 as Default -->
sudo update-alternatives --config java

java -version



Install spring
👉 Spring Initializr

Select:
Project: Maven
Language: Java
Spring Boot: 3.x
Group: com.example
Artifact: demo
Add Dependencies:
Spring Web
Spring Data JPA
H2 Database
Lombok (optional)

👉 Click Generate
Step 3: Extract Files Into Your Folder
Download ZIP
Extract it
Copy all files inside your spring-demo folder


: Install Maven (If Needed)
mvn -v
sudo apt install maven -y


run project
./mvnw spring-boot:run
  # make this command short
    nano ~/.bashrc
    Add:
    alias sboot='./mvnw spring-boot:run'
    Reload:
    source ~/.bashrc


    sboot
