 Reflection Questions

 1. What is the difference between checked and unchecked exceptions?
Checked exceptions are exceptions that should be handled in the method signature at compile time for example IOException. Unchecked exceptions happens at runtime and don't need to be handled for example NullPointerException.

 2. When should you create a custom exception?
We should create a custom exception when we want to represent a specific error condition in our application that is not covered by current exceptions. This will make our code more readable.

 3. Why is exception translation useful in layered systems?
Exception translation helps us decouple layers by converting low-level exceptions into higher-level ones that make sense in the current layer. This will helps us improve abstraction.

 4. How can the Observer pattern improve error reporting?
When an error happens, the Observer pattern notify multiple components enabling centralized error handling such as logging, alerts, or UI updates.
