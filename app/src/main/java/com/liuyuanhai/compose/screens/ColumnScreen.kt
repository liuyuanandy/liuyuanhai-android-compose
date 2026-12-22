package com.liuyuanhai.compose.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme
@Composable //可组合函数
fun SimpleColumn(name: String) {
    Column{//垂直排列元素
        Text(
            text = "Hello $name!",
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Hello $name!",
        )
    }


}
//设置可以滚动
@Composable //可组合函数
fun ScrollColumn(name: String) {
    Column( modifier = Modifier
        .fillMaxSize()// 给 Column 一个确定的高度（否则高度不封顶，就没法“滚”）
        .verticalScroll(rememberScrollState())){//垂直排列元素
        repeat(50) {
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Hello $it $name!",
            )
        }
    }
}
//设置可以滚动，懒加载-只组合渲染可见项，性能更好
@Composable //可组合函数
fun LazyColumnScreen(name: String) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(1000) { index ->
            Text("第 $index 项")
        }
    }
}

@Preview(name = "Light Mode")//预览界面
@Composable //可组合函数
fun ColumnScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        SimpleColumn(name = "test")
    }
}
@Preview(name = "Light Mode",
    widthDp = 320,
    heightDp = 140)//预览界面
@Composable //可组合函数
fun ScrollColumnPreView() {
    LiuyuanhaiandroidcomposeTheme {
        ScrollColumn("test")
    }
}
@Preview(name = "Light Mode",
    widthDp = 320,
    heightDp = 140)//预览界面
@Composable //可组合函数
fun LazyColumnScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        LazyColumnScreen("test")
    }
}