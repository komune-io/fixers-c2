package io.komune.c2.chaincode.dsl

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("IdentitiesInfoDTO")
interface IdentitiesInfoDTO {
    /**
     * Identifier of the identity.
     * @example "2e3900b7-76f4-4828-9742-31bd39015de6"
     */
    val id: String

    /**
     * Membership service provider identifier.
     * @example "PeerKomune2"
     */
    val mspid: String
}
