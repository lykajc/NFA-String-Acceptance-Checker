## 💡 NFA-String-Acceptance-Checker
This program simulates a Non-Deterministic Finite Automaton (NFA) that accepts or rejects binary strings composed of the symbols 'a' and 'b'. It allows the user to enter any input string and checks if it is accepted by the NFA based on predefined transition rules.
---

## 🧠 Description

The NFA has three states:
- **q0** → starting state
- **q1** → intermediate state    
- **q2** → accepting (final) state

---

## 🔁 Transition Table

| Current State | Input 'a'       | Input 'b'       |
|----------------|-----------------|-----------------|
| **q0**         | q0, q1          | q0              |
| **q1**         | q0, q1          | q0, q2          |
| **q2**         | q2              | q2              |

- Start state: **q0**  
- Accepting state: **q2**

---
## 🎨NFA Diagram
<img width="815" height="299" alt="4" src="https://github.com/user-attachments/assets/ea2e3695-0f1b-4a2e-9ada-d42d82501412" />

---

## Sample Runs
<img width="848" height="648" alt="5" src="https://github.com/user-attachments/assets/9ad8408e-8d4d-4c18-af89-ac8f3469fc4f" />
<img width="499" height="360" alt="6" src="https://github.com/user-attachments/assets/2fdf2a09-39d4-494a-b186-842e33781b1d" />
<img width="498" height="366" alt="7" src="https://github.com/user-attachments/assets/02f59713-1f5b-4f5b-8572-bcd0b13662e4" />





