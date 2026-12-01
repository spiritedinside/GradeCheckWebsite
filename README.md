# Online Grade Checker

This program gives the user the ability to calculate their class grades based on the weight percentages and the points from total/earned weight categories.

## The Problem

Purdue University doesn't offer an official gradebook for its students, making calculating grades through Brightspace a very tedious and time-consuming task. By creating this grade-checking program, it allows students the simplicity of calculating their grades using an online program that does the tedious work for them.

## How It Works

When the program initiates, it prompts the user to enter how many classes will be used to calculate final grades. After the user provides input, the program asks how many weighted categories are used within each class. Depending on the answers to those two questions, the user will be asked to enter the weight percent of each category (as a whole number) and the earned points & total points for each weighted category. Behind the scenes, the program is storing all these values in an ArrayList<> and using nested for-loops to compute the final grade. To get the final grade, the program first computes the earned points, divides them by the total points, and then multiplies the result by the weight as a whole number. The program then takes these totals of each weighted category and adds them all up, revealing the final grade for that class. It does this process for each class, depending on how many classes were entered by the user.

![System diagram](GradeCheckerFlowChart.drawio.png)

## Tech Stack

- **Language:** Java
- **Libraries:** java.util.ArrayList, java.util.Scanner
- **External tools:** none (as of yet)

## Setup

1. Navigate to this link (https://github.com/spiritedinside/GradeCheckWebsite) and click "Fork"
2. After clicking the Fork button, click "Create Fork". This will give you a direct copy of the code.
3. Open VS Code and click the four-box icon on the left side of the screen.
4. Install the following extension for Java to run in VS Code: "Extension Pack for Java" by Microsoft.
5. VS Code will prompt you to install a Java JDK. Go ahead and install it if it's not installed already.
6. After Java is fully installed, you can upload the GitHub repo by clicking "Clone git repository" on the homepage OR you can go over to the Source Control icon (three dots with branches) and click "Clone repository".
7. If step 6 prompts you to download Git for your device, go ahead and download it.
8. In the search bar, click "Choose from GitHub". Select a location for the file and open the repository. You have officially entered the repository!
9. After opening the repo, in the upper left-hand corner, navigate to the "Terminal" tab or click on the three dots to find the "Terminal" tab. Click "New terminal".
10. Type "java Main" (make sure the M in Main is capitalized), which will allow you to access the grade checker!

**IF YOU DO NOT HAVE VS CODE OR GITHUB INSTALLED**

1. Go to (github.com/signup) and make a GitHub account if you haven't already.
2. After creating an account, go to (https://github.com/spiritedinside/GradeCheckWebsite) and click "Fork"
3. After clicking the Fork button, click "Create Fork". This will give you a direct copy of the code.
4. Download VS Code at this link (https://code.visualstudio.com/download).
5. Open VS Code and click the four-box icon on the left side of the screen.
6. Install the following extension for Java to run in VS Code: "Extension Pack for Java"
7. VS Code will prompt you to install a Java JDK. Go ahead and install it.
8. Now that Java is installed, click the profile icon in the bottom-left corner and click "Sign in to use GitHub Copilot"
9. VS Code will ask you to link your GitHub account. Go ahead and link it.
10. Go over to the "Source control" icon (three dots with branches) and click "Download Git for ---"
11. Follow that website and download Git for your device.
12. After Git is installed on your device, go to the same icon and click "Clone repository"
13. In the search bar, click "Choose from GitHub" and connect your GitHub account.
14. After connecting, select a location for the file and open the repository. You have officially entered the repository!
15. In the upper left-hand corner, navigate to the "Terminal" tab or click on the three dots. Click "New terminal".
16. Type "java Main" (make sure the M in Main is capitalized), which will allow you to access the grade checker!

## usage

Sample code of how the grade checker works (user input is bolded):

Enter the number of classes: **2**

Class 1

Enter the number of weighted categories for this class: **3**

Enter the whole-number weight for category 1: **25**

Enter the whole-number weight for category 2: **25**

Enter the whole-number weight for category 3: **50**

Class 1

Category 1 ~ earned points: **25**

Category 1 ~ total possible points: **50**

Category 1 contributes: 12.50%

Category 2 ~ earned points: **45**

Category 2 ~ total possible points: **50**

Category 2 contributes: 22.50%

Category 3 ~ earned points: **75**

Category 3 ~ total possible points: **100**

Category 3 contributes: 37.50%

Final grade for Class 1: 72.50%


Class 2

Enter the number of weighted categories for this class: **2**

Enter the whole-number weight for category 1: **50**

Enter the whole-number weight for category 2: **50**


Class 2

Category 1 ~ earned points: **70**

Category 1 ~ total possible points: **90**

Category 1 contributes: 38.89%

Category 2 ~ earned points: **95**

Category 2 ~ total possible points: **100**

Category 2 contributes: 47.50%

Final grade for Class 2: 86.39%

## Roadmap

- [X] Create GitHub Repo
- [X] Create Java code w/ comments (MVP)
- [X] Add a feature that allows the user to change the number of weight categories per class
- [ ] Add a feature that allows the student to enter grades for all individual coursework (assignments, projects, exams, etc.).
- [ ] Implement a website that utilizes the Java code

## Virginia Walthers
