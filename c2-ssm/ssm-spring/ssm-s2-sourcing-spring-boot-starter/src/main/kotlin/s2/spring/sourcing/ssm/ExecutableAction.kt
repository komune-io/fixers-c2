package s2.spring.sourcing.ssm

data class ExecutableAction<EVENT>(
    val event: EVENT,
    val iteration: Int?
) {
    val action: Action = if(iteration == null) Action.CREATE else Action.UPDATE
}
