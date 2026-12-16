package io.komune.c2.chaincode.dsl

interface EndorserDTO {
    /**
     * The peer name.
     */
    val peer: String
    /**
     * The organisation name.
     */
    val organisation: String
}
