/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package reactor.kotlin.core.util.function

import reactor.util.function.*


/**
 * Extension for [Tuple2] to work with destructuring declarations.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
operator fun <T : Any> Tuple2<T, *>.component1(): T = t1

/**
 * Extension for [Tuple2] to work with destructuring declarations.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
operator fun <T : Any> Tuple2<*, T>.component2(): T = t2

/**
 * Extension for [Tuple3] to work with destructuring declarations.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
operator fun <T : Any> Tuple3<*, *, T>.component3(): T = t3

/**
 * Extension for [Tuple4] to work with destructuring declarations.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
operator fun <T : Any> Tuple4<*, *, *, T>.component4(): T = t4

/**
 * Extension for [Tuple5] to work with destructuring declarations.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
operator fun <T : Any> Tuple5<*, *, *, *, T>.component5(): T = t5

/**
 * Extension for [Tuple6] to work with destructuring declarations.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
operator fun <T : Any> Tuple6<*, *, *, *, *, T>.component6(): T = t6

/**
 * Extension for [Tuple7] to work with destructuring declarations.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
operator fun <T : Any> Tuple7<*, *, *, *, *, *, T>.component7(): T = t7

/**
 * Extension for [Tuple8] to work with destructuring declarations.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
operator fun <T : Any> Tuple8<*, *, *, *, *, *, *, T>.component8(): T = t8
