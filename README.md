# Academic_Vocab_Organizer

## Project Goal
This program is a Java command-line tool that saves and organizes new vocabulary encountered from different courses, and users can search and review saved vocabulary.

## The Problem

The problem I'm trying to solve is that there isn't a simple way for me to remember and store new English vocabulary. I'm still developing my English skills, and there are many new terms that I have encountered across different courses during college, so I want to help solve the problem of keeping these new vocabulary organized and remember where I learned them.

## MVP Scope
- [x] Add vocab words (word, definition, and course name)
- [x] Save the vocabulary to a plain text file
- [x] View saved vocabulary
- [x] Search for a vocabulary word
- [x] Review the vocabulary by courses

## How It Works

The Academic Vocab Organizer is a Java command-line tool that allows users to add new vocabulary, save them, organize them by courses, search a word, review the vocabulary based on courses, and also delete words. Users can interact with this program by choosing different options from the menu. This program works with a plain text file. The vocabulary entries are stored in an ArrayList while the program is running and are saved in the vocab.txt file so that users can still access them even after restarting the program. When the user adds or deletes the vocabulary, the program updates the ArrayList and also updates the text file (vocab.txt) so the saved data stays up to date.
![System diagram](System%20Diagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** ArrayList and file I/O tools
- **Data Storage:** A plain text file
- **External tools:** None

## Setup

This program was primarily developed and tested on macOS. It is designed to be compatible with Java JDK 25 or later.

### 1. Install Java JDK 25 or later
1. Visit [Oracle Java Downloads](https://www.oracle.com/java/technologies/downloads/)
2. Select JDK 25 or a later version
3. Choose the installer that matches your operating system.
4. Download and install JDK by following the instruction.

### 2. Verify Java Installation
1. Open terminal and run the following commands:
  ```bash
  java -version
  javac -version
  ```
2. Both should return Java version 25 or later.

### 3. Install Git
1. Visit [Git Install](https://git-scm.com/install/)
2. Choose the installer that matches your operating system.

### 4. Verify Git Installation
1. Open the terminal and run the following command:
  ```bash
   git --version
  ```

### 5. Clone the Repository for This Project
1. Open the terminal and run the following commands:
   ```bash
   git clone https://github.com/YelenaZhou/Academic_Vocab_Organizer.git
   cd Academic_Vocab_Organizer
   ```

### 6. Compile the Program
1. Compile all Java source files by running the following command in the terminal:
   ```bash
   javac -d out src/*.java
   ```

### 7. Run the Program
1. Run the following command in the terminal:
   ```bash
   java -cp out Main
   ```
2. The program's main menu should appear in the terminal.

## Usage
When it is the first time running the program, after compile and run the program in the terminal, it will display "No such file found" because there is no vocab.txt created yet. And then it will display the menu.

```text
No such file found.

Academic Vocabulary Organizer
------------------------------
1) Add an new vocabulary
2) Search an existing vocabulary
3) View all vocabulary
4) Review vocabulary by course
5) Delete an existing vocabulary
6) Exit
------------------------------
Enter your choice:
```

### Example: Add a new vocabulary

**Input:**
```text
Enter your choice: 1
Enter a word: thread
Enter the definition: let one program do many tasks at once
Enter the course: CS 180
```

**Output:**
```text
Added the vocabulary.
(The program displays the main menu again.)
```

### Example: Review vocabulary by course

**Input:**
```text
Enter your choice: 4
Enter the course you want to review: CS 180
```

**Output:**
```text
Word: thread
Definition: let one program do many tasks at once
Course: CS 180
(The program displays the main menu again.)
```

## Roadmap

- [ ] Quiz Mode for the vocabulary
- [ ] Flashcard Mode for the vocabulary
- [ ] Difficulty level of each vocabulary
- [x] Delete an existing word
- [ ] See how many words are reviewed each day
- [ ] Add example sentences to the vocab

## Demo

[Video Walkthrough](https://youtu.be/_B1NdTlXzSQ)

## Author

Yelena Zhou, https://github.com/YelenaZhou
