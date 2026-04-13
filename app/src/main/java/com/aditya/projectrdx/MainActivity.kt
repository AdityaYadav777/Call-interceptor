package com.aditya.projectrdx

import android.Manifest
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.aditya.projectrdx.services.CallBroadcastReceiver
import com.aditya.projectrdx.ui.theme.ProjectRDXTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val data  = CallBroadcastReceiver()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val permissionLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) { isGranted ->
                if (isGranted) {
                    Log.i("Check", "Permission granted...")
                } else {
                    Log.e("Check", "Permission denied!")
                }
            }

            LaunchedEffect(Unit) {
                permissionLauncher.launch(Manifest.permission.READ_PHONE_STATE)
            }
            Scaffold() {innerPadding->

                Column(modifier = Modifier.padding(innerPadding).fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {


                    if(Utils.data.isNotEmpty()){

                        Text(Utils.data.toString(), fontSize = 33.sp)

                    }
                    CircularProgressIndicator()





                }

            }


        }
    }
}

