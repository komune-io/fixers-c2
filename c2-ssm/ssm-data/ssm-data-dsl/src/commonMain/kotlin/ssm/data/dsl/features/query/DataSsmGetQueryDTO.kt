package ssm.data.dsl.features.query

import kotlin.js.JsExport
import kotlin.js.JsName
import ssm.chaincode.dsl.model.uri.SsmUriDTO

@JsExport
@JsName("DataSsmGetQueryDTO")
interface DataSsmGetQueryDTO : DataQueryDTO {
    override val ssmUri: SsmUriDTO
}
