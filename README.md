# LeetCode Solutions

A collection of LeetCode algorithm problem solutions implemented in Java. I'm a PHP backend developer learning Java, and this project is my journey to master Java fundamentals through problem-solving. Each solution includes clean, well-tested code and detailed explanations.

## Project Structure

```
leetcode-solutions/
├── easy/              # Easy difficulty problems
│   └── remove-element/
├── medium/            # Medium difficulty problems
└── hard/              # Hard difficulty problems
```

## Technologies

- **Language:** Java 24
- **Build Tool:** Maven
- **Testing Framework:** JUnit 5 (Jupiter)
- **Code Formatter:** Spotless with Google Java Format
- **IDE:** IntelliJ IDEA compatible

## Prerequisites

- Java 24 or higher
- Maven 3.6.0 or higher

## Getting Started

### Clone the Repository
```bash
git clone https://github.com/sukhoy94/leetcode-solutions.git
cd leetcode-solutions
```

### Build the Project
```bash
mvn clean install
```

### Run Tests
```bash
mvn test
```

### Run Tests for a Specific Problem
```bash
cd easy/remove-element
mvn test
```

### Code Formatting

This project uses [Spotless](https://github.com/diffplug/spotless) with [Google Java Format](https://github.com/google/google-java-format) to maintain consistent code style.

**Check code formatting:**
```bash
mvn spotless:check
```

**Apply formatting automatically:**
```bash
mvn spotless:apply
```

## Solutions

### Easy Difficulty

- **[Remove Element](./easy/remove-element/README.md)** (LeetCode #27)
  - Two-pointer technique for in-place array modification
  - Time Complexity: O(n)
  - Space Complexity: O(1)

### Medium Difficulty
*(Coming soon)*

### Hard Difficulty
*(Coming soon)*

## Project Setup

This is a multi-module Maven project where each LeetCode problem is organized as a separate module. Each module follows this structure:

```
problem-name/
├── pom.xml                          # Module configuration
├── README.md                        # Problem description and solution explanation
├── src/
│   ├── main/java/Solution.java     # Problem solution
│   └── test/java/SolutionTest.java # Unit tests
└── target/                          # Compiled files (ignored in git)
```

## About Me

I'm a PHP backend developer transitioning into Java. This repository represents my learning journey as I work through LeetCode problems to deepen my understanding of Java fundamentals, data structures, and algorithms.

Feel free to reach out if you have suggestions, feedback, or want to connect:
- **Email:** andrii.sukhoi@gmail.com
- **GitHub:** [@sukhoy94](https://github.com/sukhoy94)

## License

This project is licensed under the MIT License.

## Acknowledgments

- [LeetCode](https://leetcode.com/) - Algorithm problems
- [Maven](https://maven.apache.org/) - Build automation
- [JUnit 5](https://junit.org/junit5/) - Testing framework
- [Spotless](https://github.com/diffplug/spotless) - Code formatter
- [Google Java Format](https://github.com/google/google-java-format) - Java style guide
