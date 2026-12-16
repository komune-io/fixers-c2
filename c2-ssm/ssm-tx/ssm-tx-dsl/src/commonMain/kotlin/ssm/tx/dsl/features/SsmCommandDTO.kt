package ssm.tx.dsl.features

import f2.dsl.cqrs.Command
import io.komune.c2.chaincode.dsl.ChaincodeUriDTO
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("SsmCommandDTO")
interface SsmCommandDTO : Command {
    /**
     * The uri of a chaincode.
     */
    val chaincodeUri: ChaincodeUriDTO
}
