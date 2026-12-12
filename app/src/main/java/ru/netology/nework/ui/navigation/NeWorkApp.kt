package ru.netology.nework.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.netology.nework.ui.auth.AuthViewModel
import ru.netology.nework.ui.auth.SignInRoute
import ru.netology.nework.ui.auth.SignUpRoute
import ru.netology.nework.ui.components.NeWorkTopAppBar
import ru.netology.nework.ui.events.EventDetailsRoute
import ru.netology.nework.ui.events.EventEditRoute
import ru.netology.nework.ui.events.EventListRoute
import ru.netology.nework.ui.jobs.JobEditRoute
import ru.netology.nework.ui.posts.PostDetailsRoute
import ru.netology.nework.ui.posts.PostEditRoute
import ru.netology.nework.ui.posts.PostListRoute
import ru.netology.nework.ui.profile.ProfileRoute
import ru.netology.nework.ui.users.UserDetailsRoute
import ru.netology.nework.ui.users.UserListRoute

@Composable
fun NeWorkApp(
    authViewModel: AuthViewModel = hiltViewModel(),
) {
    val navController = rememberNavController()

    val authToken by
    authViewModel.authToken.collectAsStateWithLifecycle()

    val isAuthenticated = authToken != null

    val destinations = listOf(
        MainDestination.Posts,
        MainDestination.Events,
        MainDestination.Users,
    )

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentDestination = backStackEntry?.destination

    val showMainBars = destinations.any { destination ->
        currentDestination
            ?.hierarchy
            ?.any { navDestination ->
                navDestination.route == destination.route
            } == true
    }

    Scaffold(
        topBar = {
            if (showMainBars) {
                NeWorkTopAppBar(
                    isAuthenticated = isAuthenticated,
                    onProfileClick = {
                        if (isAuthenticated) {
                            navController.navigate(
                                ProfileDestination.Route,
                            )
                        } else {
                            navController.navigate(
                                AuthDestination.SignIn.route,
                            )
                        }
                    },
                    onSignOutClick = {
                        authViewModel.signOut()
                    },
                )
            }
        },
        bottomBar = {
            if (showMainBars) {
                NavigationBar {
                    destinations.forEach { destination ->
                        val selected = currentDestination
                            ?.hierarchy
                            ?.any { navDestination ->
                                navDestination.route ==
                                        destination.route
                            } == true

                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(
                                    destination.route,
                                ) {
                                    popUpTo(
                                        navController.graph
                                            .findStartDestination()
                                            .id,
                                    ) {
                                        saveState = true
                                    }

                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = destination.icon,
                                    contentDescription =
                                        stringResource(
                                            destination.labelRes,
                                        ),
                                )
                            },
                            label = {
                                Text(
                                    text = stringResource(
                                        destination.labelRes,
                                    ),
                                )
                            },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MainDestination.Posts.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            // Список публикаций
            composable(
                route = MainDestination.Posts.route,
            ) {
                PostListRoute(
                    onPostClick = { postId ->
                        navController.navigate(
                            PostDestination.detailsRoute(
                                postId,
                            ),
                        )
                    },
                    onAddClick = {
                        if (isAuthenticated) {
                            navController.navigate(
                                PostDestination.editorRoute(),
                            )
                        } else {
                            navController.navigate(
                                AuthDestination.SignIn.route,
                            )
                        }
                    },
                    onEditClick = { postId ->
                        navController.navigate(
                            PostDestination.editorRoute(
                                postId,
                            ),
                        )
                    },
                )
            }

            // Список событий
            composable(
                route = MainDestination.Events.route,
            ) {
                EventListRoute(
                    onEventClick = { eventId ->
                        navController.navigate(
                            EventDestination.detailsRoute(
                                eventId,
                            ),
                        )
                    },
                    onAddClick = {
                        if (isAuthenticated) {
                            navController.navigate(
                                EventDestination.editorRoute(),
                            )
                        } else {
                            navController.navigate(
                                AuthDestination.SignIn.route,
                            )
                        }
                    },
                    onEditClick = { eventId ->
                        navController.navigate(
                            EventDestination.editorRoute(
                                eventId,
                            ),
                        )
                    },
                )
            }

            // Список пользователей
            composable(
                route = MainDestination.Users.route,
            ) {
                UserListRoute(
                    onUserClick = { userId ->
                        navController.navigate(
                            UserDestination.detailsRoute(
                                userId,
                            ),
                        )
                    },
                )
            }

            // Собственный профиль
            composable(
                route = ProfileDestination.Route,
            ) { profileBackStackEntry ->
                val userId = authToken?.id ?: 0L

                val jobsChanged by profileBackStackEntry
                    .savedStateHandle
                    .getStateFlow(
                        JobDestination.JobsChangedResult,
                        false,
                    )
                    .collectAsStateWithLifecycle()

                ProfileRoute(
                    userId = userId,
                    refreshJobs = jobsChanged,
                    onJobsRefreshed = {
                        profileBackStackEntry
                            .savedStateHandle[
                            JobDestination.JobsChangedResult
                        ] = false
                    },
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onAddJobClick = {
                        navController.navigate(
                            JobDestination.editorRoute(),
                        )
                    },
                    onEditJobClick = { jobId ->
                        navController.navigate(
                            JobDestination.editorRoute(jobId),
                        )
                    },
                )

            }

            // Просмотр публикации
            composable(
                route = PostDestination.DetailsRoute,
                arguments = listOf(
                    navArgument(
                        PostDestination.PostIdArg,
                    ) {
                        type = NavType.LongType
                    },
                ),
            ) { currentBackStackEntry ->
                val postId = currentBackStackEntry.arguments
                    ?.getLong(
                        PostDestination.PostIdArg,
                    )
                    ?: 0L

                PostDetailsRoute(
                    postId = postId,
                    onBackClick = {
                        navController.popBackStack()
                    },
                )
            }

            // Создание или редактирование публикации
            composable(
                route = PostDestination.EditorRoute,
                arguments = listOf(
                    navArgument(
                        PostDestination.PostIdArg,
                    ) {
                        type = NavType.LongType
                    },
                ),
            ) { currentBackStackEntry ->
                val postId = currentBackStackEntry.arguments
                    ?.getLong(
                        PostDestination.PostIdArg,
                    )
                    ?: 0L

                PostEditRoute(
                    postId = postId,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onPostSaved = {
                        navController.popBackStack()
                    },
                )
            }

            // Просмотр события
            composable(
                route = EventDestination.DetailsRoute,
                arguments = listOf(
                    navArgument(
                        EventDestination.EventIdArg,
                    ) {
                        type = NavType.LongType
                    },
                ),
            ) { currentBackStackEntry ->
                val eventId = currentBackStackEntry.arguments
                    ?.getLong(
                        EventDestination.EventIdArg,
                    )
                    ?: 0L

                EventDetailsRoute(
                    eventId = eventId,
                    onBackClick = {
                        navController.popBackStack()
                    },
                )
            }

            // Создание или редактирование события
            composable(
                route = EventDestination.EditorRoute,
                arguments = listOf(
                    navArgument(
                        EventDestination.EventIdArg,
                    ) {
                        type = NavType.LongType
                    },
                ),
            ) { currentBackStackEntry ->
                val eventId = currentBackStackEntry.arguments
                    ?.getLong(
                        EventDestination.EventIdArg,
                    )
                    ?: 0L

                EventEditRoute(
                    eventId = eventId,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onEventSaved = {
                        navController.popBackStack()
                    },
                )
            }

            // Создание или редактирование места работы
            composable(
                route = JobDestination.EditorRoute,
                arguments = listOf(
                    navArgument(
                        JobDestination.JobIdArg,
                    ) {
                        type = NavType.LongType
                    },
                ),
            ) { currentBackStackEntry ->
                val jobId = currentBackStackEntry.arguments
                    ?.getLong(
                        JobDestination.JobIdArg,
                    )
                    ?: 0L

                JobEditRoute(
                    jobId = jobId,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onSaved = {
                        navController
                            .previousBackStackEntry
                            ?.savedStateHandle
                            ?.set(
                                JobDestination.JobsChangedResult,
                                true,
                            )

                        navController.popBackStack()
                    },
                )
            }

            // Страница выбранного пользователя
            composable(
                route = UserDestination.DetailsRoute,
                arguments = listOf(
                    navArgument(
                        UserDestination.UserIdArg,
                    ) {
                        type = NavType.LongType
                    },
                ),
            ) { currentBackStackEntry ->
                val userId = currentBackStackEntry.arguments
                    ?.getLong(
                        UserDestination.UserIdArg,
                    )
                    ?: 0L

                UserDetailsRoute(
                    userId = userId,
                    onBackClick = {
                        navController.popBackStack()
                    },
                )
            }

            // Вход
            composable(
                route = AuthDestination.SignIn.route,
            ) {
                SignInRoute(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onSignUpClick = {
                        navController.navigate(
                            AuthDestination.SignUp.route,
                        )
                    },
                    onSignInSuccess = {
                        navController.navigate(
                            MainDestination.Posts.route,
                        ) {
                            popUpTo(
                                AuthDestination.SignIn.route,
                            ) {
                                inclusive = true
                            }

                            launchSingleTop = true
                        }
                    },
                )
            }

            // Регистрация
            composable(
                route = AuthDestination.SignUp.route,
            ) {
                SignUpRoute(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onSignUpSuccess = {
                        navController.navigate(
                            MainDestination.Posts.route,
                        ) {
                            popUpTo(
                                AuthDestination.SignIn.route,
                            ) {
                                inclusive = true
                            }

                            launchSingleTop = true
                        }
                    },
                )
            }
        }
    }
}