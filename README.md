Calculator App

A simple and modern Android Calculator application built using Java and Android Studio. The app provides a clean user interface and supports basic arithmetic operations with operator precedence, decimal numbers, and percentage calculations.

Features

- ➕ Addition
- ➖ Subtraction
- ✖️ Multiplication
- ➗ Division
- 📊 Percentage (%) calculations
- 🔢 Double zero (00) button
- 🔘 Decimal (.) support
- ⌫ Backspace/Delete functionality
- 🧹 All Clear (AC)
- 🧮 Correct operator precedence ("×" and "÷" before "+" and "−")
- 🎨 Clean Material-inspired UI

Screenshots
- home.png


  <img width="720" height="1600" alt="image" src="https://github.com/user-attachments/assets/257b07c8-0201-4a16-a11d-c55df138e13c" />


- calculation.png


<img width="720" height="1600" alt="image" src="https://github.com/user-attachments/assets/f749351b-2900-42b3-83b3-06342349ef08" />


<img width="720" height="1600" alt="image" src="https://github.com/user-attachments/assets/ad71061b-d962-43c5-af58-dee1b9e9dd4e" />



Technologies Used

- Java
- Android Studio
- Android SDK
- XML Layouts
- Stack-based expression evaluation

Project Structure

Calculator/
│── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/calculatorapp/
│   │   │   │   └── MainActivity.java
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── drawable/
│   │   │   │   ├── values/
│   │   │   │   └── mipmap/
│   │   │   └── AndroidManifest.xml
│── build.gradle.kts
│── settings.gradle.kts
└── README.md

How It Works

The calculator:

1. Accepts user input through on-screen buttons.
2. Builds the mathematical expression.
3. Evaluates expressions using two stacks:
   - Number Stack
   - Operator Stack
4. Applies operator precedence.
5. Supports percentage calculations similar to standard calculators.

Example Calculations

Expression| Result
10 + 5| 15
25 × 4| 100
50 ÷ 2| 25
100 + 10%| 110
100 − 10%| 90
100 × 10%| 10
100 ÷ 10%| 1000

Installation

1. Clone the repository:

git clone https://github.com/Ronakgadara/Calculator.git

2. Open the project in Android Studio.

3. Sync the Gradle files.

4. Run the application on an emulator or a physical Android device.

Future Improvements

- Scientific calculator functions
- Calculation history
- Dark mode
- Parentheses support
- Memory functions (M+, M-, MR, MC)
- Copy result feature
- Landscape mode optimization

Author

Ronak Gadara

GitHub: https://github.com/Ronakgadara
