## Example to find the factors of a number.

Here is a simple Java program that demonstrates the concept of using the period of a modular exponentiation function to find the factors of a number. This code is a simplified version of a fundamental principle used in algorithms like Shor's algorithm for quantum computing.

This program will take a number N and a base a, then find the period of the function f(x)=a(power-x)(mod N). Once it finds the period, it will use that value to calculate potential factors of N using the greatest common divisor.

### Used technology stack in this example

	1  f(x)=a(power-x)(mod N)
	

### Maven initial setup

	$ mvn dependency:tree
	$ mvn eclipse:eclipse


### Build application jar or war

	$ mvn clean package
		

### 1. Run following java program to find factors

	PeriodFactoring.java
	
