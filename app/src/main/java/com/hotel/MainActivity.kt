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

class MainActivity : ComponentActivity() {

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		
		
		setContent {
			
			Main()
			
		}
    }
}


@Composable
fun Main() {
	val telaAtual = rememberNavController()
	
	NavHost(
	  navController = telaAtual,
		startDestination = "App"
	){
		composable("App")     {Home(telaAtual)}
		composable("TDetail") {Details(telaAtual)}
		composable("definition") {Definition(telaAtual)}
		composable("sobre")    {InforSobre(telaAtual)}
		composable("Contas")    {Empresas(telaAtual)}
		composable("typeAccount") {TypeAccount(telaAtual)}
			
		composable("hotelFormulario") {HotelFormulario(telaAtual)}
		composable("2formulario") {IIHotelFormulario(telaAtual)}
		composable("favorite")  {Favoritos(telaAtual)}
		composable("reportErro") {ReportErro(telaAtual)}
	}
}