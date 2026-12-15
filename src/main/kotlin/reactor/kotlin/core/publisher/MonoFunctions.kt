/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

@file:JvmName("MonoWhenFunctionsKt") // TODO Remove in next major version
package reactor.kotlin.core.publisher

import org.reactivestreams.Publisher
import reactor.core.publisher.Mono

/**
 * Aggregates this [Iterable] of void [Publisher]s into a new [Mono].
 * An alias for a corresponding [Mono.when] to avoid use of `when`, which is a keyword in Kotlin.
 *
 * TODO Move to MonoExtensions.kt in next major version
 *
 * @author DoHyung Kim
 * @author Sebastien Deleuze
 * @since 3.1
 */
fun Iterable<Publisher<*>>.whenComplete(): Mono<Void> = Mono.`when`(this)

/**
 * Merges this [Iterable] of [Mono]s into a new [Mono] by combining them
 * with [combinator].
 *
 * TODO Move to MonoExtensions.kt in next major version
 *
 * @author DoHyung Kim
 * @since 3.1
 */
@Suppress("UNCHECKED_CAST")
inline fun <T : Any, R : Any> Iterable<Mono<T>>.zip(crossinline combinator: (List<T>) -> R): Mono<R> =
        Mono.zip(this) { combinator(it.asList() as List<T>) }

/**
 * Aggregates the given void [Publisher]s into a new void [Mono].
 * An alias for a corresponding [Mono.when] to avoid use of `when`, which is a keyword in Kotlin.
 *
 * @author DoHyung Kim
 * @author Sebastien Deleuze
 * @since 3.1
 */
fun whenComplete(vararg sources: Publisher<*>): Mono<Void> = MonoBridges.`when`(sources)

/**
 * Aggregates the given [Mono]s into a new [Mono].
 *
 * @author DoHyung Kim
 * @since 3.1
 */
@Suppress("UNCHECKED_CAST")
fun <R : Any> zip(vararg monos: Mono<*>, combinator: (Array<*>) -> R): Mono<R> =
        MonoBridges.zip(combinator, monos)