package com.chatty.chatapp

// Standard Android imports for Activity and Bundle
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
// Compose UI imports for layout and modifiers
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
// Local project imports for Navigation and Theme
import com.chatty.chatapp.ui.TodoNavGraph
import com.chatty.chatapp.ui.theme.ChatAppTheme

/**
 * The main entry point of the application.
 * ComponentActivity is the base class for activities that use Jetpack Compose.
 */
class MainActivity : ComponentActivity() {
    
    // onCreate is called when the activity is first created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enables edge-to-edge display, allowing content to flow under system bars
        enableEdgeToEdge()
        
        // setContent defines the activity's layout using Composable functions
        setContent {
            // ChatAppTheme applies the app's custom Material 3 color scheme and typography
            ChatAppTheme {
                // Scaffold provides a high-level layout structure (e.g., for TopBars, BottomBars)
                // fillMaxSize makes the Scaffold occupy the entire screen
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // TodoNavGraph handles the navigation between different screens
                    // padding(innerPadding) ensures content isn't obscured by system bars or Scaffold components
                    TodoNavGraph(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

