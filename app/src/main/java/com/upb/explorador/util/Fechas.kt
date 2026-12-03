package com.upb.explorador.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun ahora(): String =
    SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(Date())
