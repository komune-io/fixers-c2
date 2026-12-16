package ssm.sdk.core.invoke.builder

import ssm.sdk.core.invoke.query.SsmQueryName

open class QueryBuilder(override val queryName: SsmQueryName): HasQueryName
