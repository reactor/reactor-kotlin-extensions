/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package reactor.kotlin.core.publisher;

import java.util.function.Function;

import org.reactivestreams.Publisher;
import reactor.core.publisher.Mono;

/**
 * Utilities to avoid vararg array copying overhead when relaying vararg parameters
 * to underlying Java methods from their corresponding Kotlin functions.
 * <p>
 * When <a href="https://youtrack.jetbrains.com/issue/KT-17043">this</a> issue is
 * resolved, uses of these bridge methods can be removed.
 *
 * @author DoHyung Kim
 * @since 3.1
 */
final class MonoBridges {

	static <R> Mono<R> zip(Function<? super Object[], ? extends R> combinator, Mono<?>[] monos) {
		return Mono.zip(combinator, monos);
	}

	static Mono<Void> when(Publisher<?>[] sources) {
		Publisher<?>[] tmp = sources;
		// Ensure the Java array is Publisher[] and not a more specific subtype array.
		// Kotlin's Array(1) { TestPublisher.create<Void>() } would result in TestPublisher[] at runtime
		// and as a consequence fail since the internal operator logic can modify the array and wrap the Publisher
		// instances as Mono.
		if (!(sources.getClass().getComponentType().isAssignableFrom(Publisher.class))) {
			tmp = new Publisher[sources.length];
			System.arraycopy(sources, 0, tmp, 0, sources.length);
		}
		return Mono.when(tmp);
	}
}
