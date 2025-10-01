package edu.iesam.loginplayground.feature.login.presentation

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.iesam.loginplayground.R
import edu.iesam.loginplayground.feature.login.domain.ErrorApp
import edu.iesam.loginplayground.feature.login.domain.SignInUseCase
import edu.iesam.loginplayground.feature.login.domain.User
import java.util.ArrayList

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        test()
    }

    fun test() {
        val signInUseCase = SignInUseCase()
        val userResult = signInUseCase.invoke("asd", "asd")
        userResult.fold(
            {
                user -> isLoginSuccess(user)
            },
            {
                errorApp -> isFailure(errorApp as ErrorApp)}
        )

    }

    fun isLoginSuccess(user: User){
        //código si todo ha ido bien
    }

    fun isFailure(errorApp: ErrorApp){
        //código si ha ido mal
        errorApp as ErrorApp.PasswordError
    }

}