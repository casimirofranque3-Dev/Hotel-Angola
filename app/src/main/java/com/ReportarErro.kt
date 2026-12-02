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
fun ReportErro(telaAtual: NavController) {	
	
   var erro by remember { mutableStateOf("") }
   
			
			Scaffold(
			    topBar = {
					
					Card{
						Row(
						   verticalAlignment = Alignment.CenterVertically,
						   modifier = Modifier.fillMaxWidth()
						) {
						
							IconButton(
							    onClick = {telaAtual.popBackStack()}
							){
								Icon(
								    Icons.Default.ArrowBack,
									contentDescription = "ic_voltar"
								)
							}
							
			                Spacer(modifier = Modifier.width(4.dp))
							
							Text("Reportar Erro")
						}
					}
				}
			){
				
     Column(modifier = Modifier.fillMaxSize() ){
	    Column(
		    modifier = Modifier
			.fillMaxWidth()
		    .padding(8.dp) 
			
		){	
		
		    
			
			Spacer(modifier = Modifier.height(6.dp) )
			
			
				Column(
				    horizontalAlignment = Alignment.CenterHorizontally,
				    verticalArrangement = Arrangement.spacedBy(6.dp),
					modifier = Modifier
					.fillMaxWidth()
					.padding(6.dp)
				){
					OutlinedTextField(
					    value = erro,
						onValueChange = { erro = it },
						placeholder = {Text("Descreva o erro")}
					)
					
					
					
					Button(
					    onClick = {}
					){
						
						
						Text("Enviar Relatório")
						
					}
					
					
				}
				
			
				
		}
 	}
   }
   	
	
}