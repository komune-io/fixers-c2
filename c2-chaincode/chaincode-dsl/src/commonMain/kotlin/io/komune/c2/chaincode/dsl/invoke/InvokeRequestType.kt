package io.komune.c2.chaincode.dsl.invoke

@Suppress("EnumNaming") // wire names: `query` and `invoke` are what the gateway reads
enum class InvokeRequestType {
    query, invoke
}
