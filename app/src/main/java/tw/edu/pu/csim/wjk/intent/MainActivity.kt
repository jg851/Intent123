package tw.edu.pu.csim.wjk.intent

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import tw.edu.pu.csim.wjk.intent.ui.theme.IntentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    // 取得 Compose 目前的 Context
    val context = LocalContext.current

    Column(modifier = modifier) {
        Text(text = "這是第一個 Activity 畫面！")

        Button(
            onClick = {
                // 建立顯式 Intent，明確指定目標為 DetailActivity
                val intent = Intent(context, DetailActivity::class.java)

                // 啟動 Activity
                context.startActivity(intent)
            }
        ) {
            Text("開啟 DetailActivity")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    IntentTheme {
        MainScreen()
    }
}