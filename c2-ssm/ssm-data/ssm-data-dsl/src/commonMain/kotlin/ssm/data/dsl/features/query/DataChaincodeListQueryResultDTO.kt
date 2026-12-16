package ssm.data.dsl.features.query

import io.komune.c2.chaincode.dsl.ChaincodeUri
import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("DataChaincodeListQueryResultDTO")
interface DataChaincodeListQueryResultDTO {
    /**
     * List of all retrieved SSMs.
     */
    val items: List<ChaincodeUri>
}
