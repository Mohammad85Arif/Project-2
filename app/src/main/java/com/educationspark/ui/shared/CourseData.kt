
package com.educationspark.ui.shared

data class SimpleCourse(val title: String, val description: String, val priceLabel: String)

val sampleCourses = listOf(
    SimpleCourse("Intro to Python","Get started with Python programming.","Free"),
    SimpleCourse("Android Development","Build modern Android apps with Compose.","CA$49"),
    SimpleCourse("Data Analysis","Analyze data with Pandas & NumPy.","CA$59"),
    SimpleCourse("Web Fundamentals","HTML, CSS, and JS from scratch.","Free"),
    SimpleCourse("UI/UX Design","Design delightful user experiences.","CA$39"),
    SimpleCourse("Cloud Basics","Intro to cloud concepts and services.","CA$29")
)
