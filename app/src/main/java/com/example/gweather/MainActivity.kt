package com.example.gweather

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gweather.data.local.UserDataStore
import com.example.gweather.data.remote.RetrofitClient
import com.example.gweather.data.repository.WeatherRepository
import com.example.gweather.ui.auth.AuthViewModel
import com.example.gweather.ui.auth.AuthViewModelFactory
import com.example.gweather.ui.auth.LoginScreen
import com.example.gweather.ui.auth.RegistrationScreen
import com.example.gweather.ui.dashboard.DashboardScreen
import com.example.gweather.ui.dashboard.DashboardViewModel
import com.example.gweather.ui.dashboard.DashboardViewModelFactory
import com.example.gweather.ui.navigation.Dashboard
import com.example.gweather.ui.navigation.Login
import com.example.gweather.ui.navigation.Register
import com.example.gweather.ui.theme.GWeatherTheme
import com.google.android.gms.location.LocationServices

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GWeatherTheme {
                GWeatherApp()
            }
        }
    }
}

@SuppressLint("MissingPermission")
@Composable
fun GWeatherApp() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val userDataStore = UserDataStore(context)
    val authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory(userDataStore))
    
    // Dashboard ViewModel Setup
    val weatherRepository = remember { WeatherRepository(RetrofitClient.weatherApi) }
    val dashboardViewModel: DashboardViewModel =
        viewModel(factory = DashboardViewModelFactory(weatherRepository, userDataStore))

    val lifecycleOwner = LocalLifecycleOwner.current

    val updateWeather = {
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    dashboardViewModel.fetchWeatherByLocation(it.latitude, it.longitude)
                }
            }
        }
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                updateWeather()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            updateWeather()
        }
    }

    LaunchedEffect(Unit) {
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
        }
    }

    val gradientBackground = Brush.linearGradient(
        colors = listOf(
            Color(0xFFF8F9FA),
            Color(0xFF47B2EE),
            Color(0xFF75DADC),
            Color(0xFF75DADC),
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBackground)
    ) {
        NavHost(
            navController = navController,
            startDestination = Login,
            enterTransition = { slideInHorizontally { it } + fadeIn() },
            exitTransition = { slideOutHorizontally { -it } + fadeOut() },
            popEnterTransition = { slideInHorizontally { -it } + fadeIn() },
            popExitTransition = { slideOutHorizontally { it } + fadeOut() }
        ) {
            composable<Login> {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Transparent
                ) { innerPadding ->
                    LoginScreen(
                        viewModel = authViewModel,
                        onLoginSuccess = {
                            navController.navigate(Dashboard) {
                                popUpTo(Login) { inclusive = true }
                            }
                        },
                        onRegisterClick = {
                            navController.navigate(Register)
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
            composable<Register> {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Transparent
                ) { innerPadding ->
                    RegistrationScreen(
                        viewModel = authViewModel,
                        onRegistrationSuccess = {
                            navController.navigateUp()
                        },
                        onBackToLoginClick = {
                            navController.navigateUp()
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
            composable<Dashboard> {
                DashboardScreen(
                    viewModel = dashboardViewModel,
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Login) {
                            popUpTo(Dashboard) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
