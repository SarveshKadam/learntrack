
## 1. Why ArrayList over Array?
Regular Java arrays have a fixed size set when created. Since student, course, and enrollment numbers change constantly, `ArrayList` was chosen because it resizes automatically and gives us handy methods like `add()` and `remove()`.

## 2. Usage of Static Members
The `IdGenerator` class uses static fields like `studentIdCounter` to keep track of generated IDs. Making them static ensures ID counters persist across the entire app run so every new object gets a unique sequential ID.

## 3. Inheritance & OOP Benefits
The `Student` class inherits common fields (`id`, `firstName`, `lastName`, `email`) from `Person`. This avoids repeating common fields and makes it easy to add other roles like `Trainer` later without rewriting code.