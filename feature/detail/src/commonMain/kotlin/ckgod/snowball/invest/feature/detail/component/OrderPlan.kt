package ckgod.snowball.invest.feature.detail.component

import com.ckgod.snowball.model.InvestmentStatusResponse
import com.ckgod.snowball.model.TradePhase

internal data class OrderPlanLine(val label: String, val price: String)

internal data class OrderPlan(
    val isReverse: Boolean,
    val buy: List<OrderPlanLine>,
    val sell: List<OrderPlanLine>
)

/**
 * 다음 주문 카드에 보여 줄 줄. 리버스모드(서버가 EXHAUSTED 로 보낸다)는 별지점이 최근 5일 종가 평균이고
 * 평단 매수·목표가 매도가 없다. 첫날은 서버가 매수·매도 가격을 모두 0 으로 보내며 MOC 매도만 나간다.
 */
internal fun InvestmentStatusResponse.toOrderPlan(display: (Double) -> String): OrderPlan {
    if (phase != TradePhase.EXHAUSTED) {
        return OrderPlan(
            isReverse = false,
            buy = listOf(
                OrderPlanLine("별% LOC", display(nextBuyStarPrice)),
                OrderPlanLine("평단 LOC", display(avgPrice))
            ),
            sell = listOf(
                OrderPlanLine("별% LOC", display(nextSellStarPrice)),
                OrderPlanLine("목표 지정가", display(nextSellTargetPrice))
            )
        )
    }

    val isFirstDay = nextBuyStarPrice == 0.0 && nextSellStarPrice == 0.0
    fun loc(price: Double) = if (price > 0.0) listOf(OrderPlanLine("5일 평균 LOC", display(price))) else emptyList()
    return OrderPlan(
        isReverse = true,
        buy = loc(nextBuyStarPrice),
        sell = if (isFirstDay) listOf(OrderPlanLine("MOC", "종가")) else loc(nextSellStarPrice)
    )
}
