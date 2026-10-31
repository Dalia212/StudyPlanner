package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

// P1.3: State Class
data class PlannerUiState(
    val studentName: String = "Dalia Aldosari",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0
)

// P1.4: Stateless Composable
@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onCompleteTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hello, ${uiState.studentName}!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "${uiState.completedTasks} of ${uiState.totalTasks} tasks done",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onCompleteTask,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text("Complete a Task")
        }
    }
}

// P1.5: Preview 1
@Preview(showBackground = true, name = "0 Done")
@Composable
fun PlannerHomeScreenPreviewEmpty() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(completedTasks = 0),
            onCompleteTask = {}
        )
    }
}

// P1.5: Preview 2
@Preview(showBackground = true, name = "3 Done")
@Composable
fun PlannerHomeScreenPreviewProgress() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(completedTasks = 3),
            onCompleteTask = {}
        )
    }
}