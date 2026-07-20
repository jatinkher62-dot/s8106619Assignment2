package com.example.fitnessappnew

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.fitnessappnew.ui.login.LoginViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Login screen for the NIT3213 final assessment.
 *
 * The Activity is responsible only for displaying the interface,
 * reading user input and observing the LoginViewModel.
 */
@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private val viewModel: LoginViewModel by viewModels()

    private lateinit var usernameInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var errorText: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        initialiseViews()
        prefillStudentCredentials()
        configureLoginButton()
        observeViewModel()
    }

    /**
     * Connects the Kotlin properties to the XML views.
     */
    private fun initialiseViews() {
        usernameInput = findViewById(R.id.etUsername)
        passwordInput = findViewById(R.id.etPassword)
        loginButton = findViewById(R.id.btnGetStarted)
        errorText = findViewById(R.id.tvLoginError)
        progressBar = findViewById(R.id.loginProgressBar)
    }

    /**
     * Prefills the updated credentials provided by the lecturer.
     *
     * Username = student ID
     * Password = student's first name
     */
    private fun prefillStudentCredentials() {
        usernameInput.setText("s8106619")
        passwordInput.setText("Jatin")
    }

    /**
     * Sends the values to the ViewModel when Login is pressed.
     */
    private fun configureLoginButton() {
        loginButton.setOnClickListener {
            errorText.visibility = View.GONE

            viewModel.login(
                username = usernameInput.text.toString(),
                password = passwordInput.text.toString()
            )
        }
    }

    /**
     * Observes loading, error and successful authentication states.
     */
    private fun observeViewModel() {

        viewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility =
                if (isLoading) View.VISIBLE else View.GONE

            loginButton.isEnabled = !isLoading

            loginButton.text =
                if (isLoading) "Logging in..." else "Login"
        }

        viewModel.errorMessage.observe(this) { message ->
            if (message.isNullOrBlank()) {
                errorText.visibility = View.GONE
            } else {
                errorText.text = message
                errorText.visibility = View.VISIBLE
            }
        }

        viewModel.loginSuccess.observe(this) { keypass ->
            if (!keypass.isNullOrBlank()) {
                openDashboard(keypass)
                viewModel.clearLoginSuccess()
            }
        }
    }

    /**
     * Opens the Dashboard and passes the API keypass.
     */
    private fun openDashboard(keypass: String) {
        val intent = Intent(this, HomeActivity::class.java).apply {
            putExtra(EXTRA_KEYPASS, keypass)
        }

        startActivity(intent)

        // Prevents the Back button from returning to the authenticated login screen.
        finish()
    }

    companion object {
        const val EXTRA_KEYPASS = "extra_keypass"
    }
}