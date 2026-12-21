package com.liuyuanhai.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.liuyuanhai.compose.screens.SingleImageScreen
import com.liuyuanhai.compose.screens.SingleImageUrlScreen
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme

class SingleImageActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()//让 Activity 内容可以绘制到状态栏和导航栏区域的后面
        setContent {//设置布局
            LiuyuanhaiandroidcomposeTheme {//使用主题
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->//scaffold 显示内容区域
                    Column {
                        SingleImageScreen(modifier = Modifier.size(100.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        SingleImageUrlScreen(modifier = Modifier.size(100.dp))
                    }
                }
            }

        }
    }
}
