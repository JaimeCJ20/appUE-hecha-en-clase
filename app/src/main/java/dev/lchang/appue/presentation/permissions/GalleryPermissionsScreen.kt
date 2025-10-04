package dev.lchang.appue.presentation.permissions

import android.net.Uri // Importación necesaria para Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue // Importación necesaria para el delegado 'by'
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember // Importación necesaria para remember
import androidx.compose.runtime.setValue // Importación necesaria para el delegado 'by'
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.compose.material3.Button

@Composable
fun GalleryPermissionsScreen(){
    val context = LocalContext.current
    // Corrección: se eliminó el guion bajo (_) y el espacio extra
    var selectedImageuri by remember { mutableStateOf<Uri?>(null) }

    // Aquí iría el resto de tu UI para seleccionar una imagen de la galería...
    // Gallery launcher
    val pickImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ){
        uri->
        if(uri != null) selectedImageuri = uri
    }
    //Permissions launcher
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ){
        isGranted ->
        if(isGranted) pickImageLauncher.launch("image/*")
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spaceBy(16.dp,Aligment.CenterVertically)
    ){
        Text(text = "Selecciona una imagen de la galería",style = MaterialTheme.typography.titleLarge)
        Button(onClick ={
            val isGranted = ContextCompat.checkSelfPermission(context,permission)
            if(isGranted == PackageManager.PERMISSION_GRANTED){
                pickImageLauncher.launch("image/*")
            }else{
                permissionLauncher.launch(permission)
            }}){
            Text(text = "Seleccionar imagen")
        }
    }

}