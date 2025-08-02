import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
class FixedClock(private val fixedInstant: Instant) : Clock {
    @OptIn(ExperimentalTime::class)
    override fun now(): Instant = fixedInstant
}