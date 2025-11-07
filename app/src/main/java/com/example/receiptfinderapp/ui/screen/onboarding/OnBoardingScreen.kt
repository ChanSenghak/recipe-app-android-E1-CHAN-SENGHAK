package com.example.receiptfinderapp.ui.screen.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.navigation.NavHostController
import com.example.receiptfinderapp.navigation.AppNavigation
import com.example.receiptfinderapp.x_component.XPadding
import com.example.receiptfinderapp.ui.theme.eventPrimary
import com.example.receiptfinderapp.utils.fakeOnBoarding
import com.example.receiptfinderapp.x_component.XIcon
import com.example.receiptfinderapp.x_component.XText
import kotlinx.coroutines.launch
import kotlin.math.abs

@Composable
fun OnBoardingScreen(navHostController: NavHostController) {
    val selectedPager by rememberSaveable {
        mutableIntStateOf(0)
    }
    val scope = rememberCoroutineScope()

    val pagerState = rememberPagerState { fakeOnBoarding.size }
    Box(
        contentAlignment = Alignment.BottomCenter
    ) {
        OnBoardingPager(pagerState)
        Box(
            modifier = Modifier
                .navigationBarsPadding()
                .padding(horizontal = XPadding.extraLarge, vertical = XPadding.extraLarge)
                .clip(shape = RoundedCornerShape(10.dp))
                .background(eventPrimary)
                .clickable {
                    scope.launch {
                        val nextPage = if (pagerState.currentPage < fakeOnBoarding.lastIndex) {
                            pagerState.currentPage + 1
                        } else 0
                        pagerState.animateScrollToPage(nextPage)
                        if (pagerState.currentPage == fakeOnBoarding.lastIndex) {
                            navHostController.navigate(
                                AppNavigation.Dashboard
                            )
                            return@launch
                        }
                    }
                }
                .padding(vertical = XPadding.extraLarge)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            XText(
                if (pagerState.currentPage == fakeOnBoarding.lastIndex) "Login " else "Next",
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }
    }
}

@Composable
fun OnBoardingPager(pagerState: PagerState) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            HorizontalPager(state = pagerState) { page ->
                val data = fakeOnBoarding[page]
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .clip(shape = CircleShape)
                            .background(data.backgroundColor)
                            .padding(16.dp),
                    ) {
                        XIcon(
                            icon = data.icon,
                            modifier = Modifier
                                .size(50.dp),
                            tint = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = stringResource(data.title),
                        color = Color.Black,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = stringResource(data.description),
                        color = Color.LightGray,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // ✅ Dots indicator
            Row(
                modifier = Modifier
                    .padding(top = 32.dp)
                    .align(Alignment.CenterHorizontally),
                horizontalArrangement = Arrangement.Center,
            ) {
                repeat(fakeOnBoarding.size) { index ->
                    val dotOffset =
                        remember(pagerState.currentPage, pagerState.currentPageOffsetFraction) {
                            (pagerState.currentPage - index) + pagerState.currentPageOffsetFraction
                        }

                    val dynamicPadding = lerp(
                        start = 2.dp,
                        stop = 10.dp,
                        fraction = (1f - abs(dotOffset)).coerceIn(0f, 2f)
                    )
                    Box(
                        modifier = Modifier
                            .padding(2.dp)
                            .clip(CircleShape)
                            .background(
                                if (index == pagerState.currentPage)
                                    eventPrimary else Color.LightGray
                            )
                            .padding(horizontal = dynamicPadding)
                            .size(8.dp)
                    )
                }
            }
        }
    }
}
