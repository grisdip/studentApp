package mx.edu.bachilleres.studentApp.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.widget.Button
import androidx.core.content.ContextCompat
import mx.edu.bachilleres.studentApp.R
import java.security.MessageDigest

open class Utils {

    // Hashes a plain text password with SHA-256 so we never store it in clear text.
    fun hashPassword(password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val bytes = digest.digest(password.toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { "%02x".format(it) }
    }
    // we can use this function to enable and disable the button.
    // Is necessary set the parameter Button to access to the attributes of the class
    fun enableButton(context: Context, button: Button, isEnable: Boolean, isVariant: Boolean) {
        if (isEnable) {
            button.isEnabled = true
            if (isVariant) {
                button.backgroundTintList =
                    ContextCompat.getColorStateList(context, R.color.gray_text_color)
            } else {
                button.background =
                    ContextCompat.getDrawable(context, R.drawable.gradient)
            }
        } else {
            button.isEnabled = false
            button.backgroundTintList =
                ContextCompat.getColorStateList(context, R.color.btn_disabled_color)
        }
    }

    fun createIntent(context: Context, activity: Activity) {
        val intent = Intent(context, activity::class.java)
        context.startActivity(intent)
    }
}