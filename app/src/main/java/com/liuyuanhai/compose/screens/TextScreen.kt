package com.liuyuanhai.compose.screens

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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
fun TextScreen(name:String,onClick: () -> Unit = {},modifier: Modifier = Modifier){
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

@Composable //可组合函数
fun SingleTextScreen(name:String,onClick: () -> Unit = {},modifier: Modifier = Modifier){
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
@Preview(name = "Light Mode")//预览界面
@Preview(//启用深色主题
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable //可组合函数
fun GreetingPreView() {
    LiuyuanhaiandroidcomposeTheme {
        val text:String = stringResource(R.string.test)
        SingleTextScreen(text,modifier=Modifier.width(100.dp).height(20.dp))
    }
}