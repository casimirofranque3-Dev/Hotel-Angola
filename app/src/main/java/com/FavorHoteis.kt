package com.hotel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.background
import androidx.navigation.NavController
import androidx.navigation.compose.*

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.border


@Composable
fun FavorHoteis() {
	Column(modifier = Modifier.fillMaxSize() ){
		Column(modifier = Modifier.padding(8.dp) ){
			
			
			Card(
			   elevation = 8.dp,
			    modifier = Modifier
				.clip(RoundedCornerShape(6.dp))
				
			){
				Row{
					
					Image(
					    painter = painterResource(id = R.drawable.service),
						contentDescription = "img"
					)
					Column{
						
						Row(horizontalArrangement = Arrangement.SpaceBetween){
							
					  	  Text("Hotel Luanda Palaca")
							Text("❤️")
						}
						Text("Luanda", color = Color.Gray)
						
						Row{
						Text("45.000 kx")
						Text("/")
						Text("por noite")
						}
						Text("⭐⭐⭐⭐⭐")
					}
				}
			}
		}
	}
}