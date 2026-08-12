package mx.edu.bachilleres.studentApp.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import mx.edu.bachilleres.studentApp.R
import mx.edu.bachilleres.studentApp.data.persistent.Data
import mx.edu.bachilleres.studentApp.ui.home.HomeActivity
import mx.edu.bachilleres.studentApp.utils.Utils

class LoginActivity : AppCompatActivity() {

    lateinit var btnLogin: Button
    lateinit var txtPassword: TextInputEditText
    lateinit var containerPassword: TextInputLayout
    lateinit var txtUsername: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        containerPassword   = findViewById(R.id.container_loginPassword)
        txtPassword         = findViewById(R.id.txt_loginPassword)
        txtUsername         = findViewById(R.id.txt_loginUsername)
        btnLogin            = findViewById(R.id.btn_login)


        txtPassword.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                if (txtPassword.text!!.length == 8) {
                    containerPassword.error = null
                    Utils().enableButton(
                        this@LoginActivity, btnLogin,
                        isEnable = true,
                        isVariant = false
                    )
                } else {
                    containerPassword.error = "La contraseña es de 8 dígitos"
                }
            }
        })

        btnLogin.setOnClickListener {
            Data.shared.password = txtPassword.text.toString()
            Utils().createIntent(this@LoginActivity, HomeActivity())
            finish()
        }
    }
}