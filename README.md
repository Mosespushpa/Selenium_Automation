# Selenium Automation
    Day 1: Introduction to Selenium and Environment Setup
           * Install Java
           * Install Preferred IDE, IntelliJ
           * Install Maven
           * Verify Java and Maven Installation
           * Download jar files for Selenium WebDriver and attach them to the project
           * Create a new Maven project in IntelliJ
           * Add dependencies for Selenium WebDriver in the pom.xml file, use the below code snippet to add dependencies for Selenium WebDriver in the pom.xml file:
           ```xml <!-- Source: https://mvnrepository.com/artifact/org.seleniumhq.selenium/selenium-java -->
        <dependency>
            <groupId>org.seleniumhq.selenium</groupId>
            <artifactId>selenium-java</artifactId>
            <version>4.45.0</version>
            <scope>compile</scope>
        </dependency>
        ```
           * Create a package in scr/test/(package name) and create a class in the package
           * Write a simple Selenium test to open a web page and verify the title
           * Run the test and verify that it passes successfully