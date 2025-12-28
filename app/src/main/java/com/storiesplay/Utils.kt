package com.storiesplay

import android.widget.Toast

fun showToast(message: String) {
    Toast.makeText(App.context, message, Toast.LENGTH_SHORT).show()
}
