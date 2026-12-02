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
fun Definition(telaAtual: NavController) {
	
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
				    "Definições",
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
			    .padding(10.dp)
			){
			    
			    Spacer(modifier = Modifier.height(14.dp))	
				
				Row(
				    verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.SpaceBetween,
					modifier = Modifier
					.fillMaxWidth()
					.clickable( onClick = {telaAtual.navigate("Contas")})
				){
					
					Row(verticalAlignment = Alignment.CenterVertically){	
						Icon( 
							Icons.Default.Info,
							contentDescription = "ic_about"
						)
						Spacer(modifier = Modifier.width(10.dp))
						Text(
						    "Tipo de Conta: Empresa",
							fontWeight = FontWeight.Bold,
							fontSize = 14.sp
						)
					}
					
					Text(">")
					
				}
				
				
			    Row(
				    verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.SpaceBetween,
					modifier = Modifier
					.fillMaxWidth()
					.clickable( onClick = {telaAtual.navigate("reportErro")})
				){
					Row(verticalAlignment = Alignment.CenterVertically){
						Icon(
					        Icons.Default.Person,
							contentDescription = "ic_about"
						)
						Spacer(modifier = Modifier.width(10.dp))
						Text("Reportar Erro", fontSize = 14.sp)
					}
					Text(">")
				}
				
				
				Row(
				    verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.SpaceBetween,
					modifier = Modifier
					.fillMaxWidth()
					.clickable( onClick = {telaAtual.navigate("sobre")})
				){
					
					Row(verticalAlignment = Alignment.CenterVertically){	
						Icon( 
							Icons.Default.Info,
							contentDescription = "ic_about"
						)
						Spacer(modifier = Modifier.width(10.dp))
						Text("Sobre", fontSize = 14.sp)
					}
					
					Text(">")
					
				}
				
			    
					
				
		
		    }
		
    	}
	}
}