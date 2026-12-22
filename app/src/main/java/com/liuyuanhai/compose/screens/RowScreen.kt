package com.liuyuanhai.compose.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.liuyuanhai.compose.R
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme


@Composable //可组合函数
fun SimpleRow(name: String) {
    Row{//水平排列元素
        Text(
            text = "Hello $name!",
        )
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = "Hello $name!",
        )
    }
}
@Composable //可组合函数
fun RowScreen(){
    SimpleRow(name = "test")
}
@Preview(name = "Light Mode")//预览界面
@Composable //可组合函数
fun RowScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        RowScreen()
    }
}

//设置可以滚动（水平方向）
@Composable //可组合函数
fun ScrollRow(name: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()// 给 Row 一个确定的宽度（否则宽度不封顶，就没法“滚”）
            .horizontalScroll(rememberScrollState())
    ) {//水平排列元素
        repeat(50) {
            Text(text = "Hello $it $name!")
            Spacer(modifier = Modifier.width(14.dp))
        }
    }
}

//设置可以滚动，懒加载-只组合渲染可见项，性能更好
@Composable //可组合函数
fun LazyRowScreen(name: String) {
    LazyRow(modifier = Modifier.fillMaxWidth()) {
        items(1000) { index ->
            Text(
                text = "第 $index 项 $name",
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}

@Preview(name = "Light Mode",
    widthDp = 320,
    heightDp = 140)//预览界面
@Composable //可组合函数
fun ScrollRowPreView() {
    LiuyuanhaiandroidcomposeTheme {
        ScrollRow("test")
    }
}

@Preview(name = "Light Mode",
    widthDp = 320,
    heightDp = 140)//预览界面
@Composable //可组合函数
fun LazyRowScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        LazyRowScreen("test")
    }
}