package com.example.a20daytests

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.dp

@Composable
fun ProductItem(
    product: Product,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier
            .padding(8.dp)
            .fillMaxWidth()
            .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
            .padding(8.dp)
    ){
        Box(modifier = Modifier.fillMaxWidth().height(100.dp)){

        }
    }
}