import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.dashboardiot.ui.theme.DashboardScreens
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?
) {
        super.onCreate(savedInstanceState)
        setContent {
            DashboardScreens ()
        }
    } }