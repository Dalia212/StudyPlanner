package sa.edu.iau.cshj.studyplanner.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import sa.edu.iau.cshj.studyplanner.PlannerHomeScreen
import sa.edu.iau.cshj.studyplanner.PlannerUiState

@Composable
fun StudyPlannerApp() {
    val navController = rememberNavController()

    var uiState by remember { mutableStateOf(PlannerUiState()) }

    NavHost(navController = navController, startDestination = PlannerHome) {

        composable<PlannerHome> {
            PlannerHomeScreen(
                uiState = uiState,
                onCompleteTask = {
                    if (uiState.completedTasks < uiState.totalTasks) {
                        uiState = uiState.copy(completedTasks = uiState.completedTasks + 1)
                    }
                },
                onTaskClick = { taskTitle ->
                    navController.navigate(TaskDetail(taskTitle))
                }
            )
        }
        composable<TaskDetail> { backStackEntry ->
            val taskDetailRoute = backStackEntry.toRoute<TaskDetail>()
            TaskDetailRoute(
                title = taskDetailRoute.title,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}


