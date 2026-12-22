package com.liuyuanhai.compose.screens

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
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
fun TestTextScreen(name:String,onClick: () -> Unit = {},modifier: Modifier = Modifier){
    Text(
        text = "$name",
        modifier = modifier.clickable { onClick() },
        color = Color.Red,                        // 文字颜色
        fontSize = 18.sp,                         // 字体大小
        fontWeight = FontWeight.Bold,              // 字体粗细
        fontStyle = FontStyle.Italic,              // 字体样式（斜体）
        fontFamily = FontFamily.Serif,             // 字体族
        textAlign = TextAlign.Center,              // 文本对齐方式
        letterSpacing = 2.sp,                      // 字间距
        lineHeight = 24.sp,                        // 行高
        maxLines = 2,                              // 最大行数
        overflow = TextOverflow.Ellipsis,          // 文本溢出处理（超出显示省略号）
        textDecoration = TextDecoration.Underline, // 文本装饰（下划线）
    )
}


@Preview(name = "Light Mode")//启用白天模式
@Preview(//启用深色/深色主题
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
//    name = "Dark Mode"
)
//使用背景
@Preview(//启用深色主题
    name = "使用背景",
    showBackground = true,
    backgroundColor = 0xFF000000
)
//是否显示系统 UI（状态栏、导航栏等）
@Preview(
    name = "使用系统 UI",
    showSystemUi = true,
    widthDp = 320,
    heightDp = 140
)
////是否显示装饰边框（预览容器）
//@Preview(
//    showDecoration = true
//)

//设置预览宽高
@Preview(
    name = "设置屏幕尺寸",
    widthDp = 320,
    heightDp = 140
)
//设置字体缩放倍数
@Preview(
    name = "设置字体缩放",
    fontScale = 0.5f
)
//多语言预览locale = "zh-rCN"
//UI 模式（浅色/深色/夜间）uiMode = UI_MODE_NIGHT_YES
//指定模拟设备 device = Devices.PIXEL_4
//壁纸效果（测试透明度）wallpaper = Wallpapers.RED_DOMINATED_EXAMPLE
//预览分组，同组预览归到一起 group = "Buttons"
//指定 API 级别模拟 apiLevel = 33
//一个函数上可以堆叠多个 `@Preview`

@Composable //可组合函数
fun TestPreViewSet() {
    LiuyuanhaiandroidcomposeTheme {
        val text:String = stringResource(R.string.test)
        TestTextScreen(text,modifier=Modifier.width(100.dp).height(20.dp))
    }
}