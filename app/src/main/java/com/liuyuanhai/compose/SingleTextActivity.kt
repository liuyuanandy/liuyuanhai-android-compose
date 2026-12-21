package com.liuyuanhai.compose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.liuyuanhai.compose.screens.SingleTextScreen
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme

class SingleTextActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()//让 Activity 内容可以绘制到状态栏和导航栏区域的后面
        setContent {//设置布局
            LiuyuanhaiandroidcomposeTheme {//使用主题
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->//scaffold 显示内容区域
                    val context = LocalContext.current
                    SingleTextScreen("测试",
                        onClick = {
                        Toast.makeText(context,"点击了",Toast.LENGTH_SHORT).show()
                    }, modifier=Modifier.width(100.dp).height(20.dp))
                }
            }
        }
    }
}