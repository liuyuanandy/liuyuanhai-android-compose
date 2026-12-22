package com.liuyuanhai.compose.screens

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme

@Composable //可组合函数
fun MainActivityScreen(onSingleTextClick: () -> Unit = {},
                       onSingleImageClick: () -> Unit = {},
                       onRowClick: () -> Unit = {},
                       onColumnClick: () -> Unit = {},
                       ){
    Column() {
        TextItemScreen(
            name = "单个Text测试",
            onClick = onSingleTextClick,
        )
        Spacer(modifier = Modifier.height(4.dp))
        TextItemScreen(
            name = "单个Image测试",
            onClick = onSingleImageClick,
        )
        TextItemScreen(
            name = "Row测试",
            onClick = onRowClick,
        )
    }
}
@Composable //可组合函数
fun TextItemScreen(name:String,onClick: () -> Unit = {},modifier: Modifier = Modifier){
    Text(
        text = "$name",
        modifier = modifier.clickable { onClick() }
    )
}
@Preview(name = "Light Mode")//预览界面
@Preview(//启用深色主题
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable //可组合函数
fun MainActivityScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        val context = LocalContext.current
        MainActivityScreen()
    }
}