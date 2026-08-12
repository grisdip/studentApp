package mx.edu.bachilleres.studentApp.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import mx.edu.bachilleres.studentApp.R
import mx.edu.bachilleres.studentApp.data.persistent.Data
import mx.edu.bachilleres.studentApp.ui.home.HomeActivity
import mx.edu.bachilleres.studentApp.ui.register.RegisterActivity
import mx.edu.bachilleres.studentApp.utils.Utils

class LoginActivity : AppCompatActivity() {

    lateinit var btnLogin: Button
    lateinit var txtPassword: TextInputEditText
    lateinit var containerPassword: TextInputLayout
    lateinit var txtUsername: TextInputEditText
    lateinit var containerUsername: TextInputLayout
    lateinit var btnGoToRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        containerUsername   = findViewById(R.id.container_loginUsername)
        containerPassword   = findViewById(R.id.container_loginPassword)
        txtPassword         = findViewById(R.id.txt_loginPassword)
        txtUsername         = findViewById(R.id.txt_loginUsername)
        btnLogin            = findViewById(R.id.btn_login)
        btnGoToRegister     = findViewById(R.id.btn_go_to_register)

        // The login button stays enabled; validation errors show inline on submit.
        Utils().enableButton(this@LoginActivity, btnLogin, isEnable = true, isVariant = false)

        txtPassword.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                if (txtPassword.text!!.length == 8) {
                    containerPassword.error = null
                }
            }
        })

        btnLogin.setOnClickListener { attemptLogin() }

        btnGoToRegister.setOnClickListener {
            Utils().createIntent(this@LoginActivity, RegisterActivity())
            finish()
        }
    }

    private fun attemptLogin() {
        val username = txtUsername.text.toString().trim()
        val password = txtPassword.text.toString()

        containerUsername.error = null
        containerPassword.error = null

        if (!Data.shared.hasAccount) {
            containerUsername.error = getString(R.string.err_no_account)
            return
        }

        if (username.isEmpty()) {
            containerUsername.error = getString(R.string.err_username_required)
            return
        }

        if (password.length != 8) {
            containerPassword.error = getString(R.string.err_password_length)
            return
        }

        val hashedPassword = Utils().hashPassword(password)
        val credentialsMatch = username == Data.shared.username &&
                hashedPassword == Data.shared.password

        if (!credentialsMatch) {
            containerPassword.error = getString(R.string.err_invalid_credentials)
            return
        }

        Utils().createIntent(this@LoginActivity, HomeActivity())
        finish()
    }
}