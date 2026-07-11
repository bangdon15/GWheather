package com.example.gweather.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.gweather.R

@Composable
fun AppTextLogo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.gwheathergeneratedlogoonly),
            contentDescription = "App Logo Graphic",
            modifier = Modifier.width(120.dp).wrapContentHeight()
        )
        Image(
            painter = painterResource(id = R.drawable.gwheathergeneratedtextonly),
            contentDescription = "App Logo Text",
            modifier = Modifier.width(250.dp).wrapContentHeight()
        )
    }
}
