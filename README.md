# DCIT201-Assignment1-java-22480234
# DCIT 201 – Assignment 1 (Java)

- **Student Name: Samuel Nana Kweku Simpson Jr.
- **Student ID:** 22480234
- **Repository:** https://github.com/simpson-cmd/dcit201-assignment1-java-22480234

## How to Run Each Question
Compile from the repository root

- **Question 1:**
  ```bash
  javac -d out src/q1/*.java
  java -cp out q1.Main

  ## Encapsulation Design Notes

- **Why there is no `setBalance()`:** Allowing an arbitrary setter would let callers bypass deposit/withdrawal rules, skip PIN checks, ignore `DAILY_LIMIT`, corrupt `withdrawnToday`, and avoid incrementing `transactionCount`. Balance mutations must only happen through validated operations (`deposit`, `withdraw`, `transfer`).
- **Why there is no `getPin()`:** Exposing the PIN leaks credentials to any caller in the same process, defeating authentication and making replay/unauthorized withdrawals trivial. Verification belongs inside the class (`withdraw`, `transfer`, `changePin`).
- **What could go wrong if `balance` were `public`:**
  - External code could set `balance` to a negative number or `NaN`/`Infinity`.
  - Attackers or buggy modules could drain funds without a PIN or receipt.
  - Daily limits and audit/transaction counts would fall out of sync with actual balance changes, breaking reconciliation and trust.
  ## Inheritance Hierarchy

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

## Overriding `getRegistrationNumber()` in `Taxi`

Compiler error (when adding `@Override public String getRegistrationNumber() { return "override"; }` in `Taxi`):

error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final

Why it happens: `getRegistrationNumber()` is declared `final` in `Vehicle` to lock down the vehicle's identity so subclasses cannot alter or spoof its registration number.
## Polymorphism in Staff Payroll

- **Compile-time polymorphism (method overloading):** `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)` share the same name with different parameter lists; the compiler picks which overload to call based on the arguments at compile time.
- **Run-time polymorphism (method overriding & dynamic dispatch):** `calculatePay()`, `getRole()`, and `toString()` are overridden in subclasses. In `Employee.toString()`, calling `getRole()` and `calculatePay()` uses dynamic dispatch so each object runs its own runtime implementation.
- **Why `Employee[]` prints the correct role:** The array's compile-time type is `Employee[]`, but each element holds a runtime instance (`Employee`, `HourlyEmployee`, `CommissionEmployee`, or `Intern`). Java resolves overridden instance methods using the actual object type at runtime, not the array/reference type.

## Abstraction & Interfaces in Notification Service

Compiler error when attempting `new Notification("0244123456", "Test")` in `main`:

error: Notification is abstract; cannot be instantiated

Why it happens: `Notification` is declared `abstract` because it contains incomplete (`abstract`) methods (`getChannel()`, `isValidRecipient()`, `getCost()`) and represents a general concept rather than a concrete message you can send directly.

### Abstract Class vs. Interface
- **`Notification` is an abstract class** because all channels share state (`recipient`, `message`), common validation/getters, and a template method (`send()`) that uses `final` to lock down the sending workflow.
- **`Schedulable` is an interface** because scheduling is an optional capability across unrelated/specific channels (`SmsNotification` and `EmailNotification` can be scheduled, while `PushNotification` cannot), and Java allows classes to implement multiple interfaces.