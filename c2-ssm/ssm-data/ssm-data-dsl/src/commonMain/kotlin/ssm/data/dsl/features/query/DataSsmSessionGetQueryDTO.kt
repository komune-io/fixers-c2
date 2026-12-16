package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.SessionName
import ssm.chaincode.dsl.model.uri.SsmUriDTO
import ssm.data.dsl.model.DataSsmSession

@JsExport
@JsName("DataSsmSessionGetQueryDTO")
interface DataSsmSessionGetQueryDTO : DataQueryDTO {
    /**
     * Identifier of the session to retrieve.
     * @example [DataSsmSession.sessionName]
     */
    val sessionName: SessionName
    override val ssmUri: SsmUriDTO
}
