package com.liuyuanhai.compose.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.liuyuanhai.compose.R
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme

@Composable //可组合函数
fun SingleImageScreen(onClick: () -> Unit = {}, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.image_test), // 图片资源
        contentDescription = "示例图片",                   // 内容描述（无障碍）
        modifier = modifier.clickable { onClick() },
        alignment = Alignment.Center,                     // 图片在容器内的对齐方式
        contentScale = ContentScale.Crop,                 // 内容缩放方式
        alpha = 0.8f,                                     // 透明度（0f~1f）
//        colorFilter = ColorFilter.tint(Color.Red),        // 颜色滤镜（着色）
    )
}

@Preview(name = "Light Mode")//预览界面
@Preview(//启用深色主题
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable //可组合函数
fun SingleImageScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        SingleImageScreen(modifier = Modifier.width(200.dp).height(100.dp))
    }
}
