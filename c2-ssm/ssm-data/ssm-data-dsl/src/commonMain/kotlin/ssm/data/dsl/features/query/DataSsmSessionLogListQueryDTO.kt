package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.uri.SsmUriDTO

@JsExport
@JsName("DataSsmSessionLogListQueryDTO")
interface DataSsmSessionLogListQueryDTO : DataQueryDTO {
    /**
     * Identifier of the session to retrieve.
     * @example "DataSsmSessionId"
     */
    val sessionName: SessionName
    override val ssmUri: SsmUriDTO
}
