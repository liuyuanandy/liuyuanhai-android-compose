package com.liuyuanhai.compose.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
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