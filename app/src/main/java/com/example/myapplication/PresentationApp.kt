package com.example.myapplication

import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ProgressBar
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.myapplication.views.Step2CircleView
import com.example.myapplication.views.Step3StaticArcView
import com.example.myapplication.views.Step4AnimatedView
import com.example.myapplication.views.Step5FinalView

private data class SlideData(
    val badge: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val hasButton: Boolean = false,
    val buttonText: String = ""
)

private val slides = listOf(
    SlideData(
        badge = "PROBLEM",
        title = "Domyślny ProgressBar",
        subtitle = "Wbudowany komponent Androida",
        description = "Wbudowany ProgressBar jest prosty w użyciu, ale oferuje bardzo ograniczone możliwości personalizacji. " +
                "Nie możemy zmienić koloru, kształtu ani stylu bez obejść. Potrzebujemy czegoś lepszego!"
    ),
    SlideData(
        badge = "KROK 1",
        title = "Podstawy – szary okrąg",
        subtitle = "extends View  •  Canvas  •  Paint",
        description = "Dziedziczymy po klasie View i nadpisujemy onDraw(canvas).\n" +
                "Paint = 'pędzel' (kolor, styl, grubość)\n" +
                "Canvas = 'płótno' (metody rysowania)\n" +
                "canvas.drawCircle() → rysujemy okrąg!"
    ),
    SlideData(
        badge = "KROK 2",
        title = "Statyczny łuk",
        subtitle = "canvas.drawArc()  •  startAngle = -90°",
        description = "drawArc(rect, startAngle, sweepAngle, useCenter, paint)\n\n" +
                "startAngle = -90° → start od góry (godzina 12:00)\n" +
                "sweepAngle = 270° → 75% okręgu\n" +
                "strokeCap = ROUND → zaokrąglone końce"
    ),
    SlideData(
        badge = "KROK 3",
        title = "Animacja – ValueAnimator",
        subtitle = "LinearInterpolator  •  invalidate()",
        description = "ValueAnimator zmienia sweepAngle od 0° do 270° w 2 sekundy.\n\n" +
                "Każda klatka: nowa wartość → invalidate() → onDraw() → ekran!\n" +
                "LinearInterpolator = stała prędkość (jeszcze bez efektu naturalności)",
        hasButton = true,
        buttonText = "▶  Uruchom animację"
    ),
    SlideData(
        badge = "KROK 4 – FINAŁ",
        title = "Gotowy komponent",
        subtitle = "DecelerateInterpolator  •  tekst w środku",
        description = "DecelerateInterpolator → animacja zwalnia na końcu (naturalny efekt).\n" +
                "strokeCap = ROUND → zaokrąglone końce łuku.\n" +
                "canvas.drawText() → procenty wyświetlane w środku okręgu.",
        hasButton = true,
        buttonText = "▶  Pokaż wynik"
    )
)

@Composable
fun PresentationApp() {
    val pagerState = rememberPagerState(pageCount = { slides.size })

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4FF))
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            SlideScreen(page = page)
        }

        // Wskaźnik kroków (kropki) na dole
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "← przesuń →",
                fontSize = 11.sp,
                color = Color(0xFFAAAAAA)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(slides.size) { index ->
                    val isActive = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 12.dp else 8.dp)
                            .background(
                                color = if (isActive) Color(0xFF3D5AFE) else Color(0xFFBBBBBB),
                                shape = CircleShape
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun SlideScreen(page: Int) {
    val slide = slides[page]
    var step4View by remember { mutableStateOf<Step4AnimatedView?>(null) }
    var step5View by remember { mutableStateOf<Step5FinalView?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .padding(top = 56.dp, bottom = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Badge z numerem kroku
        Box(
            modifier = Modifier
                .background(Color(0xFFE8EAF6), shape = RoundedCornerShape(20.dp))
                .padding(horizontal = 14.dp, vertical = 4.dp)
        ) {
            Text(
                text = slide.badge,
                fontSize = 11.sp,
                color = Color(0xFF3D5AFE),
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = slide.title,
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF1A237E),
            textAlign = TextAlign.Center
        )

        Text(
            text = slide.subtitle,
            fontSize = 13.sp,
            color = Color(0xFF5C6BC0),
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Białe pole z komponentem
        Card(
            modifier = Modifier.size(260.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when (page) {
                    0 -> DefaultProgressBarContent()
                    1 -> AndroidView(
                        factory = { ctx -> Step2CircleView(ctx) },
                        modifier = Modifier.size(210.dp)
                    )
                    2 -> AndroidView(
                        factory = { ctx -> Step3StaticArcView(ctx) },
                        modifier = Modifier.size(210.dp)
                    )
                    3 -> AndroidView(
                        factory = { ctx ->
                            Step4AnimatedView(ctx).also { step4View = it }
                        },
                        modifier = Modifier.size(210.dp)
                    )
                    4 -> AndroidView(
                        factory = { ctx ->
                            Step5FinalView(ctx).also { step5View = it }
                        },
                        modifier = Modifier.size(210.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Opis techniczny
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8EAF6)),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Text(
                text = slide.description,
                modifier = Modifier.padding(16.dp),
                fontSize = 13.sp,
                color = Color(0xFF3949AB),
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )
        }

        if (slide.hasButton) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    when (page) {
                        3 -> step4View?.startAnimation()
                        4 -> step5View?.startAnimation()
                    }
                },
                shape = RoundedCornerShape(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3D5AFE))
            ) {
                Text(
                    text = slide.buttonText,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun DefaultProgressBarContent() {
    AndroidView(
        factory = { ctx ->
            LinearLayout(ctx).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(48, 48, 48, 48)

                val label1 = android.widget.TextView(ctx).apply {
                    text = "Poziomy:"
                    textSize = 12f
                    setTextColor(android.graphics.Color.GRAY)
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply { bottomMargin = 8 }
                }

                val hBar = ProgressBar(
                    ctx, null,
                    android.R.attr.progressBarStyleHorizontal
                ).apply {
                    isIndeterminate = true
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply { bottomMargin = 40 }
                }

                val label2 = android.widget.TextView(ctx).apply {
                    text = "Kołowy:"
                    textSize = 12f
                    setTextColor(android.graphics.Color.GRAY)
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        bottomMargin = 8
                        gravity = Gravity.CENTER_HORIZONTAL
                    }
                }

                val circBar = ProgressBar(ctx).apply {
                    isIndeterminate = true
                    layoutParams = LinearLayout.LayoutParams(120, 120).apply {
                        gravity = Gravity.CENTER_HORIZONTAL
                    }
                }

                addView(label1)
                addView(hBar)
                addView(label2)
                addView(circBar)
            }
        },
        modifier = Modifier.fillMaxSize()
    )
}
