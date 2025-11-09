package com.sonu.core.domain.util

/**
 * A discriminated union that encapsulates a successful result with a value of type [D]
 * or a failure with an error of type [E].
 *
 * @param D The type of the successful data.
 * @param E The type of the error, which must be a subtype of [Error].
 */
sealed interface Result<out D, out E : Error> {
    /**
     * Represents a successful result.
     * @param data The data returned from the successful operation.
     */
    data class Success<out D>(val data: D) : Result<D, Nothing>

    /**
     * Represents a failed result.
     * @param error The error that occurred during the operation.
     */
    data class Failure<out E : Error>(val error: E) : Result<Nothing, E>
}

/**
 * Transforms the data of a [Result.Success] from type [T] to type [R].
 * If the [Result] is a [Result.Failure], it remains unchanged.
 *
 * @param map The function to apply to the data if the result is a success.
 * @return A new [Result] with the transformed data or the original error.
 */
internal fun <T, E : Error, R> Result<T, E>.map(map: (T) -> R): Result<R, E> {
    return when (this) {
        is Result.Failure -> Result.Failure(error)
        is Result.Success -> Result.Success(map(data))
    }
}

/**
 * Performs the given [action] on the encapsulated data if this instance represents a [Result.Success].
 * Returns the original [Result] instance unchanged.
 *
 * @param action The action to perform on the success data.
 * @return The original `Result` instance.
 */
inline fun <T, E : Error> Result<T, E>.onSuccess(action: (T) -> Unit): Result<T, E> {
    return when (this) {
        is Result.Failure -> this
        is Result.Success -> {
            action(this.data)
            this
        }
    }
}

/**
 * Performs the given [action] on the encapsulated error if this instance represents a [Result.Failure].
 * Returns the original [Result] instance unchanged.
 *
 * @param action The action to perform on the failure error.
 * @return The original `Result` instance.
 */
inline fun <T, E : Error> Result<T, E>.onFailure(action: (E) -> Unit): Result<T, E> {
    return when (this) {
        is Result.Failure -> {
            action(error)
            this
        }

        is Result.Success -> this
    }
}

/**
 * Converts a [Result] with any data type into an [EmptyResult], preserving the error type.
 * This is useful when the success data itself is not important, only the fact that the operation succeeded.
 *
 * @return An [EmptyResult] which is a `Result<Unit, E>`.
 */
fun <T, E : Error> Result<T, E>.asEmptyResult(): EmptyResult<E> {
    return map { }
}

/**
 * A typealias for a [Result] that has no meaningful data on success, represented by [Unit].
 * This signifies that an operation completed successfully, without needing to return a specific value.
 */
typealias EmptyResult<E> = Result<Unit, E>