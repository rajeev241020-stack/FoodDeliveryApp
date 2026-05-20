package com.example.fooddeliveryapp

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.lifecycle.LifecycleCoroutineScope
import com.example.fooddeliveryapp.Fragment.Forget_Password
import com.example.fooddeliveryapp.Fragment.Fragment_viewpager2
import com.example.fooddeliveryapp.databinding.ActivityLogInPageActivityBinding
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class Log_In_Page_Activity : AppCompatActivity() {
    private lateinit var binding: ActivityLogInPageActivityBinding
    private lateinit var Authentication: FirebaseAuth
    private lateinit var database: DatabaseReference
    private lateinit var repository: Sign_In_Repository
    private lateinit var Credential: EmailAndPassword
    private lateinit var credentialManager: CredentialManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityLogInPageActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initialization()
binding.logIn.setOnClickListener {
    val data=repository.setSign_In()
    if (data[0].isEmpty() || data[1].isEmpty()) {
        Toast.makeText(this@Log_In_Page_Activity, "enter the data is not valid", Toast.LENGTH_LONG).show()
        binding.passwordToggle.isPasswordVisibilityToggleEnabled=false
    } else {
        Credential.getSign_In(arrayListOf(data[0], data[1])) {
            android.util.Log.d("LOGIN_TEST", "Login success")
           startActivity(Intent(this@Log_In_Page_Activity, Home_Activity::class.java))
            finish()
        }
    }
}
        binding.forgetPassword.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.log_in_container,
                Forget_Password()).addToBackStack(null).commit()

        }
        binding.gmailLogIn.setOnClickListener {
            getSignInwithGoogle()
        }
binding.SignUp.setOnClickListener {
    startActivity(Intent(this@Log_In_Page_Activity, Sign_Up_Activity::class.java))
    finish()
}

    }
    private fun getSignInwithGoogle(){
        val options= GetGoogleIdOption.Builder()
            .setServerClientId(getString(R.string.web_clint))
            .setFilterByAuthorizedAccounts(false)
            .build()
        val request= GetCredentialRequest.Builder()
            .addCredentialOption(options).build()
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val result=credentialManager.getCredential(context = this@Log_In_Page_Activity,request=request)
                HandelSignIn(result)
            }catch (e: Exception){
                Toast.makeText(this@Log_In_Page_Activity,e.message, Toast.LENGTH_LONG).show()
            }
        }
    }
    private fun HandelSignIn(result: GetCredentialResponse){
        val Credentials=result.credential
        if(Credentials is CustomCredential && Credentials.type== GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL){
            val googleIdTokenCredential= GoogleIdTokenCredential.createFrom(Credentials.data)
            getSignInCredential(googleIdTokenCredential.idToken)
        }
    }
    private fun getSignInCredential(idToken: String){
        val credential= GoogleAuthProvider.getCredential(idToken,null)
        Authentication.signInWithCredential(credential).addOnCompleteListener (this){
            task -> if(task.isSuccessful){
            startActivity(Intent(this@Log_In_Page_Activity, Home_Activity::class.java))
            finish()
        }
        }
    }
    private fun initialization(){
        database= FirebaseDatabase.getInstance().getReference("users")
        Authentication= Firebase.auth
        repository= Sign_In_Repository(binding)
        Credential= EmailAndPassword(Firebase.auth)
        credentialManager= CredentialManager.create(this@Log_In_Page_Activity)
    }

    override fun onStart() {
        super.onStart()
        val currentUser: FirebaseUser? = Credential.Auth.currentUser
        if (currentUser != null) {
           startActivity(Intent(this@Log_In_Page_Activity, Home_Activity::class.java))
            finish()
        }
    }

}