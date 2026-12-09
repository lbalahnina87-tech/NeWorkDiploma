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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import ru.netology.nework.ui.auth.AuthViewModel
import ru.netology.nework.ui.auth.SignInRoute
import ru.netology.nework.ui.auth.SignUpRoute
import ru.netology.nework.ui.components.NeWorkTopAppBar
import ru.netology.nework.ui.events.EventListRoute
import ru.netology.nework.ui.posts.PostEditRoute
import ru.netology.nework.ui.posts.PostListRoute
import ru.netology.nework.ui.users.UserListRoute
import androidx.navigation.NavType
import androidx.navigation.navArgument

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
                        navController.navigate(
                            AuthDestination.SignIn.route,
                        )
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
            composable(MainDestination.Posts.route) {
                PostListRoute(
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
                            PostDestination.editorRoute(postId),
                        )
                    },
                )
            }

            composable(MainDestination.Events.route) {
                EventListRoute()
            }

            composable(MainDestination.Users.route) {
                UserListRoute()
            }

            composable(
                route = PostDestination.EditorRoute,
                arguments = listOf(
                    navArgument(PostDestination.PostIdArg) {
                        type = NavType.LongType
                    },
                ),
            ) { backStackEntry ->
                val postId = backStackEntry.arguments
                    ?.getLong(PostDestination.PostIdArg)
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

            composable(AuthDestination.SignIn.route) {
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

            composable(AuthDestination.SignUp.route) {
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
