package ssm.data.spring.autoconfigure

import org.slf4j.LoggerFactory
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ssm.api.DataSsmQueryFunctionImpl
import ssm.chaincode.dsl.config.SsmChaincodeProperties
import ssm.couchdb.dsl.config.SsmCouchdbConfig
import ssm.data.dsl.SsmApiQueryFunctions
import ssm.data.dsl.config.DataSsmConfig

@EnableConfigurationProperties(SsmDataProperties::class)
@Configuration(proxyBeanMethods = false)
class DataSsmAutoConfiguration {

    private val logger = LoggerFactory.getLogger(DataSsmAutoConfiguration::class.java)

    @Bean
    @ConditionalOnMissingBean(SsmCouchdbConfig::class)
    @ConditionalOnProperty(prefix = "ssm.couchdb", name = ["url"])
    fun dataCouchdbSsmConfig(dataSsmProperties: SsmDataProperties): SsmCouchdbConfig? {
        logger.debug("Configuration of ${DataSsmAutoConfiguration::dataCouchdbSsmConfig.name}...")
        return dataSsmProperties.couchdb
    }
    @Bean
    @ConditionalOnMissingBean(SsmChaincodeProperties::class)
    @ConditionalOnProperty(prefix = "ssm.chaincode", name = ["url"])
    fun ssmChaincodeConfig(dataSsmProperties: SsmDataProperties): SsmChaincodeProperties? {
        logger.debug("Configuration of ${DataSsmAutoConfiguration::ssmChaincodeConfig.name}...")
        return dataSsmProperties.chaincode
    }

    @Bean
    @ConditionalOnMissingBean(DataSsmConfig::class)
    @ConditionalOnBean(value = [SsmCouchdbConfig::class, SsmChaincodeProperties::class])
    fun dataSsmConfig(
        dataSsmProperties: SsmDataProperties,
        ssmCouchdbConfig: SsmCouchdbConfig,
        ssmChaincodeProperties: SsmChaincodeProperties
    ): DataSsmConfig {
        logger.debug("Configuration of ${DataSsmAutoConfiguration::dataSsmConfig.name}...")
        return DataSsmConfig(dataSsmProperties.batch, ssmCouchdbConfig, ssmChaincodeProperties)
    }

    @Bean
    @ConditionalOnMissingBean(SsmApiQueryFunctions::class)
    @ConditionalOnBean(value = [DataSsmConfig::class])
    fun ssmApiQueryFunctions(ssmDataConfig: DataSsmConfig): SsmApiQueryFunctions {
        logger.debug("Configuration of ${DataSsmAutoConfiguration::ssmApiQueryFunctions.name}...")
        return DataSsmQueryFunctionImpl(ssmDataConfig)
    }
}
