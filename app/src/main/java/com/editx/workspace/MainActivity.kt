package com.editx.workspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { EditXTheme { EditXNavHost() } }
    }
}

// ---------- Colors and theme ----------

object EditXColors {
    val Black = Color(0xFF08080A)
    val Charcoal = Color(0xFF0E0E10)
    val Surface = Color(0xFF17171B)
    val SurfaceHigh = Color(0xFF212127)
    val Outline = Color(0xFF34343C)
    val Gold = Color(0xFFD4AF37)
    val GoldBright = Color(0xFFF5C518)
    val GoldDeep = Color(0xFF9C7A12)
    val TextPrimary = Color(0xFFF2F0E8)
    val TextSecondary = Color(0xFF9A9AA3)
    val GoldGradient = Brush.linearGradient(listOf(GoldDeep, Gold, GoldBright))
}

private val EditXScheme = darkColorScheme(
    primary = EditXColors.Gold,
    onPrimary = EditXColors.Black,
    secondary = EditXColors.GoldBright,
    onSecondary = EditXColors.Black,
    background = EditXColors.Charcoal,
    onBackground = EditXColors.TextPrimary,
    surface = EditXColors.Surface,
    onSurface = EditXColors.TextPrimary,
    surfaceVariant = EditXColors.SurfaceHigh,
    onSurfaceVariant = EditXColors.TextSecondary,
    outline = EditXColors.Outline
)

private val EditXTypography = Typography(
    headlineMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 26.sp),
    titleMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 16.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 14.sp),
    labelMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 12.sp, letterSpacing = 0.6.sp)
)

@Composable
fun EditXTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = EditXScheme, typography = EditXTypography, content = content)
}

// ---------- Logo ----------

@Composable
fun EditXLogo(modifier: Modifier = Modifier, tile: Dp = 44.dp) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(
            Modifier.size(tile)
                .background(EditXColors.GoldGradient, RoundedCornerShape(12.dp))
                .border(1.dp, EditXColors.GoldBright.copy(alpha = 0.6f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("X", style = TextStyle(fontSize = (tile.value * 0.55f).sp, fontWeight = FontWeight.Black, color = EditXColors.Black))
        }
        Column {
            Text(
                "EDIT X WORKSPACE",
                style = MaterialTheme.typography.titleMedium.copy(letterSpacing = 2.sp),
                color = EditXColors.TextPrimary
            )
            Text("Create Beyond Limits.", style = MaterialTheme.typography.labelMedium, color = EditXColors.Gold)
        }
    }
}

// ---------- Effects catalog (names only, Phase 1) ----------

data class EffectCategory(val name: String, val effects: List<String>)

val effectCategories: List<EffectCategory> = listOf(
    EffectCategory("Light", listOf("Glow", "Soft Glow", "Light Streak", "Lens Flare", "Rays", "Light Rays",
        "Light Sweep", "Light Trail", "Bling", "Saber-style Glow")),
    EffectCategory("Blur", listOf("Gaussian Blur", "Motion Blur", "Directional Blur", "Radial Blur", "Bokeh",
        "Camera Lens Blur", "Sharpen", "Unsharp Mask")),
    EffectCategory("Color", listOf("CC Tools", "Brightness & Contrast", "Curves", "Exposure", "Hue/Saturation",
        "Colorama", "Tint", "Tritone", "Levels", "LUTs", "RGB Adjustment")),
    EffectCategory("Distort", listOf("Wave Warp", "Displacement Map", "Ripple", "Twirl", "Lens Distortion",
        "Chromatic Aberration", "Pixel Distortion")),
    EffectCategory("Glitch", listOf("RGB Split", "Digital Glitch", "VHS", "Scan Lines", "Noise", "RGB Shift")),
    EffectCategory("Stylize", listOf("Film Grain", "Pixelate", "Halftone", "Edge Detection", "Drop Shadow",
        "Inner Glow", "Outer Glow", "Border"))
)

// ---------- Navigation ----------

enum class Destination(val route: String, val label: String, val icon: ImageVector) {
    Home("home", "Home", Icons.Filled.Home),
    NewProject("new_project", "New Project", Icons.Filled.AddCircle),
    Recent("recent", "Recent Projects", Icons.Filled.History),
    Templates("templates", "Templates", Icons.Filled.Dashboard),
    Effects("effects", "Effects Library", Icons.Filled.AutoAwesome),
    AssetStore("asset_store", "Asset Store", Icons.Filled.Storefront),
    Settings("settings", "Settings", Icons.Filled.Settings)
}

