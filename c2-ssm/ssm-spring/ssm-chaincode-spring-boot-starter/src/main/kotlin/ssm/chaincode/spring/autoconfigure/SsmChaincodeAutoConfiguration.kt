package ssm.chaincode.spring.autoconfigure

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ssm.chaincode.dsl.config.SsmBatchProperties
import ssm.chaincode.dsl.config.SsmChaincodeProperties
import ssm.chaincode.f2.ChaincodeSsmQueriesImpl

@ConditionalOnProperty(prefix = "ssm.chaincode", name = ["url"])
@EnableConfigurationProperties(SsmChaincodeConfiguration::class)
@Configuration(proxyBeanMethods = false)
class SsmChaincodeAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(SsmChaincodeProperties::class)
    fun ssmChaincodeProperties(
        ssmChaincodeProperties: SsmChaincodeConfiguration
    ): SsmChaincodeProperties = ssmChaincodeProperties.chaincode

    @Bean
    @ConditionalOnMissingBean(SsmBatchProperties::class)
    fun ssmBatchProperties(
        ssmChaincodeProperties: SsmChaincodeConfiguration
    ): SsmBatchProperties = ssmChaincodeProperties.batch

    @Bean
    fun ssmChaincodeQueryFunctions(
        ssmChaincodeProperties: SsmChaincodeProperties,
        ssmBatchProperties: SsmBatchProperties,
    ): ChaincodeSsmQueriesImpl = ChaincodeSsmQueriesImpl(ssmBatchProperties, ssmChaincodeProperties)
}
