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

val Event.durationOfEvent: String
    get() = if (this.durationInMinutes < 60) {
        "short"
    } else {
        "long"
    }

val Event.isShortEvent: Boolean
    get() = this.durationInMinutes < 60

val Event.durationInHours: Double
    get() = this.durationInMinutes / 60.0

fun main() {

    val events = mutableListOf<Event>()


    events.add(Event(title = "Wake up", description = "Time to get up", daypart = Daypart.MORNING, durationInMinutes = 0))
    events.add(Event(title = "Eat breakfast", description = null, daypart = Daypart.MORNING, durationInMinutes = 15))
    events.add(Event(title = "Learn about Kotlin", description = null, daypart = Daypart.AFTERNOON, durationInMinutes = 30))
    events.add(Event(title = "Practice Compose", description = null, daypart = Daypart.AFTERNOON, durationInMinutes = 60))
    events.add(Event(title = "Watch latest DevBytes video", description = null, daypart = Daypart.AFTERNOON, durationInMinutes = 10))
    events.add(Event(title = "Check out latest Android Jetpack library", description = null, daypart = Daypart.EVENING, durationInMinutes = 45))

    val shortEvents = events.filter { it.isShortEvent }
    println("You have ${shortEvents.size} short events.")

    val eventsByDaypart = events.groupBy { it.daypart }
    eventsByDaypart.forEach { (daypart, dayEvents) ->
        println("$daypart: ${dayEvents.size} events")
    }

    events.lastOrNull()?.let { event ->
        println("Last event of the day: ${event.title}")
    }

    events.forEach { event ->
        println("${event.title}: ${event.durationOfEvent} (${event.durationInHours} h)")
    }
}
