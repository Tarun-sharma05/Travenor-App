package com.travenor.admin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.travenor.admin.presentation.navigation.AdminNavGraph
import com.travenor.admin.ui.theme.TravenorAdminTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TravenorAdminTheme {
                // Surface or Box
                AdminNavGraph()
            }
        }
    }
}