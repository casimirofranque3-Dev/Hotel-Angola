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
fun Empresas(telaAtual: NavController) {
	
	Scaffold(
        topBar = {
		  Card{
	    	Row(verticalAlignment = Alignment.CenterVertically,
			    modifier = Modifier.fillMaxWidth()
			){
		    	IconButton(onClick = {telaAtual.popBackStack() }) {
				  Icon(
			        Icons.Default.ArrowBack,
			    	contentDescription = "ic_back"
				  )
				}
						
				Spacer(modifier = Modifier.width(5.dp))
						
				Text(
				    "Para Empresas",
					fontWeight = FontWeight.Bold,
					fontSize = 20.sp
				)
			}
		  }
		}
	){
			
			
    	Column(modifier = Modifier.fillMaxSize()){
            Column(
			    verticalArrangement = Arrangement.spacedBy(18.dp),
			    modifier = Modifier
				.fillMaxWidth()
			    .padding(10.dp)
			){
				
				Column(
				    horizontalAlignment = Alignment.CenterHorizontally,
				    verticalArrangement = Arrangement.Center,
					modifier = Modifier.fillMaxWidth()
				){
				Image(
				    painter = painterResource(id = R.drawable.service),
					contentDescription = "ic_services"
					
				)
				}
			    Spacer(modifier = Modifier.height(30.dp))
				
			Card{
				Row(
				    verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.SpaceBetween,
					modifier = Modifier
					.fillMaxWidth()
					.padding(8.dp)
					.clickable( onClick = {telaAtual.navigate("typeAccount")})
				){
				  
					
					Row(verticalAlignment = Alignment.CenterVertically){	
						Icon( 
							Icons.Default.Info,
							contentDescription = "ic_about"
						)
						Spacer(modifier = Modifier.width(10.dp))
					  Column{
						Text(
						    "Criar Conta Empresarial",
							fontWeight = FontWeight.Bold,
							fontSize = 18.sp
						)
						Text("cadastre sua empresa", color = Color.Gray)
					  }
					}
					
					Text(">", fontSize = 18.sp, color = Color.Gray)
				  	
				}
			}
				
			Card{
			    Row(
				    verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.SpaceBetween,
					modifier = Modifier
					.fillMaxWidth()
					.padding(8.dp)
				){
				  
					Row(verticalAlignment = Alignment.CenterVertically){
						Icon(
					        Icons.Default.Star,
							contentDescription = "ic_about"
						)
						Spacer(modifier = Modifier.width(10.dp))
					  Column{
						Text(
						    "Subscrições",
							fontSize = 14.sp,
							fontWeight = FontWeight.Bold
						)
						Text("Escolha um plano", color = Color.Gray)
					  }
					}
					Text(">", fontSize = 28.sp, color = Color.Gray)
				  
				}
			}
				
				
			Card{
				Row(
				    verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.SpaceBetween,
					modifier = Modifier
					.fillMaxWidth()
					.padding(8.dp)
					.clickable( onClick = {telaAtual.navigate("sobre")})
				){
				  
					
					Row(verticalAlignment = Alignment.CenterVertically){	
						Icon( 
							Icons.Default.Settings,
							contentDescription = "ic_about"
						)
						Spacer(modifier = Modifier.width(10.dp))
					  Column{
						Text(
						    "Gerir Plano",
							fontSize = 14.sp,
							fontWeight = FontWeight.Bold
							)
						Text("Altere ou atualize seu plano", color = Color.Gray)
					  }
					}
					
					Text(">", fontSize = 28.sp, color = Color.Gray)
				}
			}
				
			Card{
				Row(
				    verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.SpaceBetween,
					modifier = Modifier
					.fillMaxWidth()
					.padding(8.dp)
					.clickable( onClick = {telaAtual.navigate("sobre")})
				){
				  
					
					Row(verticalAlignment = Alignment.CenterVertically){	
						Icon( 
							Icons.Default.SupportAgent,
							contentDescription = "ic_about"
						)
						Spacer(modifier = Modifier.width(10.dp))
					  Column{
						Text(
						    "Suporte",
							fontSize = 14.sp,
							fontWeight = FontWeight.Bold
						)
						Text("Ajuda e contato", color = Color.Gray)
					  }
					}
					
					Text(">", fontSize = 28.sp, color = Color.Gray)
				
				}
			}
			    
					
				
		
		    }
		
    	}
	}
}