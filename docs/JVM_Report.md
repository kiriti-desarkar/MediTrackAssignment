Java Virtual Machine (JVM)
===========================
A Java Virtual Machine (JVM) is a virtual machine that enables a computer to run compiled Java bytecode on any platform(Windows/Linux/Mac).

**Bytecode:** 

Bytecode is an intermediate representation of a Java program that is platform-independent.
When a Java program is compiled, it is transformed into bytecode, which can be executed by the JVM on any platform that has a compatible JVM implementation.

**Where JVM fits in flow:**

Java is a high-level language which means it is human-readable and easy to understand.
High level languages need to be translated into machine code that the computer's processor can understand and execute.
When a Java program is compiled using java compiler(javac), it is transformed into bytecode(.class file).
To compile .java file into .class file, the command used is:
```
javac Main.java
```
Here Main.java is the name of the Java source file.
You will see a new file with the name Main.class created in the same directory.
The JVM then executes this Main.class file on the host system.



<img src="./JVM_ReportScreenshots/HowJVMWorks.PNG" width="600"/>

JDK,JRE and JVM
--------------------
The Java Development Kit (JDK) is a software development kit used to develop Java applications.
It includes the Java Runtime Environment (JRE), and developments tools like compiler (javac).
The Java Runtime Environment (JRE) is a software package that provides the libraries, Java Virtual Machine (JVM), and other components to run applications written in Java.

<img src="./JVM_ReportScreenshots/JDKComponents.png" width="600"/>
<hr/>
<br/>

**The architecture of the JVM is divided into three primary components:** 
* <b>the Class Loader Subsystem
* the Runtime Data Areas (memory) 
* and the Execution Engine.</b>

<img src="./JVM_ReportScreenshots/JVMComponents.PNG" width="600"/>

# Class Loader Subsystem
The Class Loader Subsystem loads .class files into memory.
Performs loading, linking, and initialization of classes and interfaces.
Ensures bytecode verification before execution.

Class Loaders: There are three types of class loaders that operate hierarchically:
* Bootstrap Class Loader: This is the highest level loader and loads core Java classes (bootstrap classes) that are essential for Java code to function, such as string and util classes. It is primarily written in C++ and has no parent.
* Platform Class Loader (or Extension Class Loader): This loader handles external or platform-specific files, such as SQL drivers or other library files. It is the parent of the Application Class Loader.
* Application Class Loader: This loads the specific application files written by the developer from the classpath.


<img src="./JVM_ReportScreenshots/ClassLoaderSubsystem.png" width="600"/>

## Class Loading process - parent delegation model
Whenever a class needs to be loaded:
* The Application ClassLoader first asks Platform ClassLoader.
* The Platform ClassLoader asks Bootstrap ClassLoader.
* If Bootstrap ClassLoader can't find it, control returns to Platform
  ClassLoader
* If Platform ClassLoader can't find it, Application ClassLoader attempts
  to load it.

<img src="./JVM_ReportScreenshots/ClassLoadingProcess.png" width="600"/>

## Linking Phase: 
The Linking phase consists of three steps:
1. Verification: Checks the byte code (class file) for illegal operations or tampering, ensuring it adheres to specifications and preventing security risks.
2. Preparation: Allocates memory in the Method Area for static variables (class variables) and assigns them default values (e.g., zeros or nulls).
3. Resolution: Replaces symbolic references (names of classes) with direct references (actual memory addresses).

<img src="./JVM_ReportScreenshots/LinkingPhase.png" width="600"/>

<img src="./JVM_ReportScreenshots/Resolution.PNG" width="600"/>

## Initialization Phase:
The Initialization Phase is the final step of class loading in JVM. This phase
ensures that all static variables and static blocks are executed in a
well-defined order before the class is used.

**Steps of Initialization:**
* Execution of static variable assignments
* Execution of static blocks in the order they appear
* Ensuring superclass initialization before subclass.

