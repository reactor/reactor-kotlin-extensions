/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package reactor.kotlin.core.publisher

import org.junit.Ignore;
import org.junit.Test
import reactor.test.StepVerifier
import reactor.test.publisher.TestPublisher

class MonoFunctionsTests {

    @Test
    @Ignore
    fun `whenComplete with void Publishers`() {
        val publishers = Array(3) { TestPublisher.create<Void>() }
        publishers.forEach { it.complete() }
        StepVerifier.create(whenComplete(*publishers))
                .verifyComplete()
    }

    @Test
    fun `whenComplete with two Monos`() {
        StepVerifier.create(whenComplete("foo1".toMono(), "foo2".toMono()))
                .verifyComplete()
    }

    @Test
    fun `zip with Monos and combinator`() {
        val mono = zip("foo1".toMono(), "foo2".toMono(), "foo3".toMono()) { it.joinToString() }
        StepVerifier.create(mono)
                .expectNext("foo1, foo2, foo3")
                .verifyComplete()
    }

}
