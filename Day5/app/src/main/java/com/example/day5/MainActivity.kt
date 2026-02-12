package com.example.day5

import com.example.day5.ui.theme.Day5Theme
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons.Filled
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Day5Theme {
                MyApp(Modifier)
            }
        }
    }
}

@Composable
fun MyApp(modifier: Modifier = Modifier) {
    var showFirstPage by remember { mutableStateOf(true) }

    if(showFirstPage){
        OnboardingScreen(clicked={showFirstPage = false})
    }
    else{
        MultipleCards(Modifier,List(1000){"$it"})
    }


}

@Composable
fun OnboardingScreen(clicked:()->Unit){
    Column(){
        Text("Welcome to compose")
        Button(onClick = clicked) {
            Text("Check whats inside")
        }
    }

}

@Composable
private fun MultipleCards(modifier: Modifier = Modifier,names:List<String>){
    LazyColumn(modifier = Modifier.fillMaxSize()){
        items(items = names){name->
            CardContent(name)
        }
    }
}


@Composable
private fun CardContent(name: String) {
    var expanded by remember { mutableStateOf(false) }
    val extraPadding = if(expanded) 40.dp else 0.dp
    Surface(modifier = Modifier.padding(10.dp) .animateContentSize(animationSpec = spring(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessMediumLow
    ))) {
        Row(
            modifier = Modifier
                .background(color = Color.Blue)
                .padding(all = 15.dp)
                .fillMaxWidth()
                .padding(bottom = extraPadding),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column() {
                Text("Hello,")
                Text(name)
            }
            Button(onClick = {expanded = !expanded}) {
                Text(if (expanded) "Show Less" else "Show More")
            }
        }
    }

}
//
//@Preview(
//    showBackground = true,
//    widthDp = 320,
//    uiMode = UI_MODE_NIGHT_YES,
//    name = "GreetingPreviewDark"
//)
//@Preview(showBackground = true, widthDp = 320)
//@Composable
//fun GreetingPreview() {
//    Day5Theme {
//        Greetings()
//    }
//}
//
//@Preview(showBackground = true, widthDp = 320, heightDp = 320)
//@Composable
//fun OnboardingPreview() {
//    Day5Theme {
//
//    }
//}
//
//@Preview
//@Composable
//fun MyAppPreview() {
//    Day5Theme {
//        MyApp(Modifier.fillMaxSize())
//    }
//}