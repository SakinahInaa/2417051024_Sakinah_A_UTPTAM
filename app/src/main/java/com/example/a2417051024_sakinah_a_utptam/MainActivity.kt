package com.example.a2417051024_sakinah_a_utptam

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.a2417051024_sakinah_a_utptam.model.Story
import com.example.a2417051024_sakinah_a_utptam.model.StorySource.dummyStory
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(color = Color(0xFF121212)) {
                    AppNavigasi()
                }
            }
        }
    }
}

@Composable
fun AppNavigasi() {
    val navHost = rememberNavController()
    NavHost(navController = navHost, startDestination = "home") {
        composable("home") { HalamanUtama(navHost) }
        composable("profile") { HalamanProfil(navHost) }

        composable("loading/{n}/{d}/{i}") { backStack ->
            val n = backStack.arguments?.getString("n") ?: ""
            val d = backStack.arguments?.getString("d") ?: ""
            val i = backStack.arguments?.getString("i")?.toInt() ?: 0

            LaunchedEffect(Unit) {
                delay(1200) // pura-pura loading
                navHost.navigate("detail/$n/$d/$i") {
                    popUpTo("loading/{n}/{d}/{i}") { inclusive = true }
                }
            }
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color.Red)
            }
        }

        composable(
            "detail/{n}/{d}/{i}",
            arguments = listOf(
                navArgument("n") { type = NavType.StringType },
                navArgument("d") { type = NavType.StringType },
                navArgument("i") { type = NavType.IntType }
            )
        ) { b ->
            val n = b.arguments?.getString("n") ?: ""
            val d = Uri.decode(b.arguments?.getString("d") ?: "")
            val i = b.arguments?.getInt("i") ?: 0
            HalamanDetail(n, d, i, navHost)
        }
    }
}

@Composable
fun HalamanUtama(nav: NavHostController) {
    Scaffold(containerColor = Color(0xFF121212)) { p ->
        Column(Modifier.padding(p).padding(15.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("StoryPedia✨", color = Color.White, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                IconButton(onClick = { nav.navigate("profile") }) {
                    Icon(Icons.Default.Person, null, tint = Color.White)
                }
            }
            Spacer(Modifier.height(15.dp))
            LazyColumn {
                items(dummyStory) { s ->
                    Card(
                        Modifier.fillMaxWidth().height(140.dp).clickable {
                            val enc = Uri.encode(s.deskripsiPanjang)
                            nav.navigate("loading/${s.nama}/$enc/${s.imageRes}")
                        },
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))
                    ) {
                        Row {
                            Image(
                                painterResource(s.imageRes), null,
                                Modifier.fillMaxHeight().width(100.dp).clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Column(Modifier.padding(12.dp)) {
                                Text(s.nama, color = Color.White, fontWeight = FontWeight.Bold)
                                Text(s.deskripsi, color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                                Spacer(Modifier.weight(1f))
                                Text("Read More >", color = Color.Red, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
fun HalamanProfil(nav: NavHostController) {
    Column(Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) }
            Text("Profil Saya")
        }
        Spacer(Modifier.height(30.dp))
        Box(Modifier.size(100.dp).clip(CircleShape).background(Color.Gray)) {
            Icon(Icons.Default.Person, null, Modifier.fillMaxSize())
        }
        Spacer(Modifier.height(10.dp))
        Text("Rizka Sakinah", fontWeight = FontWeight.Bold)
        Text("rizka@student.univ.ac.id")
        Spacer(Modifier.height(20.dp))
        Button(onClick = { nav.popBackStack() }, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
            Text("Keluar")
        }
    }
}

@Composable
fun HalamanDetail(nama: String, desc: String, img: Int, nav: NavHostController) {
    Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        IconButton(onClick = { nav.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) }
        Image(painterResource(img), null, Modifier.fillMaxWidth().height(250.dp).clip(RoundedCornerShape(10.dp)), contentScale = ContentScale.Crop)
        Spacer(Modifier.height(15.dp))
        Text(nama, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text(desc)
    }
}