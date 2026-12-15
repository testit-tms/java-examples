# Appium-Gradle-JUnit5 example
Example of tests with Appium and JUnit5 frameworks and adapter for Test IT of a Gradle project

## Setup

1. Install [Java 11+](https://adoptium.net/)
2. Install [Gradle](https://gradle.org/install/)
3. Clone this repository `git clone https://github.com/testit-tms/java-examples.git && cd appium-gradle-junit5`
4. Configure the tests to run in **testit.properties** file. [How to configure?](https://github.com/testit-tms/adapters-java/tree/main/testit-adapter-junit5#configuration)
5. Start Appium Server (`http://127.0.0.1:4723`)
6. Run tests via `gradle test` to upload the results to TMS

## Project structure

* **src/test/java/** – test files
  * **ru.testit.samples.ExampleTests.java** – simple test examples with [annotations testit-adapter-junit5](https://github.com/testit-tms/adapters-java/tree/main/testit-adapter-junit5#usage)
  * **ru.testit.samples.Steps.java** – simple examples of [steps](https://github.com/testit-tms/adapters-java/tree/main/testit-adapter-junit5#usage)
  * **ru.testit.samples.DriverFactory.java** – Appium session factory
* **src/test/resources/** – resource files for tests
    * **testit.properties** - configuration file where specified base options for tests
* **build.gradle** - [build file](https://docs.gradle.org/current/userguide/tutorial_using_tasks.html) of a Gradle project