# Runtime Data Areas
The Runtime Data Areas define how the JVM allocates memory, which is subdivided into several critical sections.
* **Method Area**: Stores the loaded classes and static variables. The Method Area and the Heap Area are shared across all threads.
* **Heap Area**: This is where objects and instance variables are stored. Objects are created inside the heap when the code is actually executing. Garbage Collection only runs inside the Heap.
* **Stack Area (Stack Memory)**: Stores method invocations (method calls) and local variables. Unlike the Heap and Method Area, each thread has its own separate Stack Area.
* **Program Counter (PC) Register**: Stores the address of the next CPU instruction that the JVM is scheduled to execute.
* **Native Method Stacks**: Used for the invocation stack of C++ methods called from Java

<img src="./JVM_ReportScreenshots/RuntimeDataAreas.png" width="600"/>

# Execution Engine
The Execution Engine is the component responsible for converting the byte code into platform-specific machine code and executing it. 

This process of byte code conversion to machine code is known as interpretation.

The Execution Engine contains the JIT Compiler, the Interpreter, and the Garbage Collector. 

Garbage Collection (GC) is a process that cleans up unreferenced objects stored in the Heap memory.

<img src="./JVM_ReportScreenshots/ExecutionEngine.png" width="600"/>

# JIT Compiler vs Interpreter
Java is classified as both a compiled and interpreted language: 

Java source code is compiled into platform-independent byte code (class files), which is then interpreted into platform-specific machine code by the JVM's Execution Engine. 

The engine utilizes either the Interpreter or the JIT Compiler, automatically determining the best approach based on the code's access patterns.

## Interpreter:
* **Function**: Executes Java bytecode one instruction at a time.
* **Performance**: Slower execution due to repetitive translation.
* **Memory Usage**: Lower memory usage; no storage of compiled code.
* **Startup Time**: Quick, no initial compilation overhead.
* **Use Case**: Ideal for quickly starting execution and handling rarely used code paths.

## JIT Compiler:
* **Function**: Compiles Java bytecode to native machine code at runtime.
* **Performance**: Faster execution after initial compilation; applies optimizations.
* **Memory Usage**: Higher memory usage; stores compiled machine code.
* **Startup Time**: Slower due to compilation overhead, but faster subsequent execution.
* **Use Case**: Best for frequently executed code paths (hot spots) for long-term
performance gains.

### Compilation vs Interpretation:
* Compilation converts source code into bytecode, whereas interpretation
executes bytecode directly by the JVM.
* The compilation is done once during the development process, while
interpretation happens each time the program is run.
* Compilation allows for the optimization of the code, while interpretation
provides greater flexibility and dynamic behavior.
* Overall, both compilation and interpretation play important roles in Java
programming, and the choice of which to use will depend on the specific
needs of the program.

| Command | Purpose |
| --- | --- |
|java -Xint       | Runs only in interpreted mode (JIT disabled)
|java -Xcomp      | Runs with aggressive JIT compilation
|java -XX:        |+PrintCompilation Shows which methods JIT compiled
|java -XX:+LogCompilation | Logs detailed JIT compilation info
|java -XX:+PrintInterpreter | Prints methods executed in interpreted mode


# Write Once, Run Anywhere:
The capability for Java to "Write Once, Run Anywhere" (WO-RA) stems from its use of platform-independent bytecode.
1. Compilation:
   Java source code is first converted into platform code,
   known as bytecode or the .class file, using a compiler.
2. Platform Independence:
   This bytecode acts as an intermediary representation that is independent of any specific operating system.
   This means the code written on one OS (e.g., Windows) can be moved to another (e.g., Mac or Linux).
3. Execution:
   The WO-RA capability is enabled by the JVM.
   When the bytecode is executed on a machine, the local, platform-dependent JVM takes the bytecode
   and converts it into native machine code (interpretation).
4. JDK Dependence:
   While Java as a language is platform independent,
   the JDK (and the JVM contained within it) is platform dependent,
   as each operating system requires its own specific JVM version that can translate the bytecode into the OS's specific CPU instructions.
<img src="./JVM_ReportScreenshots/PlatformIndependence.png" width="600"/>