package mx.edu.bachilleres.studentApp.ui

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import mx.edu.bachilleres.studentApp.R
import mx.edu.bachilleres.studentApp.utils.Utils
import java.util.concurrent.TimeUnit

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    lateinit var timer: CountDownTimer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        hideSplash()
    }

    private fun hideSplash() {
        timer = object : CountDownTimer(5000, 1) {
            override fun onTick(millisUntilFinished: Long) {
                 val seconds = String.format(
                    "%02d:%02ds",
                    TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished),
                    TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) -
                            TimeUnit.MINUTES.toSeconds(
                                TimeUnit.MILLISECONDS.toMinutes(
                                    millisUntilFinished
                                )
                            )
                )
            }

            override fun onFinish() {
                timer.cancel()
                Utils().createIntent(this@SplashActivity, LoginActivity())
                finish()
            }
        }
        timer.start()
    }
}