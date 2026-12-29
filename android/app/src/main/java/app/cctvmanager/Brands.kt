package app.cctvmanager

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RemoveCircleOutline
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

private enum class Works { Yes, AfterSetup, No }

/** What people in India mostly have at home, and what each needs. Keep it the same as the table in README.md. */
private val BRANDS = listOf(
    Triple(R.string.brands_cp_plus_name, Works.Yes, R.string.brands_cp_plus_text),
    Triple(R.string.brands_dahua_name, Works.Yes, R.string.brands_dahua_text),
    Triple(R.string.brands_trueview_name, Works.Yes, R.string.brands_trueview_text),
    Triple(R.string.brands_hikvision_name, Works.AfterSetup, R.string.brands_hikvision_text),
    Triple(R.string.brands_tapo_name, Works.AfterSetup, R.string.brands_tapo_text),
    Triple(R.string.brands_imou_ezviz_name, Works.AfterSetup, R.string.brands_imou_ezviz_text),
    Triple(R.string.brands_others_name, Works.AfterSetup, R.string.brands_others_text),
    Triple(R.string.brands_maker_app_name, Works.No, R.string.brands_maker_app_text),
)

@Composable
fun BrandsSheet(onDone: () -> Unit) = ModalBottomSheet(onDone, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true), containerColor = Card) {
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).navigationBarsPadding().padding(horizontal = 22.dp).padding(bottom = 18.dp), Arrangement.spacedBy(18.dp)) {
        Text(stringResource(R.string.brands_title), style = MaterialTheme.typography.titleLarge)
        Text(stringResource(R.string.brands_intro), color = Soft)
        BRANDS.forEach { (name, works, text) ->
            Row {
                when (works) {
                    Works.Yes -> Icon(Icons.Rounded.CheckCircle, stringResource(R.string.brands_works), Modifier.padding(top = 1.dp).size(22.dp), Good)
                    Works.AfterSetup -> Icon(Icons.Rounded.Tune, stringResource(R.string.brands_works_after_change), Modifier.padding(top = 1.dp).size(22.dp), Accent)
                    Works.No -> Icon(Icons.Rounded.RemoveCircleOutline, stringResource(R.string.brands_does_not_work), Modifier.padding(top = 1.dp).size(22.dp), Soft)
                }
                Column(Modifier.padding(start = 14.dp)) {
                    Text(stringResource(name), style = MaterialTheme.typography.titleMedium)
                    Text(stringResource(text), color = Soft, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        Text(stringResource(R.string.brands_footer), color = Soft, style = MaterialTheme.typography.bodyMedium)
        Big(stringResource(R.string.brands_done), Modifier.fillMaxWidth(), quiet = true, onClick = onDone)
    }
}
