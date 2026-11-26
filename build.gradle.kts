plugins {
    id("org.jetbrains.kotlin.jvm") version "2.4.21" apply false
    id("com.autonomousapps.dependency-analysis") version "3.20.4"
}

dependencyAnalysis {
    useTypesafeProjectAccessors(true)
    reporting {
        printBuildHealth(true)
    }
}
