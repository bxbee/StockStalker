package com.example.chatkro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.chatkro.ui.theme.ChatKroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChatKroTheme {
                StockScreen()
            }
        }
    }
}

@Composable
fun StockScreen() {
    var query by rememberSaveable { mutableStateOf("") }
    val stocks = searchStocks(query)

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.safeDrawingPadding().padding(16.dp)) {
            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineMedium)
            Text("Sample prices only • Offline demo", color = MaterialTheme.colorScheme.primary)

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Search by company or symbol") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
            )

            if (stocks.isEmpty()) {
                Text("No matching stocks")
            }

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(stocks) { stock ->
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stock.symbol, style = MaterialTheme.typography.titleMedium)
                            Text(stock.company, style = MaterialTheme.typography.bodyMedium)
                        }
                        Text("₹${stock.price}", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}
