package dev.lchang.appue.presentation.navigation

import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import kotlinx.coroutines.launch
import androidx.compose.material3.Icon
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawerScaffold(navController: NavController, content: @Composable () -> Unit){
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Menu Principal")

                //Nav Item
                NavigationDrawerItem(
                    label = {Text(text="Inicio")},
                    selected = false,
                    onClick = {
                        navController.navigate(route = "home")
                        scope.launch {drawerState.close() }
                    }
                )
                //Favorite item
                NavigationDrawerItem(
                    label = {Text(text="Permisos")},
                    selected = false,
                    onClick = {
                        navController.navigate(route = "permissions")
                        scope.launch {drawerState.close() }
                    }
                )

                NavigationDrawerItem(
                    label = {Text(text="Favoritos")},
                    selected = false,
                    onClick = {
                        navController.navigate(route = "favorites")
                        scope.launch {drawerState.close() }
                    }
                )
            }
        }
    ){
        Scaffold(
            topBar={
                TopAppBar(
                    title = {Text(text = "App UESAN")},
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch { drawerState.open() }
                            }
                        ){
                            Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                        }})
            }
        ){
            paddingValue ->
            Box(modifier = Modifier.padding(paddingValue)){
                content()
            }
        }
    }
}


