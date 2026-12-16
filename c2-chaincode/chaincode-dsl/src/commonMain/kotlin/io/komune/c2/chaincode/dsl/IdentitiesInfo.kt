package io.komune.c2.chaincode.dsl

import kotlin.js.JsExport
import kotlin.js.JsName
import kotlinx.serialization.Serializable

/**
 * @d2 model
 * @parent [ssm.chaincode.dsl.SsmChaincodeD2Model]
 */
// A data class would add copy and componentN to the exported JS surface.
@Suppress("UseDataClass")
@Serializable
@JsExport
@JsName("IdentitiesInfo")
class IdentitiesInfo(
    override val id: String,
    override val mspid: String,
) : IdentitiesInfoDTO
