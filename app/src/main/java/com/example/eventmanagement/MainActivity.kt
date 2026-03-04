package com.example.eventmanagement

enum class Daypart {
    MORNING,
    AFTERNOON,
    EVENING
}

data class Event(
    val title: String,
    val description: String? = null,
    val daypart: Daypart,
    val durationInMinutes: Int
)

// Extension property
val Event.durationOfEvent: String
    get() = if (durationInMinutes < 60) {
        "short"
    } else {
        "long"
    }

fun main() {
    val event1 = Event("Wake up", "Time to get up", Daypart.MORNING, 0)
    val event2 = Event("Eat breakfast", daypart = Daypart.MORNING, durationInMinutes = 15)
    val event3 = Event("Learn about Kotlin", daypart = Daypart.AFTERNOON, durationInMinutes = 30)
    val event4 = Event("Practice Compose", daypart = Daypart.AFTERNOON, durationInMinutes = 60)
    val event5 = Event("Watch DevBytes video", daypart = Daypart.AFTERNOON, durationInMinutes = 10)
    val event6 = Event("Check Android Jetpack library", daypart = Daypart.EVENING, durationInMinutes = 45)

    val events = mutableListOf(event1, event2, event3, event4, event5, event6)

// Task 4
    val shortEvents = events.filter { it.durationInMinutes < 60 }
    println("You have ${shortEvents.size} short events.")

// Task 5
    val groupedEvents = events.groupBy { it.daypart }
    groupedEvents.forEach { (daypart, eventsList) ->
        println("$daypart: ${eventsList.size} events")
    }

// Task 6
    println("Last event of the day: ${events.last().title}")

// Task 7
    println("Duration of first event of the day: ${events[0].durationOfEvent}")


}
