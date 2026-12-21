package com.liuyuanhai.compose.screens

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme

// 网络图片地址：使用稳定可靠的 HTTPS 图片，避免明文 HTTP / 防盗链导致的加载失败
private const val IMAGE_URL = "https://img1.baidu.com/it/u=2530212671,2673627392&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=500"

// 下面是从百度图片搜索详情页 objurl 参数中提取出的直接图片链接（仅作示例）。
// 该链接为 HTTP 明文，且可能受防盗链保护，在真机/模拟器上可能无法直接加载。
// private const val IMAGE_URL = "http://inews.gtimg.com/om_bt/Oq2mYnXWYZDCN0XrKRPS4K83IKxKHbw0wEq1Ss7KhDztEAA/641"

@Composable //可组合函数
fun SingleImageUrlScreen(onClick: () -> Unit = {}, modifier: Modifier = Modifier) {
    SubcomposeAsyncImage(
        model = IMAGE_URL,                              // 网络图片
        contentDescription = "网络图片",                 // 内容描述（无障碍）
        modifier = modifier.clickable { onClick() },
        alignment = Alignment.Center,                   // 图片在容器内的对齐方式
        contentScale = ContentScale.Crop,               // 内容缩放方式
        alpha = 0.8f,                                   // 透明度（0f~1f）
        loading = {                                     // 加载中显示的占位内容
            Box(modifier = Modifier.size(32.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        },
        error = { state ->                              // 加载失败时显示的占位内容
            Text(
                text = "图片加载失败：${state.result.throwable.message ?: "未知错误"}",
                modifier = Modifier.padding(4.dp),
            )
        },
    )
}

@Preview(name = "Light Mode")//预览界面
@Preview(//启用深色主题
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable //可组合函数
fun SingleImageUrlScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        SingleImageUrlScreen(modifier = Modifier.size(100.dp))
    }
}
