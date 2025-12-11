package com.example.personaltaskmanager.ui

import com.example.personaltaskmanager.R
import com.example.personaltaskmanager.ui.navigation.NavigationDestination

object TaskEditDestination : NavigationDestination {
    override val route = "task_edit"
    override val titleRes = R.string.edit_task_title
//    const val itemIdArg = "itemId"
//    val routeWithArgs = "$route/{$itemIdArg}"
}


//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun TaskEditScreen(
//    navigateBack: () -> Unit,
//    onNavigateUp: () -> Unit,
//    modifier: Modifier = Modifier,
//) {
//    Scaffold(
//        topBar = {
//            TaskManagerTopAppBar(
//                title = stringResource(TaskEditDestination.titleRes),
//                canNavigateBack = true,
//                navigateUp = onNavigateUp
//            )
//        },
//        modifier = modifier
//    ) { innerPadding ->
//        TaskEntryBody(
//            onItemValueChange = { },
//            onSaveClick = {
//            },
//            modifier = Modifier
//                .padding(
//                    start = innerPadding.calculateStartPadding(LocalLayoutDirection.current),
//                    end = innerPadding.calculateEndPadding(LocalLayoutDirection.current),
//                    top = innerPadding.calculateTopPadding()
//                )
//                .verticalScroll(rememberScrollState())
//        )
//    }
//}
