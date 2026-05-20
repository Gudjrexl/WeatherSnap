package com.example.weathersnap.presentation

import android.Manifest
import android.net.Uri
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.accompanist.permissions.*
import java.io.File

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CameraScreen(
    onImageCaptured: (Uri) -> Unit,
    onClose: () -> Unit
) {

    val context = LocalContext.current

    val permissionState =
        rememberPermissionState(
            Manifest.permission.CAMERA
        )

    LaunchedEffect(Unit) {

        permissionState.launchPermissionRequest()
    }

    if (permissionState.status.isGranted) {

        val previewView = remember {
            PreviewView(context)
        }

        val imageCapture = remember {
            ImageCapture.Builder().build()
        }

        LaunchedEffect(Unit) {

            val cameraProvider =
                ProcessCameraProvider
                    .getInstance(context)
                    .get()

            val preview =
                Preview.Builder()
                    .build()

            preview.surfaceProvider =
                previewView.surfaceProvider

            cameraProvider.unbindAll()

            cameraProvider.bindToLifecycle(
                context as androidx.lifecycle.LifecycleOwner,
                CameraSelector.DEFAULT_BACK_CAMERA,
                preview,
                imageCapture
            )
        }

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            AndroidView(
                factory = {
                    previewView
                },
                modifier = Modifier.fillMaxSize()
            )

            Button(
                onClick = {

                    val file = File(
                        context.cacheDir,
                        "${System.currentTimeMillis()}.jpg"
                    )

                    val output =
                        ImageCapture
                            .OutputFileOptions
                            .Builder(file)
                            .build()

                    imageCapture.takePicture(
                        output,
                        ContextCompat.getMainExecutor(context),

                        object :
                            ImageCapture
                            .OnImageSavedCallback {

                            override fun onImageSaved(
                                outputFileResults:
                                ImageCapture.OutputFileResults
                            ) {

                                onImageCaptured(
                                    Uri.fromFile(file)
                                )
                            }

                            override fun onError(
                                exception:
                                ImageCaptureException
                            ) {

                            }
                        }
                    )
                },

                modifier = Modifier
                    .align(
                        Alignment.BottomCenter
                    )
                    .padding(start = 20.dp, end = 20.dp, bottom = 40.dp, top = 10.dp)
                    .fillMaxWidth()
                    .height(55.dp),

                shape = RoundedCornerShape(50.dp),

                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFFD6E685),

                        contentColor =
                            Color.Black
                    )
            ) {

                Text("Capture")
            }

            Button(
                onClick = onClose,

                modifier = Modifier
                    .align(
                        Alignment.TopEnd
                    )
                    .padding(16.dp),

                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            Color.Black,

                        contentColor =
                            Color.White
                    )
            ) {

                Text("Close")
            }
        }
    }
}