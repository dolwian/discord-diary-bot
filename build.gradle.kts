plugins {
    java
    application
    id("com.gradleup.shadow") version "9.6.1"
}

group = "com.github.dolwian"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation("net.dv8tion:JDA:6.8.0")
    implementation("ch.qos.logback:logback-classic:1.6.9")
    implementation("org.xerial:sqlite-jdbc:3.47.2.0")
}

application {
    // Укажите полный путь к классу с методом main
    mainClass.set("com.github.dolwian.discorddiarybot.Main")
}

tasks.test {
    useJUnitPlatform()
}