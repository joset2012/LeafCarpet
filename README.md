# LeafCarpet
A useful pugin achieved some carpet function.

## Build and dev
```./gradlew ```
This command will build a mod at ```/build/libs```.
You can change the version name in ```build.gradle```.

## JDK Configuration

This project requires **JDK 21** to match the Leaves API requirements. To configure a different JDK path, modify the following files:

### 1. `gradle.properties`
Set the JDK path that Gradle should use:
```properties
org.gradle.java.home=/path/to/your/jdk
```

Common JDK paths:
- Arch Linux: `/usr/lib/jvm/java-21-openjdk`
- Ubuntu/Debian: `/usr/lib/jvm/java-21-openjdk-amd64`
- macOS: `/Library/Java/JavaVirtualMachines/jdk-21.jdk/Contents/Home`
You can run 'which java' to find out java path.

### 2. `build.gradle`
Update the Java version compatibility settings:
```gradle
java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

tasks.withType(JavaCompile).configureEach {
    options.encoding = 'UTF-8'
    options.release = 21
}
```

**Note:** This project must use JDK 21 due to Leaves API compatibility requirements. Using a different version may cause runtime issues.

### Check your installed JDKs
Run `java -version` to check your current Java version, or use `ls /usr/lib/jvm/` to see all installed JDKs on Linux systems.
