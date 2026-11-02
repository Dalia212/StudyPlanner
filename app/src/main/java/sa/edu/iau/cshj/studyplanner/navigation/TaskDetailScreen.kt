package sa.edu.iau.cshj.studyplanner.navigation

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

// P2.5: State Class
data class TaskDetailUiState(
    val title: String = ""
)

// P2.5: Stateless Screen
@Composable
fun TaskDetailScreen(
    uiState: TaskDetailUiState,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Task: ${uiState.title}",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(onClick = onShareClick) {
            Text("Share Task")
        }

        OutlinedButton(onClick = onBackClick) {
            Text("Back to Home")
        }
    }
}

// P2.5: Preview 1
@Preview(showBackground = true, name = "Task 1")
@Composable
fun TaskDetailPreview1() {
    StudyPlannerTheme {
        TaskDetailScreen(
            uiState = TaskDetailUiState("Lab 4 Report"),
            onShareClick = {},
            onBackClick = {}
        )
    }
}

// P2.5: Preview 2
@Preview(showBackground = true, name = "Task 2")
@Composable
fun TaskDetailPreview2() {
    StudyPlannerTheme {
        TaskDetailScreen(
            uiState = TaskDetailUiState("Study for Midterm"),
            onShareClick = {},
            onBackClick = {}
        )
    }
}

// P2.6: Task Detail Route
@Composable
fun TaskDetailRoute(
    title: String,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    TaskDetailScreen(
        uiState = TaskDetailUiState(title = title),
        onShareClick = {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Today I'm studying: $title"
                )
                type = "text/plain"
            }

            val shareIntent = Intent.createChooser(
                sendIntent,
                "Share via"
            )

            context.startActivity(shareIntent)
        },
        onBackClick = onBackClick
    )
}