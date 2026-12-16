package ssm.couchdb.dsl

import ssm.chaincode.dsl.model.SsmDTO
import ssm.chaincode.dsl.model.SsmTransitionDTO

/**
 * @d2 model
 * @title Ssm
 * @parent [CouchdbSsmD2Model]
 */
internal interface Ssm: SsmDTO {
    override val name: String
    override val transitions: List<SsmTransitionDTO>
}
