package ssm.sdk.core.invoke.builder

import io.komune.c2.chaincode.dsl.InvokeFunction
import io.komune.c2.chaincode.dsl.invoke.InvokeArgs

interface HasList: HasQueryName {

    fun listArgs(): InvokeArgs {
        return InvokeArgs(
            function = InvokeFunction(LIST_FUNCTION),
            values = listOf(queryName.value)
        )
    }

    companion object {
        const val LIST_FUNCTION = "list"
    }
}
