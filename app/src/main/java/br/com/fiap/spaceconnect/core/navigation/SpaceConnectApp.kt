package br.com.fiap.spaceconnect.core.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.com.fiap.spaceconnect.SpaceConnectViewModel
import br.com.fiap.spaceconnect.core.components.SpaceBackground
import br.com.fiap.spaceconnect.feature.booking.BookingConfirmationScreen
import br.com.fiap.spaceconnect.feature.booking.BookingScreen
import br.com.fiap.spaceconnect.feature.catalog.CatalogScreen
import br.com.fiap.spaceconnect.feature.detail.ExperienceDetailScreen
import br.com.fiap.spaceconnect.feature.home.HomeScreen
import br.com.fiap.spaceconnect.feature.operator.OperatorCreateExperienceScreen
import br.com.fiap.spaceconnect.feature.profile.ProfileScreen

@Composable
fun SpaceConnectApp(viewModel: SpaceConnectViewModel = viewModel()) {
    val navController = rememberNavController()
    val state by viewModel.state.collectAsStateWithLifecycle()

    SpaceBackground {
        NavHost(
            navController = navController,
            startDestination = Routes.Home,
            enterTransition = {
                slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(420))
            },
            exitTransition = {
                slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(420))
            },
            popEnterTransition = {
                slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(420))
            },
            popExitTransition = {
                slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(420))
            }
        ) {
            composable(Routes.Home) {
                HomeScreen(
                    state = state,
                    onOpenCatalog = { navController.navigate(Routes.Catalog) },
                    onOpenProfile = { navController.navigate(Routes.Profile) },
                    onOpenOperator = { navController.navigate(Routes.Operator) },
                    onOpenExperience = { navController.navigate("${Routes.Detail}/$it") },
                    onFavorite = viewModel::toggleFavorite
                )
            }
            composable(Routes.Catalog) {
                CatalogScreen(
                    state = state,
                    onBack = navController::popBackStack,
                    onSearch = viewModel::setSearch,
                    onTypeSelected = viewModel::selectType,
                    onMaxPrice = viewModel::setMaxPrice,
                    onOpenExperience = { navController.navigate("${Routes.Detail}/$it") },
                    onFavorite = viewModel::toggleFavorite
                )
            }
            composable(
                route = "${Routes.Detail}/{experienceId}",
                arguments = listOf(navArgument("experienceId") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("experienceId").orEmpty()
                ExperienceDetailScreen(
                    experience = state.experiences.firstOrNull { it.id == id },
                    favorite = state.favorites.contains(id),
                    onBack = navController::popBackStack,
                    onFavorite = { viewModel.toggleFavorite(id) },
                    onBook = { navController.navigate("${Routes.Booking}/$id") }
                )
            }
            composable(
                route = "${Routes.Booking}/{experienceId}",
                arguments = listOf(navArgument("experienceId") { type = NavType.StringType })
            ) { entry ->
                val id = entry.arguments?.getString("experienceId").orEmpty()
                BookingScreen(
                    experience = state.experiences.firstOrNull { it.id == id },
                    onBack = navController::popBackStack,
                    onConfirm = { name, date ->
                        val bookingId = viewModel.createBooking(id, name, date)
                        navController.navigate("${Routes.Confirmation}/$bookingId") {
                            popUpTo("${Routes.Detail}/$id")
                        }
                    }
                )
            }
            composable(
                route = "${Routes.Confirmation}/{bookingId}",
                arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
            ) { entry ->
                val bookingId = entry.arguments?.getString("bookingId").orEmpty()
                BookingConfirmationScreen(
                    booking = state.bookings.firstOrNull { it.id == bookingId },
                    experienceProvider = { id -> state.experiences.firstOrNull { it.id == id } },
                    onHome = {
                        navController.navigate(Routes.Home) {
                            popUpTo(Routes.Home) { inclusive = true }
                        }
                    },
                    onProfile = {
                        navController.navigate(Routes.Profile) {
                            popUpTo(Routes.Home)
                        }
                    }
                )
            }
            composable(Routes.Profile) {
                ProfileScreen(
                    state = state,
                    onBack = navController::popBackStack,
                    onOpenExperience = { navController.navigate("${Routes.Detail}/$it") }
                )
            }
            composable(Routes.Operator) {
                OperatorCreateExperienceScreen(
                    onBack = navController::popBackStack,
                    onCreate = { title, operator, type, description, price, duration ->
                        val id = viewModel.createExperience(title, operator, type, description, price, duration)
                        navController.navigate("${Routes.Detail}/$id")
                    }
                )
            }
        }
    }
}
