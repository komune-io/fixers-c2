package s2.sample.orderbook.storing.app.ssm.config

import org.springframework.stereotype.Service
import s2.sample.subautomate.domain.OrderBookState
import s2.sample.subautomate.domain.model.OrderBook
import s2.sample.subautomate.domain.model.OrderBookId
import s2.spring.automate.executor.S2AutomateExecutorSpring

@Service
class OrderBookS2EventAggregate : S2AutomateExecutorSpring<OrderBookState, OrderBookId, OrderBook>()
