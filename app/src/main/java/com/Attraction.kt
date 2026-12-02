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
fun Attraction() {

	Column(
	    modifier = Modifier
		.fillMaxSize()
	){
		
		Column(
		    verticalArrangement = Arrangement.spacedBy(18.dp),
	        modifier = Modifier
		    .padding(18.dp)
		    .fillMaxWidth()
	    ){
		    
			Text(
		        "Principais destinos",
			 	fontWeight = FontWeight.Bold,
				 fontSize = 15.sp
			)
						
			Spacer(modifier = Modifier.height(5.dp))
	
	    	
				
	    	  Box(
			      modifier = Modifier
			     .height(180.dp)
		  	){
		    	Image(
				    painter = painterResource(R.drawable.praia),
			    	contentDescription = "ic_hotel",
					modifier = Modifier
					.fillMaxWidth()
					.clip(RoundedCornerShape(10.dp)),
					contentScale = ContentScale.Crop
				)
									
		    	Row(
			        verticalAlignment = Alignment.CenterVertically,
				    modifier = Modifier
				   .padding(10.dp)
				   .align(Alignment.BottomStart)
									   
						
		    	){
	               Text(
			            "7.9",
				    	color = Color.White,
						modifier = Modifier
						.width(40.dp)
						.height(25.dp)
						.background(color = Color.Green, RoundedCornerShape(10.dp))
		            
			       )
								
	          	Spacer(modifier = Modifier.width(3.dp))
										
	          	Text(
		              "Bom 10545 avaliações", 
	             	 color = Color.White
	          	)
		       }
			   
			  }
			  
			  
			  
			  
			  
 			
			 
			 Box(
			      modifier = Modifier
			     .height(180.dp)
		  	){
		    	Image(
				    painter = painterResource(R.drawable.praia),
			    	contentDescription = "ic_hotel",
					modifier = Modifier
					.fillMaxWidth()
					.clip(RoundedCornerShape(10.dp)),
					contentScale = ContentScale.Crop
				)
									
		    	Row(
			        verticalAlignment = Alignment.CenterVertically,
				    modifier = Modifier
				   .padding(10.dp)
				   .align(Alignment.BottomStart)
									   
						
		    	){
	               Text(
			            "7.9",
				    	color = Color.White,
						modifier = Modifier
						.width(40.dp)
						.height(25.dp)
						.background(color = Color.Green, RoundedCornerShape(10.dp))
		            
			       )
								
	          	Spacer(modifier = Modifier.width(3.dp))
										
	          	Text(
		              "Bom 10545 avaliações", 
	             	 color = Color.White
	          	)
		       }
			   
			  }
	
	
	
		}						
	
	}
}