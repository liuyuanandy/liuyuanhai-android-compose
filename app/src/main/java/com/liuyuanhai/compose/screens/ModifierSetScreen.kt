package com.liuyuanhai.compose.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.paint
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.liuyuanhai.compose.R
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme
@Composable //可组合函数
fun ModifierSetScreen() {
    Column {//垂直排列元素
        Text(
            text = "设置背景 纯色-> .background(Color.Red)/",
            color = Color.Red
        )
        Row(modifier = Modifier.width(100.dp).height(20.dp).background(Color.Red)){

        }
        Text(
            text = "设置背景 圆角背景-> .background(Color.Red)/",
            color = Color.Red
        )
        Row(modifier = Modifier.width(100.dp).height(20.dp).background(Color.Blue, RoundedCornerShape(12.dp))){

        }
        Text(
            text = "设置背景 圆角带边框-> .background(...).border(...)",
            color = Color.Red
        )
        Row(
            modifier = Modifier
                .width(100.dp)
                .height(20.dp)
                .background(Color.Blue, RoundedCornerShape(12.dp))
                .border(2.dp, Color.Red, RoundedCornerShape(12.dp))
        ) {
        }

        Text(
            text = "设置背景 圆角带虚线边框-> .drawBehind(...dashPathEffect(...))",
            color = Color.Red
        )
        Row(
            modifier = Modifier
                .width(100.dp)
                .height(20.dp)
                .background(Color.Blue, RoundedCornerShape(12.dp))
                .drawBehind {
                    drawRoundRect(
                        color = Color.Red,
                        cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx()),
                        style = Stroke(
                            width = 2.dp.toPx(),
                            pathEffect = PathEffect.dashPathEffect(
                                floatArrayOf(10f, 8f),
                                phase = 0f
                            )
                        )
                    )
                }
        ) {
        }

        Text(
            text = "设置背景 渐变色-> ",
            color = Color.Red
        )
        Row(modifier = Modifier.width(400.dp).height(20.dp)){
            Row(modifier = Modifier.width(100.dp).height(20.dp).background(Brush.horizontalGradient(listOf(Color.Red, Color.Blue, Color.Green)))){
            }
            Spacer(modifier = Modifier.width(14.dp))
            Row(modifier = Modifier.width(100.dp).height(20.dp).background(Brush.verticalGradient(listOf(Color.Red, Color.Blue, Color.Green)))){
            }
            
        }
        // 线性渐变（对角 45°，linearGradient 默认即对角）
        Text(
            text = "设置背景 线性渐变(对角)-> .background(Brush.linearGradient(...))",
            color = Color.Red
        )
        Row(
            modifier = Modifier
                .width(100.dp)
                .height(60.dp)
                .background(Brush.linearGradient(listOf(Color.Red, Color.Yellow, Color.Green)))
        ) {
        }

        // 径向渐变（从中心向外扩散）
        Text(
            text = "设置背景 径向渐变-> .background(Brush.radialGradient(...))",
            color = Color.Red
        )
        Row(
            modifier = Modifier
                .width(100.dp)
                .height(60.dp)
                .background(Brush.radialGradient(listOf(Color.Red, Color.Yellow, Color.Green)))
        ) {
        }

        // 扫描/角度渐变（绕中心旋转）
        Text(
            text = "设置背景 扫描渐变-> .background(Brush.sweepGradient(...))",
            color = Color.Red
        )
        Row(
            modifier = Modifier
                .width(100.dp)
                .height(60.dp)
                .background(
                    Brush.sweepGradient(listOf(Color.Red, Color.Yellow, Color.Green, Color.Blue, Color.Red))
                )
        ) {
        }
        // 扫描/角度渐变（绕中心旋转）
        Text(
            text = "设置背景 `Modifier.paint`-> .background(Brush.sweepGradient(...))",
            color = Color.Red
        )
        Row(
            modifier = Modifier
                .width(100.dp)
                .height(60.dp)
                .paint(painterResource(R.drawable.image_test), contentScale = ContentScale.FillBounds)

        ) {
        }

        Text(
            text = "设置尺寸 .fillMaxWidth()/.fillMaxHeight()/.width()/.height",
            color = Color.Red
        )
        Row(modifier = Modifier.fillMaxWidth().height(20.dp).background(Color.Red)){

        }
        Text(
            text = "设置 padding",
            color = Color.Red
        )
        Row(modifier = Modifier.background(Color.Red).padding(horizontal = 10.dp)){
            Text(
                text = "设置 padding （all/horizontal/vertical）",
                color = Color.White
            )
        }
    }


}


@Preview(
    name = "设置屏幕尺寸",
    widthDp = 640,
    heightDp = 600
)
@Composable //可组合函数
fun ModifierSetScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        ModifierSetScreen()
    }
}