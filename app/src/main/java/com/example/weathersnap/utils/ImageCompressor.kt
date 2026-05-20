package com.example.weathersnap.utils


import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object ImageCompressor {

    fun compressImage(

        context: Context,

        imageUri: Uri

    ): Triple<String, Long, Long> {

        val inputStream =
            context.contentResolver
                .openInputStream(imageUri)

        val bitmap =
            BitmapFactory.decodeStream(
                inputStream
            )

        val originalFile =
            File(imageUri.path ?: "")

        val originalSize =
            originalFile.length()

        val compressedFile = File(

            context.cacheDir,

            "compressed_${
                System.currentTimeMillis()
            }.jpg"
        )

        val outputStream =
            FileOutputStream(compressedFile)

        bitmap.compress(

            Bitmap.CompressFormat.JPEG,

            40,

            outputStream
        )

        outputStream.flush()

        outputStream.close()

        val compressedSize =
            compressedFile.length()

        return Triple(

            compressedFile.toURI().toString(),

            originalSize,

            compressedSize
        )
    }
}