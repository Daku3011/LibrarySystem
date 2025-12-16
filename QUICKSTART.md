# 🚀 QUICK START GUIDE

## Installation & Running (2 Steps)

### Step 1: Build the Project
```bash
cd /home/dwarkeshramani/Downloads/LibrarySystem
./build.sh
```

This will:
- Download JavaFX 21.0.2 libraries (one time only)
- Compile all Java source files
- Create executable classes in `bin/` directory

### Step 2: Run the Application
```bash
./run.sh
```

The Library Management System GUI will open immediately!

---

## Login Credentials

Use these to test the application:

```
Email:       meet@gmail.com
Password:    meet123
```

---

## What You Can Do

After logging in, you have access to:

### 1. **Issue Book**
   - Enter Book ID (e.g., 101-110)
   - Enter Student Enrollment Number
   - Click "Issue" to lend the book

### 2. **Return Book**
   - Enter the Book ID of the book to return
   - Click "Return Book"

### 3. **Search Book**
   - Enter Book ID to search
   - See book details (Title, Author, Available Copies)

---

## Available Books

| ID  | Title | Author | Copies |
|-----|-------|--------|--------|
| 101 | Java Programming | James Gosling | 5 |
| 102 | Python Basics | Guido van Rossum | 4 |
| 103 | Data Structures and Algorithms | Narasimha Karumanchi | 3 |
| 104 | C Programming Language | Dennis Ritchie | 6 |
| 105 | Operating System Concepts | Abraham Silberschatz | 4 |
| 106 | Computer Networks | Andrew S. Tanenbaum | 5 |
| 107 | Database System Concepts | Henry F. Korth | 3 |
| 108 | Software Engineering | Ian Sommerville | 4 |
| 109 | Artificial Intelligence | Stuart Russell | 2 |
| 110 | Discrete Mathematics | Kenneth Rosen | 5 |

---

## Troubleshooting

**Problem**: Scripts won't run on Windows
- Use PowerShell or Git Bash
- Or run commands manually:
  ```
  javac -cp "lib/*" -d bin src/*.java
  java --enable-native-access=javafx.graphics --module-path lib --add-modules javafx.controls,javafx.fxml,javafx.graphics,javafx.base -cp bin Main
  ```

**Problem**: "Cannot find symbol" errors during build
- Delete the `bin/` folder and rebuild: `./build.sh`

**Problem**: JavaFX download fails
- Ensure you have internet connection
- Check if Maven Central is accessible
- Manually download JARs from: https://repo1.maven.org/maven2/org/openjfx/

---

## Documentation

- **README.md** - Complete user guide and feature list
- **FIXES.md** - Technical analysis of all issues found and fixed
- **CHANGES.md** - Detailed list of all code modifications

---

## Project Status

✅ **Fully Functional** - Ready for use
✅ **All Errors Fixed** - 0 compilation errors
✅ **Tested** - Application runs without issues
✅ **Documented** - Complete documentation provided

---

Enjoy using the Library Management System! 📚
