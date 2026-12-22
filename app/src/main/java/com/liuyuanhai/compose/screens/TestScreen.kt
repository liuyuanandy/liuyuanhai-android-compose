package com.liuyuanhai.compose.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.liuyuanhai.compose.R
import com.liuyuanhai.compose.ui.theme.LiuyuanhaiandroidcomposeTheme

/**
 * 由 res/layout/test.xml 转换而来的 Compose 组件。
 *
 * 原始布局：
 *   LinearLayout(horizontal, match_parent, 50dp, marginHorizontal=50dp, background=shape_150)
 *     ├── ImageView(30dp * 30dp, marginLeft/Right=10dp, gravity=center_vertical, scaleType=fitXY, src=icon_google_new)
 *     └── TextView(weight=1, height=match_parent, marginEnd=10dp, textSize=14sp, gravity=center_vertical,
 *                  textColor=#000000, maxLines=1, ellipsize=end, text="Log in with Google")
 */
@Composable //可组合函数
fun TestScreen(
    text: String = "Log in with Google",
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    // 将文字中的 "Google" 部分加粗
    val annotatedText = buildAnnotatedString {
        append(text)
        val start = text.indexOf("Google")
        if (start >= 0) {
            addStyle(
                style = SpanStyle(fontWeight = FontWeight.Bold),
                start = start,
                end = start + "Google".length,
            )
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()                                            // layout_width="match_parent"
            .padding(horizontal = 50.dp)                               // layout_marginHorizontal="50dp"
            .height(50.dp)                                             // layout_height="50dp"
            .clip(RoundedCornerShape(5.dp))                            // shape_150: corners radius=5dp
            .background(Color(0xFFFFFFFF))                             // shape_150: solid=#FFFFFF
            .border(1.dp, Color(0xFFDEE9F7), RoundedCornerShape(5.dp)) // shape_150: stroke=#DEE9F7, 1dp
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically,                // 子元素在容器内垂直居中
    ) {
        // ImageView: 30dp * 30dp, marginLeft/Right=10dp, scaleType=fitXY
        Image(
            painter = painterResource(R.drawable.icon_google_new),     // src=@drawable/icon_google_new
            contentDescription = "Google 图标",                        // 内容描述（无障碍）
            modifier = Modifier
                .padding(start = 10.dp, end = 10.dp)                  // marginLeft=10dp + marginRight=10dp
                .size(30.dp),                                          // layout_width/height=30dp
            contentScale = ContentScale.FillBounds,                    // scaleType=fitXY 对应 FillBounds
        )
        // TextView: weight=1, height=match_parent, marginEnd=10dp, 14sp, #000000,
        //          gravity=center_vertical, maxLines=1, ellipsize=end
        Text(
            text = annotatedText,
            modifier = Modifier
                .weight(1f)                                            // layout_weight="1"
                .fillMaxHeight()                                       // layout_height="match_parent"
                .padding(end = 10.dp)                                  // layout_marginEnd="10dp"
                .wrapContentHeight(Alignment.CenterVertically),        // gravity="center_vertical"
            fontSize = 14.sp,                                          // textSize="14sp"
            color = Color(0xFF000000),                                 // textColor="#000000"
            maxLines = 1,                                              // maxLines="1"
            overflow = TextOverflow.Ellipsis,                          // ellipsize="end"
        )
    }
}

@Preview(name = "Light Mode")//预览界面
@Preview(//启用深色主题
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable //可组合函数
fun TestScreenPreView() {
    LiuyuanhaiandroidcomposeTheme {
        TestScreen()
    }
}
