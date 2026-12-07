# Monte Carlo Coin Toss Simulation 🪙🎲

A lightweight Java command-line application that demonstrates the **Monte Carlo method** and the **Law of Large Numbers** by simulating repeated coin tosses and calculating empirical probabilities for Heads and Tails.

---

## 📖 Overview

The **Monte Carlo method** relies on repeated random sampling to obtain numerical results. In this program, a fair coin toss is modeled using Java's pseudorandom number generator (`Math.random()`). As the number of simulated trials ($N$) increases, the calculated experimental probabilities of landing on **Heads** and **Tails** converge toward the theoretical probability of $0.5$ ($50\%$).

---

## ✨ Features

* **Interactive CLI Input:** Prompts the user to specify the exact number of simulation trials ($n$).
* **Input Validation:** Guards against invalid non-positive trial counts ($n < 1$) with clear error messaging.
* **Real-Time Trial Tracking:** Outputs the outcome of every individual coin flip along with running totals for Heads and Tails.
* **Empirical Probability Calculation:** Computes and displays the final experimental probabilities $\frac{\text{Heads}}{n}$ and $\frac{\text{Tails}}{n}$ upon completion.
* **Zero External Dependencies:** Built purely with standard Java SE libraries (`java.util`, `java.lang`, `java.io`).

---

## 🛠️ Prerequisites & Installation

### Requirements
* **Java Development Kit (JDK):** Java 8 or higher.

### Project Structure
```text
project-root/
├── MonteCarlo.java
└── README.md
```

### Compiling and Running

1. **Compile the Java source file:**
   ```bash
   javac MonteCarlo.java
   ```

2. **Run the simulation:**
   ```bash
   java MonteCarlo
   ```

---

## 💻 Example Usage

```text
Enter number of times simulation will run...
5
Heads  1 heads 0 tails
Tails  1 heads 1 tails
Tails  1 heads 2 tails
Heads  2 heads 2 tails
Heads  3 heads 2 tails
(Based on data)Probability of heads= 0.6
(Based on data)Probability of tails= 0.4
```

### Invalid Input Handling
```text
Enter number of times simulation will run...
0
Input Error!Retry
Program Terminated
```

---

## 🧩 How It Works

1. **`rand()`:** Calls `Math.random()` to generate a uniform pseudorandom `double` in the range $[0.0, 1.0)$.
2. **Outcome Evaluation:** Values $\le 0.5$ are recorded as **Heads**; values $> 0.5$ are recorded as **Tails**.
3. **Probability Estimation:** After $n$ iterations, the empirical probability is computed as:
   $$P(\text{Heads}) = \frac{\text{heads}}{n}, \quad P(\text{Tails}) = \frac{\text{tails}}{n}$$