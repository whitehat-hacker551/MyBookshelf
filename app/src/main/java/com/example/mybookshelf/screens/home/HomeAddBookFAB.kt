package com.example.mybookshelf.screens.home

import com.example.mybookshelf.R
import com.example.mybookshelf.ui.theme.Main
import com.example.mybookshelf.ui.theme.Secondary

import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun HomeAddBookFAB(goToAddScreen: () -> Unit) {
    FloatingActionButton(
        onClick = { goToAddScreen() },
        containerColor = Main,
        contentColor = Secondary
    ) {
        Icon(modifier = Modifier.size(40.dp),
            painter = painterResource(R.drawable.ic_add),
            contentDescription = "Add book")
    }
}