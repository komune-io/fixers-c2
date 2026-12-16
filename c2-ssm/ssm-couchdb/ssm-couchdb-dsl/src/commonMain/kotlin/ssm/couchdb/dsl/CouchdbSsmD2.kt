package ssm.couchdb.dsl

/**
 * @d2 section
 * @page
 * Next to the blockchain, there may be a CouchDB database duplicating some data within the chain
 * for query optimization purpose.
 * As it is a more classic database, queries take much less time to complete
 * but the data lose the benefits of being in a blockchain.
 * @@title SSM-COUCHDB/General
 */
interface CouchdbSsmD2
