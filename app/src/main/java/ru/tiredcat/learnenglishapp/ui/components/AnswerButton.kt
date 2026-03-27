package ru.tiredcat.learnenglishapp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.tiredcat.learnenglishapp.ui.theme.LearnEnglishAppTheme


enum class AnswerState{
    NORMAL,
    CORRECT,
    WRONG
}

@Composable
fun AnswerButton(
    number: Int,
    text: String,
    onClick: () -> Unit,
    state: AnswerState = AnswerState.NORMAL,
    enabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    val textColor = when (state) {
        AnswerState.NORMAL -> Color(0xFF888992)
        AnswerState.CORRECT -> Color(0xFF0EAD69)
        AnswerState.WRONG -> Color(0xFFFA4169)
    }
    val borderColor = when (state) {
        AnswerState.NORMAL -> Color(0xFFCCCCD0)
        AnswerState.CORRECT -> Color(0xFF0EAD69)
        AnswerState.WRONG -> Color(0xFFFA4169)
    }
    val numbColor = when (state) {
        AnswerState.NORMAL -> Color(0xFF888992)
        AnswerState.CORRECT -> Color(0xFFFFFFFF)
        AnswerState.WRONG -> Color(0xFFFFFFFF)
    }
    val backgroundColor = when (state) {
        AnswerState.NORMAL -> Color(0xFFEEEEEF)
        AnswerState.CORRECT -> Color(0xFF0EAD69)
        AnswerState.WRONG -> Color(0xFFFA4169)
    }
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(enabled = enabled) { onClick() }
            .height(72.dp),
        shape = RoundedCornerShape(20.dp),
        color = Color.Transparent,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = modifier.fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            //Цифра слева
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(backgroundColor),

                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "$number",
                    color = numbColor,
                )
            }
            Spacer(modifier = modifier.width(8.dp))
            //Текст справа
            Text(
                text = text,
                color = textColor,
                fontSize = 20.sp
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewAnswerButton() {
    LearnEnglishAppTheme() {
        Column(
            modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AnswerButton(
                number = 1,
                text = "Летать",
                onClick = {},
                state = AnswerState.NORMAL
            )
            AnswerButton(
                number = 2,
                text = "Муха",
                onClick = {},
                state = AnswerState.CORRECT
            )
            AnswerButton(
                number = 3,
                text = "Бежать",
                onClick = {},
                state = AnswerState.WRONG
            )
        }
    }
}