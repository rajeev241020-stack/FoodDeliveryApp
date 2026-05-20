package com.example.fooddeliveryapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.BinderThread
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.fooddeliveryapp.Fragment.Fragment_viewpager2
import com.example.fooddeliveryapp.databinding.ActivityMainBinding
import com.example.fooddeliveryapp.databinding.FragmentSignInBinding
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var credentialManager: CredentialManager
    private val firebaseAuth: FirebaseAuth by lazy {
        Firebase.auth
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        credentialManager = CredentialManager.create(this@MainActivity)
                binding.logIn.setOnClickListener {
                    getSignInOption()
                }
            }
            fun getSignInOption(){
                val options= GetGoogleIdOption.Builder()
                    .setServerClientId(getString(R.string.web_clint))
                    .setFilterByAuthorizedAccounts(false)
                    .build()
                val request= GetCredentialRequest.Builder()
                    .addCredentialOption(options).build()
               lifecycleScope.launch {
                    try {
                        val result=credentialManager.getCredential(context=this@MainActivity,request=request)
                        handleSignin(result)
                    }catch (e: Exception){
                        Toast.makeText(this@MainActivity,e.message, Toast.LENGTH_LONG).show()
                    }
                }
            }
            fun handleSignin(result: GetCredentialResponse){
                val credential=result.credential
                if(credential is CustomCredential && credential.type== GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL){
                    val googleIdTokenCredential= GoogleIdTokenCredential.createFrom(credential.data)
                    getSignIn(googleIdTokenCredential.idToken)
                }
            }
            fun getSignIn(idToken: String){
                val credentials =GoogleAuthProvider.getCredential(idToken,null)
                firebaseAuth.signInWithCredential(credentials).addOnCompleteListener{
                 supportFragmentManager.beginTransaction().replace(R.id.signIn_loh,
                        Fragment_viewpager2()).addToBackStack(null).commit()

                }
            }

            override fun onStart() {
                super.onStart()
                val currentUser: FirebaseUser?=firebaseAuth.currentUser
                if(currentUser!=null){
                   supportFragmentManager.beginTransaction().replace(R.id.signIn_loh,
                        Fragment_viewpager2()).addToBackStack(null).commit()

                }
            }


}