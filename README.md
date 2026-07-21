# LEVEL 1 ANNOTATIONS
This Java application introduces Java annotations together with inheritance and polymorphism. The objective is to understand 
how subclasses can override inherited methods and how Java built-in annotations such as `@Deprecated` and `@SuppressWarnings` are used.

## STRUCTURE

```text
level1/
├── Worker.java
├── OnlineWorker.java
├── OnSiteWorker.java
└── Main.java
└── level1Test/
    ├── WorkerTest.java
    ├── OnLineWorkerTest.java
    └── OnSiteWorkerTest.java
```

**Worker.java**
* `name`
* `surname`
* `priceHour`
* `calculateSalary()`
* `Getters for worker information.`

**OnlineWorker.java**
Extends Worker.
* `INTERNET_RATE`
* `calculateSalary()` Overrides
* `twoMonthsSalary()` (Annotated with @Deprecated.)

**OnSiteWorker.java**
Extends Worker.
* `GASOLINE`
* `calculateSalary()` Overrides
* `completeWorkerName()` (Uses @SuppressWarnings("deprecation").)

**Main.java**
Creates different worker objects and demonstrates inheritance, polymorphism and annotation usage.

## BEHAVIOUR
The application creates different worker types and calculates their monthly salary according to their work modality.

Worker calculates the base salary.
`OnlineWorker` adds a fixed Internet fee.
`OnSiteWorker` adds a fixed gasoline allowance.

The program also demonstrates two built-in Java annotations:
`@Deprecated` marks methods that should no longer be used.
`@SuppressWarnings` suppresses compiler warnings when calling deprecated methods.

Output:
```text
Ana salary: 887.5

Work modality: online.
Claudia month salary: 937.5

Work modality: onsite.
Estela month salary: 987.5

Deprecated method in Online Worker 1875.0
Deprecated method with @SuppressWarnings in OnSiteWorker Estela Dominguez
```

## CONCLUSION
This exercise helped reinforce inheritance and polymorphism while introducing Java annotations. It also demonstrated how 
compiler annotations such as @Deprecated and @SuppressWarnings improve code maintenance and communication between developers.

# LEVEL 2 – MY ANNOTATION
This Java application extends the previous exercise by creating a custom annotation. The objective is to understand how 
user-defined annotations can store metadata that can later be accessed during program execution.

## STRUCTURE
```text
level1/
└── Worker.java

level2/
├── MyAnnotation.java
├── Main.java
├── Serializer.java
└── level2Test/
    ├── MyAnnotationTest.java
    └── SerializerTest.java
```

**MyAnnotation.java**
Defines a custom annotation.
Configuration:
* `@Retention(RetentionPolicy.RUNTIME)`
* `@Target(ElementType.TYPE)`

Element:
* `directory()`

**Main.java**
Creates a Worker instance and delegates the export logic to Serializer.export(...), which reads the custom annotation and 
serializes the object to a JSON file.

**Serializer.java**
Uses Reflection to check whether the given object's class is annotated with @MyAnnotation. If present, it reads the directory 
value from the annotation, builds a JSON representation of the object's fields, and writes it to a file named <ClassName>.json 
inside that directory.
Implements the serialization process.
* `export()`
* `createJson()`
* `writeToFile()`
* `formatValue()`

## BEHAVIOUR
The Worker class is annotated with:
`@MyAnnotation(directory = "output")`

Using Reflection, Serializer.export(...) checks whether the object's class contains the annotation. If present, it retrieves 
the configured directory, converts the object's fields into JSON format, and writes the result to a file (e.g. output/Worker.json).

Example output file (output/Worker.json):
```text
{
"name": "Ana",
"surname": "Garcia",
"priceHour": 20.0
}
```

## **TESTS**

MyAnnotationTest: verifies that Worker is annotated with @MyAnnotation and that the configured directory matches the expected value.
SerializerTest: verifies that calling Serializer.export(...) creates the expected JSON file and that its content includes the correct field values.

## CONCLUSION
This exercise combines custom annotations with Java Reflection to create a reusable JSON serializer. The
`@MyAnnotation` annotation stores configuration metadata — the target directory — separately from the
application logic. Reflection then allows the application to inspect objects dynamically: it detects the
annotation, accesses private fields via `setAccessible(true)`, ignores static members, and generates JSON
without writing custom serialization code for each class. Together, this approach produces a flexible and
reusable mechanism — adding JSON export to a new class only requires annotating it, with no changes needed
in `Serializer` — and provides practical experience with one of Java's most powerful runtime features.
