package com.example.blackhawkdown

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.blackhawkdown.ui.theme.BlackHawkDownTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BlackHawkDownTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GameInfoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun GameInfoScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 이미지 (res/drawable 폴더에 blackhawkdown.jpg 추가)
        Image(
            painter = painterResource(id = R.drawable.blackhawkdown),
            contentDescription = "Delta Force: Black Hawk Down 이미지",
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Delta Force: Black Hawk Down",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "개발사: NovaLogic\n출시일: 2003년 3월 23일\n플랫폼: PC, PS2, Xbox",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = """
델타 포스: 블랙호크 다운은 1993년 소말리아 모가디슈에서 벌어진 실제 사건을 바탕으로 한 
1인칭 전술 슈팅 게임입니다. 플레이어는 미국 특수부대 '델타 포스'의 일원으로 작전에 참가하여 
도시 전투, 인질 구출, 차량 호위 등 다양한 임무를 수행하게 됩니다.

현실적인 전투 환경, 몰입감 있는 그래픽, 그리고 팀 전술 중심의 플레이로 
밀리터리 FPS 장르에서 큰 인기를 얻었습니다.
""".trimIndent(),
            fontSize = 16.sp,
            lineHeight = 24.sp,
            textAlign = TextAlign.Start
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GameInfoPreview() {
    BlackHawkDownTheme {
        GameInfoScreen()
    }
}
