package ssm.sdk.core.invoke.builder

import ssm.sdk.core.invoke.query.SsmQueryName

interface HasQueryName {
    val queryName: SsmQueryName
}
