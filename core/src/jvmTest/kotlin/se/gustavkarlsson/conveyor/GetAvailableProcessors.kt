package se.gustavkarlsson.conveyor

actual fun getAvailableProcessors(): Int = Runtime.getRuntime().availableProcessors()
