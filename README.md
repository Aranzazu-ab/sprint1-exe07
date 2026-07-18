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
level2/
├── MyAnnotation.java
├── Main.java
└── level2Test/
    └── MyAnnotationTest.java
```

**MyAnnotation.java**
Defines a custom annotation.
Configuration:
* `@Retention(RetentionPolicy.RUNTIME)`
* `@Target(ElementType.TYPE)`

Element:
* `directory()`

**Main.java**
Checks whether the Worker class contains the custom annotation and reads its configured value.

## BEHAVIOUR
The Worker class is annotated with:
`@MyAnnotation(directory = "json")`

Using Reflection, the application checks whether the class contains the annotation.
If present, it retrieves the annotation instance and prints the configured directory.

```text
Name: Ana
Directory: json
```

## CONCLUSION
This exercise demonstrates how to create custom annotations and retrieve their values at runtime. The annotation stores 
configuration metadata independently from the application logic and prepares the project for runtime processing.

# LEVEL 3 – SERIALIZATION WITH REFLECTION
This level combines custom annotations with Java Reflection to create a simple JSON serializer. Any class annotated with 
`@MyAnnotation` can be exported automatically into a JSON file.

## STRUCTURE
```text
level3/
├── Serializer.java
├── Main.java
└── level3Test/
└── SerializerTest.java
```

**Serializer.java**
Implements the serialization process.
* `export()`
* `createJson()`
* `writeToFile()`
* `formatValue()`

**Main.java**
Creates a Worker object and exports it as a JSON file.

## BEHAVIOUR
The serializer receives any object through the `export()` method.

Using Reflection:
* obtains the object's class;
* verifies that it is annotated with @MyAnnotation;
* retrieves the output directory defined in the annotation;
* reads all declared fields;
* ignores static fields;
* accesses private fields using setAccessible(true);
* converts every field into JSON format;
* writes the generated JSON into a file.

Example:
Worker worker = new Worker("Anna", "Garcia", 20);
Serializer.export(worker);

Generated file:
```text
json/
└── Worker.json
```

Generated JSON:
```text
{
"name": "Anna",
"surname": "Garcia",
"priceHour": 20.0
}
```
Output:
`The JSON file was created in: json/Worker.json`

## CONCLUSION
This exercise combines custom annotations with Java Reflection to create a reusable JSON serializer. Reflection allows 
the application to inspect objects dynamically, access private fields, ignore static members and generate JSON without 
writing serialization code for each class. Together with the custom annotation, this approach produces a flexible and 
reusable serialization mechanism while providing practical experience with one of Java's most powerful runtime features.