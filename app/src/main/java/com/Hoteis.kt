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
fun Hoteis(telaAtual: NavController) {
	
	Column(
	    modifier = Modifier.fillMaxSize()
	){
		
		
		Column( 
					   
			            modifier = Modifier
			    	  .padding(12.dp)
				      .fillMaxWidth()
			       ){
				        Text(
						    "Hotéis em Angola",
							fontWeight = FontWeight.Bold,
							fontSize = 15.sp
						)
						
						Spacer(modifier = Modifier.height(5.dp))
						
						Card(
						    modifier = Modifier
							
							.padding(10.dp)
							.clip(RoundedCornerShape(8.dp)),
							elevation = 6.dp
							
						){
							
					   	Column{
					
								Box(
								    modifier = Modifier
									.height(180.dp)
								){
									Image(
									    painter = painterResource(R.drawable.praia),
										contentDescription = "ic_hotel",
										modifier = Modifier.fillMaxWidth(),
										contentScale = ContentScale.Crop
									)
									
									Row(
									   verticalAlignment = Alignment.CenterVertically,
									   modifier = Modifier
									   .padding(10.dp)
									   .align(Alignment.BottomStart)
									   
						
									){
								        Box(
										    contentAlignment = Alignment.Center,
											modifier = Modifier
											.width(40.dp)
											.height(25.dp)
											.background(color = Color.Green, RoundedCornerShape(10.dp))
										){
											Text(
											    "7.9",
												color = Color.White
					                        )
												
											
										}
										
										Spacer(modifier = Modifier.width(3.dp))
										
										Text(
										    "Bom 10545 avaliações", 
											color = Color.White
										)
									}
								}
								
								Column(
								    modifier = Modifier.padding(10.dp)
								){
									
									Text(
							        	"hotel Mayombe",
								    	fontSize = 18.sp,
								    	fontWeight = FontWeight.Bold
							    	)
									
									Row(
									    verticalAlignment = Alignment.CenterVertically
									){
									Text("⭐⭐⭐⭐⭐")
									Text("|", color = Color.LightGray)
									Icon(
                                            imageVector = Icons.Default.LocationOn,
                                            contentDescription = "Localização",
											modifier = Modifier
											.size(20.dp)
                                        )
									Text("Luanda")
									}
									
									Spacer(modifier = Modifier.height(4.dp))
									
				
									Column(
								    
								        modifier = Modifier
								    	.fillMaxWidth()
								    	.background(color = Color.LightGray, RoundedCornerShape(8.dp))
								    	.padding(10.dp)
									
							    	){
										
								  	Row(
									     verticalAlignment = Alignment.CenterVertically,
									      horizontalArrangement = Arrangement.SpaceBetween,
										  modifier = Modifier
										  .fillMaxWidth()
								  	){
										  
								         Column{
									      Text("De 50.000kzs")
									      Spacer(modifier = Modifier.height(10.dp))
									
									      Text("Consulte os preços de")
								      	Text("10 sites", fontWeight = FontWeight.Bold)
									     }
								    
									
								    	Button(
									        onClick = {telaAtual.navigate("TDetail")},
										    	colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF4F7DF3) )
										 	
								    	){
									    	Text(
										        "Detalhes  >",
										    	color = Color.White,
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
