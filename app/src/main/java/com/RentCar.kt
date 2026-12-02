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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.background

import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.ArrowBack

import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext

import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.DirectionsCar

import androidx.navigation.NavController
import androidx.navigation.compose.*

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.clickable


@Composable
fun RentCar() {
	
	var local by remember { mutableStateOf("")}
	
	var levantamento by remember {mutableStateOf("")}
	var horal by remember { mutableStateOf("10:00")}
		
	var abrir by remember { mutableStateOf(false) }
		
	Column(
	    modifier = Modifier.fillMaxSize()
	){
		LazyColumn(
		    
		    modifier = Modifier
			.padding(8.dp)
		){
		 item{
			Column(
			    verticalArrangement = Arrangement.spacedBy(20.dp)
			){
		  Column {
			  
			Text("Aluguer de carro para qualquer tipo de viagem")
			
			
			Text(
			   text = if (abrir) " 🔽 Fechar Filtro"
			   else " 🔼 Abrir Filtro",
				color = Color.Blue,
				fontWeight = FontWeight.Bold,
				modifier = Modifier
				.clickable( onClick = { abrir = !abrir } )
			)
			
			if (abrir) {
			
			OutlinedTextField(
			    value = local,
				onValueChange = { local = it},
				placeholder = { Text("Localização de levantamento")},
					modifier = Modifier.fillMaxWidth()
			)
			
			Row(
			    verticalAlignment = Alignment.CenterVertically
			){
				OutlinedTextField(
				    value = levantamento,
					onValueChange = { levantamento = it },
					placeholder = { Text("Data de levantamento")},
						modifier = Modifier.width(250.dp)
				)
				
				OutlinedTextField(
				    value = horal,
					onValueChange = { horal = it },
					modifier = Modifier.weight(1f)
						
				)
			}
			
			Row(
			    verticalAlignment = Alignment.CenterVertically
			){
				OutlinedTextField(
				    value = levantamento,
					onValueChange = { levantamento = it },
					placeholder = { Text("Data de levantamento")},
						modifier = Modifier.width(250.dp)
				)
				
				OutlinedTextField(
				    value = horal,
					onValueChange = { horal = it },
					modifier = Modifier.weight(1f)
						
				)
			}
		  
		  
			
			Button(
			    onClick = {},
					modifier = Modifier.fillMaxWidth()
			){
				Text("Pesquisar")
			}
	  	 }
		  
			    
			Card(
			    modifier = Modifier
				.padding(16.dp)
				.clip(RoundedCornerShape(12.dp))
			) {
			  
			  Column(
			      verticalArrangement = Arrangement.spacedBy(12.dp),
			      modifier = Modifier.padding(16.dp)
				  
			  ){
				  
				Box(modifier = Modifier.height(100.dp)){
					Image(
					    painter = painterResource(id = R.drawable.carro),
						contentDescription = "car",
					
						modifier = Modifier
						.fillMaxWidth()
						
		
					)
					
					Text(
					    "Hyundai",
						fontWeight = FontWeight.Bold,
						modifier = Modifier
						.align(Alignment.TopStart)
					)
					
					Text(
					    "US$ 50",
						fontWeight = FontWeight.Bold,
						fontSize = 18.sp,
						modifier = Modifier
						.align(Alignment.BottomEnd)
					)
				}
				
				Text(
				    "Especificações",
					color = Color.Gray
				)
				
				LazyRow(
				    verticalAlignment = Alignment.CenterVertically,
					modifier = Modifier.fillMaxWidth()
				){
					item{
			 
		         Row(
				     verticalAlignment = Alignment.CenterVertically,
					 horizontalArrangement = Arrangement.spacedBy(30.dp),
					 modifier = Modifier.padding(8.dp)
				 ){
							     
							Card{
							  
							  Column(
							      horizontalAlignment = Alignment.CenterHorizontally,
								  modifier = Modifier.padding(10.dp)
							  ){
					        	Text("Lugares", color = Color.Gray)
						        Text( "6", fontWeight = FontWeight.Bold)
							  }
							}
						  
					
					
				  
				  Card{
					
					Column(
					    horizontalAlignment = Alignment.CenterHorizontally,
						modifier = Modifier.padding(10.dp)
					){  
						
						    Text("Caixa", color = Color.Gray)
						    Text("Automático", fontWeight = FontWeight.Bold)
						
					}
				  }
				  
				  Card{
					Column(
					    horizontalAlignment = Alignment.CenterHorizontally,
						modifier = Modifier.padding(10.dp)
					){  
						
						    Text("Tração", color = Color.Gray)
					    	Text("4x4", fontWeight = FontWeight.Bold)
						
					}
				  }
					
				  Card{
					Column(
					    horizontalAlignment = Alignment.CenterHorizontally,
						modifier = Modifier.padding(10.dp)
					){
						
					    	Text("AC", color = Color.Gray)
					    	Text("Sim", fontWeight = FontWeight.Bold)
						
					}
				  }
				 }
					
					
				}
				
				}
				
				Row(
				    verticalAlignment = Alignment.CenterVertically
				){
					
						Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Localização",
							modifier = Modifier
							.size(20.dp)
                        )
				Text(
				    "Cidade de Cabinda",
					color = Color.Blue,
					fontWeight = FontWeight.Bold
				)
				}
				}
			  }
			}
		  }	
		 
		 } 
		  	
		}
	}
}

