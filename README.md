# Online Grade Checker

This program gives the user the ability to calculate their class grades based on the weight percentages and the points from total/earned weight categories.

## The Problem

Purdue University doesn't offer an official gradebook for its students, making calculating grades through Brightspace a very tedious and time-consuming task. By creating this grade-checking program, it allows students the simplicity of calculating their grades using an online program that does the tedious work for them.

## How It Works

When the program initiates, it prompts the user to enter how many classes will be used. After the user provides input, the program asks how many weighted categories are used within each class. Depending on the answers to those two questions, the user will be asked to enter the weight percentage points (as a whole number), and the earned points and total points for each weighted category. Behind the scenes, the program is storing all these values in an ArrayList<> and using nested for-loops to compute the final grade. To get the final grade, the program first computes the earned points, divides it by the total points, and then multiplies it by the weight percentage point as a whole number, removing any answers less than 1. The program then takes these totals of each weighted category and adds them all up, revealing the final grade for that class. It does this process for each class, depending on how many classes were entered by the user.

![System diagram](GradeCheckerFlowChart.drawio.png)

## Tech Stack

- **Language:** Java
- **Libraries:** java.util.ArrayList, java.util.Scanner
- **External tools:** none (as of yet)

## Setup

1. Download VS Code and install the Java JDK from this website (https://www.oracle.com/java/technologies/downloads/#java27).
2. Need help with installing the Java JDK? Follow this link and find your device (https://docs.oracle.com/en/java/javase/27/install/overview-jdk-installation.html)
3. Open VS Code and click the four boxes on the left side of the screen.
4. Install the following extensions for Java to run in VS Code: "Java Extension Pack", "Maven for Java", "Spring Boot Extension Pack"
5. You may need to configure Java in VS Code, so press CTRL + SHIFT + P and type "Java: Configure Java Runtime". Then set the path to your JDK Installation.
6. After Java is fully installed, you can upload the GitHub repo by clicking "Clone git repository" on the homepage.
7. After opening the repo, in the upper left-hand corner, click on the three dots and navigate to the "Terminal" tab.
8. Once you're there, type "javac Main.java". This checks for errors in the code (there should be none).
9. If nothing pops up, type "java Main", which will allow you access to the grade checker!

## usage

Example images for following the setup:

1 & 2. Follow the links 
3. 

## Roadmap

- [X] Create GitHub Repo
- [X] Create Java code w/ comments
- [ ] Add a feature that allows the user to change the number of weight categories per class
- [ ] Implement a website that utilizes the Java code

## Virginia Walthers
