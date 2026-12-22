package ckgod.snowball.invest.feature.detail.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ckgod.snowball.invest.ui.extensions.formatDecimal
import ckgod.snowball.invest.ui.component.GradientProgressIndicator
import ckgod.snowball.invest.ui.theme.getPhaseBrush
import ckgod.snowball.invest.ui.theme.getPhaseTrackColor
import com.ckgod.snowball.model.InvestmentStatusResponse

@Composable
fun StrategyDashboard(
    data: InvestmentStatusResponse
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // T-Value Progress
            Text(
                text = "T-Value 진행도",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${data.tValue.formatDecimal()} / ${data.totalDivision}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${((data.tValue / data.totalDivision) * 100).toInt()}%",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            GradientProgressIndicator(
                progress = data.tValue.toFloat() / data.totalDivision.toFloat(),
                brush = getPhaseBrush(data.phase),
                trackColor = getPhaseTrackColor(data.phase),
                height = 12.dp,
                cornerRadius = 6.dp,
                animationKey = "strategy_dashboard_${data.ticker}"
            )
        }
    }
}
