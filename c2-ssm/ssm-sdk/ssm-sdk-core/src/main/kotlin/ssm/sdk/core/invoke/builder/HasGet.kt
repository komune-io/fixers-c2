package ssm.sdk.core.invoke.builder

import io.komune.c2.chaincode.dsl.InvokeFunction
import io.komune.c2.chaincode.dsl.invoke.InvokeArgs

interface HasGet: HasQueryName {
    fun queryArgs(username: String): InvokeArgs = InvokeArgs(InvokeFunction(queryName.value), listOf(username))

}