@Composable
fun EditXNavHost() {
    val nav = rememberNavController()
    val back: () -> Unit = { nav.popBackStack() }
    val go: (Destination) -> Unit = { d -> nav.navigate(d.route) { launchSingleTop = true } }

    NavHost(navController = nav, startDestination = Destination.Home.route) {
        composable(Destination.Home.route) { HomeScreen(onNavigate = go) }
        composable(Destination.NewProject.route) {
            SectionPlaceholder(Destination.NewProject, "Project creation arrives in Phase 2 (timeline + project model).", back)
        }
        composable(Destination.Recent.route) {
            SectionPlaceholder(Destination.Recent, "Recent projects arrive in Phase 2 (project save/autosave).", back)
        }
        composable(Destination.Templates.route) {
            SectionPlaceholder(Destination.Templates, "Templates arrive after the timeline and project model exist.", back)
        }
        composable(Destination.Effects.route) { EffectsLibraryScreen(back) }
        composable(Destination.AssetStore.route) {
            SectionPlaceholder(Destination.AssetStore, "Asset Store arrives in Phase 8.", back)
        }
        composable(Destination.Settings.route) {
            SectionPlaceholder(Destination.Settings, "Settings arrive with Phases 3 and 8.", back)
        }
    }
}

// ---------- Home ----------

@Composable
fun HomeScreen(onNavigate: (Destination) -> Unit) {
    val sections = Destination.entries.filter { it != Destination.Home && it != Destination.NewProject }

    Column(
        Modifier.fillMaxSize().background(EditXColors.Charcoal).statusBarsPadding().padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(20.dp))
        EditXLogo()
        Spacer(Modifier.height(24.dp))

        Box(
            Modifier.fillMaxWidth().height(110.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(EditXColors.GoldGradient)
                .clickable { onNavigate(Destination.NewProject) }
                .padding(20.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Icon(Destination.NewProject.icon, null, tint = EditXColors.Black, modifier = Modifier.size(40.dp))
                Column {
                    Text("New Project", style = MaterialTheme.typography.headlineMedium, color = EditXColors.Black)
                    Text("Start a new edit", style = MaterialTheme.typography.bodyMedium, color = EditXColors.Black.copy(alpha = 0.7f))
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        Text("Workspace", style = MaterialTheme.typography.labelMedium, color = EditXColors.TextSecondary)
        Spacer(Modifier.height(10.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(sections) { d -> SectionCard(d) { onNavigate(d) } }
        }
    }
}

@Composable
private fun SectionCard(d: Destination, onClick: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().height(110.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(EditXColors.Surface)
            .border(1.dp, EditXColors.Outline, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(d.icon, null, tint = EditXColors.Gold, modifier = Modifier.size(28.dp))
        Text(d.label, style = MaterialTheme.typography.titleMedium, color = EditXColors.TextPrimary)
    }
}

// ---------- Other screens ----------

@Composable
private fun ScreenScaffold(title: String, onBack: () -> Unit, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxSize().background(EditXColors.Charcoal).statusBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = EditXColors.Gold)
            }
            Text(title, style = MaterialTheme.typography.titleMedium, color = EditXColors.TextPrimary)
        }
        content()
    }
}

@Composable
fun SectionPlaceholder(dest: Destination, note: String, onBack: () -> Unit) {
    ScreenScaffold(dest.label, onBack) {
        Box(Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(dest.icon, null, tint = EditXColors.Gold)
                Text("Not implemented yet", style = MaterialTheme.typography.titleMedium, color = EditXColors.TextPrimary)
                Text(note, style = MaterialTheme.typography.bodyMedium, color = EditXColors.TextSecondary)
            }
        }
    }
}

@Composable
fun EffectsLibraryScreen(onBack: () -> Unit) {
    var selected by remember { mutableIntStateOf(0) }
    val cats = effectCategories

    ScreenScaffold("Effects Library", onBack) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(cats.size) { i ->
                val on = i == selected
                Text(
                    cats[i].name,
                    color = if (on) EditXColors.Black else EditXColors.TextPrimary,
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (on) EditXColors.Gold else EditXColors.Surface)
                        .clickable { selected = i }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(cats[selected].effects) { name ->
                Row(
                    Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(EditXColors.Surface)
                        .border(1.dp, EditXColors.Outline, RoundedCornerShape(12.dp))
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(name, color = EditXColors.TextPrimary, style = MaterialTheme.typography.bodyMedium)
                    Text("Planned", color = EditXColors.TextSecondary, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
