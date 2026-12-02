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
fun Home(telaAtual: NavController) {
	
	val categorias = listOf(
	    "hoteis",
		"Aluguer de carro",
		"Atrações"
	)
	
	var expanded by remember { mutableStateOf(false) }
	
	var selecionado by remember { mutableStateOf("hoteis") }
	
	var search by remember{mutableStateOf("")}
		
		
    	Scaffold(
		
	    	topBar = {
		    	Surface(
			        color = Color.White,
			    	elevation = 6.dp
		    	){
			    	Row(
				        verticalAlignment = Alignment.CenterVertically,
						horizontalArrangement = Arrangement.SpaceBetween,
				        modifier = Modifier
				    	.fillMaxWidth()
				    	.height(60.dp)
						.padding(10.dp)
						
			    	){ 
					     Text( "HotelAngola",
						     fontSize = 20.sp,
					    	 fontWeight = FontWeight.Bold,
							 color = Color.Red
				     	) 
						 
					   Box {
					  	 IconButton(onClick = { expanded = true }) {
                              Icon(
                                 imageVector = Icons.Default.MoreVert,
                                 contentDescription = "Ic_Menu"
							  )
                           }
						   
						   
						   DropdownMenu(
						       expanded = expanded,
							   onDismissRequest = { expanded = false }
							   
						   ){
							   
							   DropdownMenuItem(onClick = {
								  telaAtual.navigate("favorite")
								   
							   }) {
								   Text("Favoritos")
							   }
							   
							   DropdownMenuItem(onClick = {
								   telaAtual.navigate("definition")
								   
							   }) {
								   Text("Definições")
							   }
							   
							   
							   
						   }
					   }
					   
					   
	 		    	}
		    	}
	    	} 
		
		){ innerPadding ->
			
	    
		Column(
		    modifier = Modifier
			.fillMaxSize()
			.background(color = Color(0xFFF2F2F2))
		){
			  Box(
			      modifier = Modifier
				  .fillMaxWidth()
				  .height(150.dp)
			     
			  ){
				Image(
                    painter = painterResource(id = R.drawable.praia),
                    contentDescription = "Foto",
				   modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
				   
                )
				    Spacer(modifier = Modifier.height(2.dp))
					
				    Card(
				       
							elevation = 2.dp,
							modifier = Modifier
							.align(Alignment.BottomCenter)
                            .padding(3.dp)
							.clip(RoundedCornerShape(8.dp))
					){
						
						Row(
							 horizontalArrangement = Arrangement.Center,
					        	modifier = Modifier
					        	.height(30.dp)
						        .width(200.dp)
						){
						
				        
						
					    	Icon(
						        imageVector = Icons.Default.Search,
							    contentDescription = "ic_search"
					    	)
						
			    	        BasicTextField(
					            value = search,
					        	onValueChange = {search = it},
							    	modifier = Modifier
							    	.weight(1f)
							
				        	)
						}
				    	
					
					}
				
				}	
					LazyRow(
					    horizontalArrangement = Arrangement.spacedBy(20.dp),
						modifier = Modifier
						.fillMaxWidth()
						.padding(8.dp)
						
					){
						items(categorias) { item ->
							
					   Button(
						    onClick = {selecionado = item},
							colors = ButtonDefaults.buttonColors(
							/*containerColor = Color.Transparent,*/
							contentColor = Color.White
							),
							
						    modifier = Modifier
							.clip(RoundedCornerShape(10.dp))
							.border(
							  width = 2.dp,
							  color = Color.LightGray,
							  shape = RoundedCornerShape(10.dp)
							)	
							
						){	
					    	Text(
						        text = item,
						    	fontWeight = FontWeight.Bold
						    	
					    	)
						}	
						
						
						}
						
						
					}
					
					when (selecionado) {
							"hoteis" -> Hoteis(telaAtual)
							"Aluguer de carro" -> RentCar()
							"Atrações" -> Attraction()
							
					}
					
					
					
					
			  }
		}
    	
				
			
		
		
	
}