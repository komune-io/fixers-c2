package io.komune.c2.chaincode.api.config

import f2.dsl.fnc.operators.BATCH_DEFAULT_CONCURRENCY
import f2.dsl.fnc.operators.BATCH_DEFAULT_SIZE

open class BatchProperties {
    var size: Int = BATCH_DEFAULT_SIZE
    var concurrency: Int = BATCH_DEFAULT_CONCURRENCY
}
