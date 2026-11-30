package org.example.praktikum1

actual fun platformName(): String = "Desktop (JVM ${System.getProperty("os.name")})"
