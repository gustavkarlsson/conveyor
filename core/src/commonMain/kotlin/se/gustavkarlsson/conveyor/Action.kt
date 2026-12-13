package se.gustavkarlsson.conveyor

/**
 * An operation with access to the state of a [Store]. Actions are the only means of modifying the state
 * and can only be issued while the store is started.
 * Running actions will be cancelled when the store's job is cancelled.
 */
public fun interface Action<State> {
    /**
     * The function that runs the action. The state can be accessed through the state argument.
     */
    public suspend fun execute(storeFlow: StoreFlow<State>)
}
