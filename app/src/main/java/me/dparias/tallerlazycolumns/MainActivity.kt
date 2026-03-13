package me.dparias.tallerlazycolumns

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import me.dparias.tallerlazycolumns.ui.screens.FeedScreen
import me.dparias.tallerlazycolumns.ui.theme.TallerLazyColumnsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TallerLazyColumnsTheme {
                FeedScreen()
            }
        }
    }
}