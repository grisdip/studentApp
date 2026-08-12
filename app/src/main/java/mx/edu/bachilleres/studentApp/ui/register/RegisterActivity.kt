package mx.edu.bachilleres.studentApp.ui.register

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import mx.edu.bachilleres.studentApp.R
import mx.edu.bachilleres.studentApp.data.persistent.Data
import mx.edu.bachilleres.studentApp.ui.LoginActivity
import mx.edu.bachilleres.studentApp.utils.Utils

class RegisterActivity : AppCompatActivity() {

    private lateinit var containerUsername: TextInputLayout
    private lateinit var containerPassword: TextInputLayout
    private lateinit var containerConfirmPassword: TextInputLayout
    private lateinit var txtUsername: TextInputEditText
    private lateinit var txtPassword: TextInputEditText
    private lateinit var txtConfirmPassword: TextInputEditText
    private lateinit var btnRegister: Button
    private lateinit var btnGoToLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        containerUsername = findViewById(R.id.container_registerUsername)
        containerPassword = findViewById(R.id.container_registerPassword)
        containerConfirmPassword = findViewById(R.id.container_registerConfirmPassword)
        txtUsername = findViewById(R.id.txt_registerUsername)
        txtPassword = findViewById(R.id.txt_registerPassword)
        txtConfirmPassword = findViewById(R.id.txt_registerConfirmPassword)
        btnRegister = findViewById(R.id.btn_register)
        btnGoToLogin = findViewById(R.id.btn_go_to_login)

        btnRegister.setOnClickListener { attemptRegister() }

        btnGoToLogin.setOnClickListener {
            Utils().createIntent(this@RegisterActivity, LoginActivity())
            finish()
        }
    }

    private fun attemptRegister() {
        val username = txtUsername.text.toString().trim()
        val password = txtPassword.text.toString()
        val confirmPassword = txtConfirmPassword.text.toString()

        containerUsername.error = null
        containerPassword.error = null
        containerConfirmPassword.error = null

        var isValid = true

        if (username.isEmpty()) {
            containerUsername.error = getString(R.string.err_username_required)
            isValid = false
        }

        if (password.length != 8) {
            containerPassword.error = getString(R.string.err_password_length)
            isValid = false
        }

        if (isValid && password != confirmPassword) {
            containerConfirmPassword.error = getString(R.string.err_password_mismatch)
            isValid = false
        }

        if (!isValid) return

        val hashedPassword = Utils().hashPassword(password)
        Data.shared.saveAccount(username, hashedPassword)

        Utils().createIntent(this@RegisterActivity, LoginActivity())
        finish()
    }
}