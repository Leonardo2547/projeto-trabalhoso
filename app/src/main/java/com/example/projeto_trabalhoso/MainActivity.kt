package com.example.projeto_trabalhoso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.projeto_trabalhoso.ui.CadastroScreen
import com.example.projeto_trabalhoso.ui.theme.ProjetotrabalhosoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetotrabalhosoTheme {
                CadastroScreen()
            }
        }
    }
}