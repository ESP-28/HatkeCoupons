package com.buyhatke.coupons.util

import android.content.Context
import android.util.Log
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Writes unhandled crash stack traces to the app's external files directory. */
object CrashReporter {

    private const val TAG = "CrashReporter"
    private const val CRASH_DIR = "crashes"
    private val DATE_FORMAT = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US)

    fun install(context: Context) {
        val appContext = context.applicationContext
        val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            writeCrashLog(appContext, thread, throwable)
            defaultHandler?.uncaughtException(thread, throwable)
        }
    }

    fun hasPendingCrashLog(context: Context): Boolean =
        getCrashDir(context).listFiles()?.isNotEmpty() == true

    fun readAndClearLatestCrashLog(context: Context): String? {
        val files = getCrashDir(context).listFiles()?.sortedDescending() ?: return null
        if (files.isEmpty()) return null
        val content = files.first().readText()
        files.first().delete()
        return content
    }

    private fun writeCrashLog(context: Context, thread: Thread, throwable: Throwable) {
        try {
            val dir = getCrashDir(context)
            val fileName = "crash_${DATE_FORMAT.format(Date())}.txt"
            val file = File(dir, fileName)
            val sw = StringWriter()
            throwable.printStackTrace(PrintWriter(sw))
            file.writeText(
                "Thread: ${thread.name}\nTime: ${Date()}\n\n$sw"
            )
            Log.e(TAG, "Crash written to ${file.absolutePath}")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to write crash log", e)
        }
    }

    private fun getCrashDir(context: Context): File {
        val dir = File(context.getExternalFilesDir(null), CRASH_DIR)
        if (!dir.exists()) dir.mkdirs()
        return dir
    }
}
