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

import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder

/*import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState*/



@Composable
fun Details(telaAtual: NavController) {
	var expanded by remember { mutableStateOf(false) }
		
/*	val images = listOf(
	    R.drawable.img1,
		R.drawable.img2,
		R.drawable.img3
	)
	
	val pagerState = rememberPagerState(pageCount = { images.size })*/
	var favorito by remember {mutableStateOf(false)}
	    val context = LocalContext.current
		
	Scaffold(
		
		    topBar = {
				
			  Card{
			   



Row(
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
    modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp)
) {

    IconButton(
	    onClick = { telaAtual.popBackStack()}
			
    ){  Icon(
		   Icons.Default.ArrowBack,
           contentDescription = "ic_back"
		)
    }

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Menu"
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(onClick = {
                expanded = false
            }) {
                Text("Adicionar aos favoritos")
            }

            DropdownMenuItem(onClick = {
                expanded = false
            }) {
                Text("Partilhar")
            }

            DropdownMenuItem(onClick = {
                expanded = false
            }) {
                Text("Reportar problema")
            }
        }
    }
}



				
				
		 	 }
			  
			}
		
	) {
			Column(
			    modifier = Modifier
				.fillMaxSize()
				.background(color = Color(0xFFF2F2F2))
				
			){
					
					
					Column( 
					   
			            modifier = Modifier
			    	  .padding(8.dp)
				      .fillMaxWidth()
			       ){
				        
						
						Card(
						    modifier = Modifier
							
							
							.clip(RoundedCornerShape(8.dp)),
							elevation = 6.dp
							
						){
							
							Column{
							
								Box(
								    modifier = Modifier
									.fillMaxWidth()
									.height(250.dp)
								){
									//Remover 👇 quando a versão for compativel
									Image(
									       painter = painterResource(id = R.drawable.praia),
										   contentDescription = "ic_praia",
										   contentScale = ContentScale.Crop,
										   modifier = Modifier.fillMaxWidth()
									   )
									
								   /*HorizontalPager(
								       state = pagerState
									   
								   ){ page -> 
									   
									   Image(
									       painter = painterResource(id = images[page]),
										   contentDescription = null,
										   contentScale = ContentScale.Crop,
										   modifier = Modifier.fillMaxSize()
									   )
									   
								   }
								   
								   Row(
								       modifier = Modifier
									   .align(Alignment.BottomCenter)
									   .padding(bottom = 12.dp),
									   horizontalArrangement = Arrangement.Center
								   ){
									   repeat(images.size) { index ->
										   val color = 
										   if 
										   (pagerState.currentPage == index) Color.White
										   else
										       Color.LightGray
										   Box(
										       modifier = Modifier
											   .padding(4.dp)
											   .size(8.dp)
											   .clip(CircleShape)
											   .background(color)
										   )
										   
										   
									   }
								   }*/
									
									
									IconButton(
									    onClick = { favorito = ! favorito },
											modifier = Modifier
											.align(Alignment.TopEnd)
											.padding(12.dp)
											.background(
											    color = Color.Black.copy(alpha = 0.4f),
												shape = CircleShape
											)
											.size(40.dp)
									){
										Icon(
										    imageVector = if (favorito)
											    Icons.Default.Favorite
											else
											
											Icons.Default.FavoriteBorder,
											contentDescription = "Favorito",
											tint = if (favorito)
											Color.Green else Color.White
										)
									}
									
									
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
									
									Spacer(modifier = Modifier.height(4.dp))
									
									Row(
									    verticalAlignment = Alignment.CenterVertically
									){
									Text("⭐⭐⭐⭐⭐")
									Text("|", color = Color.LightGray)
									
									Row(
									    verticalAlignment = Alignment.CenterVertically
									){
										Icon(
                                            imageVector = Icons.Default.LocationOn,
                                            contentDescription = "Localização",
											modifier = Modifier
											.size(20.dp)
                                        )
										
									Text("Luanda", color = Color.Gray)
									}
									}
									
									
									
									Spacer(modifier = Modifier.height(8.dp))
									
									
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
									    "Apartir de 40.000 kz / noite"
									)
									}
									Spacer(modifier = Modifier.height(8.dp))
									Text(
									    "Hotel aconchegante no centro de Luanda, próximo a atraçoes turísticas",
										color = Color.Gray
									)
				                    
									Spacer(modifier = Modifier.height(18.dp))
									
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
										  
										  Row(
										      verticalAlignment = Alignment.CenterVertically
										  ){
											  Icon(
                                                  imageVector = Icons.Default.LocationOn,
                                                  contentDescription = "Localização",
												  modifier = Modifier
										     	.size(20.dp)
                                              )
									          Text("Luanda")
										  }
										  
									      Spacer(modifier = Modifier.height(10.dp))
									      
										  Row{
											  Icon(
                                                    imageVector = Icons.Default.Wifi,
                                                    contentDescription = "WiFi"
                                             )
									      Text("Wi-Fi gratuito")
										  }
										  
										  Spacer(modifier = Modifier.height(6.dp))
										  
										  Row{
											  Icon(
                                                    imageVector = Icons.Default.AcUnit,
                                                    contentDescription = "Ar Condicionado"
                                               )
											   
								      	Text("Ar-condicionado", fontWeight = FontWeight.Bold)
										  }
										  Spacer(modifier = Modifier.height(6.dp))
										  
										  Row{
											Icon(
                                                  imageVector = Icons.Default.DirectionsCar,
                                                  contentDescription = "Estacionamento"
                                             )
										  Text("Estacionamento")
										  }
									     }
										 
								    
									
								    	Button(
									        onClick = {},
										    	colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF4F7DF3) )
										 	
								    	){
									    	Text(
										        "Mapa",
										    	color = Color.White,
										    	fontWeight = FontWeight.Bold
									    	)
								    	}
						    	}
							}
						    
					 	}
						 
						
								
			   	}
							
						}
						Spacer(modifier = Modifier.height(30.dp))	
						Row(
					        verticalAlignment = Alignment.CenterVertically,
							horizontalArrangement = Arrangement.SpaceBetween,
							  modifier = Modifier
						  	.fillMaxWidth()
							  
						){
									
									
					    	
							Button(onClick = {
                                val intent = Intent(
                                    Intent.ACTION_DIAL,
                                    Uri.parse("tel:+244923456789")
                                )
                                
								context.startActivity(intent)
                            },
							colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF2E7D32)),
									modifier = Modifier
									.clip(RoundedCornerShape(12.dp))
									.height(40.dp)
									.width(103.dp)
							) {
								Icon(
                                    imageVector = Icons.Default.Phone,
                                    contentDescription = "Ligar"
                                )
                                Text("Ligar", color = Color.White)
                            }
                       
							
							
							
							
							Button(
					   	     onClick = {
									val intent = Intent(
                                        Intent.ACTION_VIEW,
                                        Uri.parse("https://wa.me/244923456789")
                                    )
                                    
									context.startActivity(intent)
									
						    	},
									colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFFC8E6C9)),
									modifier = Modifier
									.clip(RoundedCornerShape(12.dp))
									.height(40.dp)
									.width(103.dp)
							){
								
						    	Text("Whatsapp", color = Color.White)
							}
							
							
							
							
							Button(
					   	     onClick = {
									
									val latitude = -8.838333
                                    val longitude = 13.234444

                                    val uri = Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude(Hotel Angola)")
                                    val intent = Intent(Intent.ACTION_VIEW, uri)
                                    intent.setPackage("com.google.android.apps.maps")

                                    context.startActivity(intent)
    
									
								},
									colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFFDEF0DD) ),
									modifier = Modifier
									.clip(RoundedCornerShape(12.dp))
									.height(40.dp)
									.width(103.dp)
							){
								Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = "Localização"
                                )
								
						    	Text("Mapa", color = Color.White)
							}
						}
							
							
									
						
								
						
						
	       }			
				
   	}
	}
	
}