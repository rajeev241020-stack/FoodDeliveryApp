package com.example.fooddeliveryapp.Fragment


import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.credentials.Credential
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.widget.ViewPager2
import com.example.fooddeliveryapp.Launch_Screen
import com.example.fooddeliveryapp.Launch_welocome_Screen
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.ViewPager_Adapter
import com.example.fooddeliveryapp.databinding.FragmentSignInBinding
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch


class Sign_In_Fragment : Fragment() {

private var binding: FragmentSignInBinding?=null
    private lateinit var credentialManager: CredentialManager
    private val  firebaseAuth: FirebaseAuth by lazy {
        Firebase.auth
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentSignInBinding.inflate(inflater,container,false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding?.backArrow?.setOnClickListener {
            requireActivity().onBackPressed()
        }
        credentialManager = CredentialManager.create(requireContext())

        binding?.confirmButtonLogInWithGoogle?.setOnClickListener {
            getSignInOption()
        }
    }
    fun getSignInOption(){
        val options= GetGoogleIdOption.Builder()
            .setServerClientId(getString(R.string.web_clint))
            .setFilterByAuthorizedAccounts(true)
            .build()
        val request= GetCredentialRequest.Builder()
            .addCredentialOption(options).build()
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val result=credentialManager.getCredential(context=requireContext(),request=request)
                handleSignin(result)
            }catch (e: Exception){
                Toast.makeText(requireContext(),e.message, Toast.LENGTH_LONG).show()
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
            parentFragmentManager.beginTransaction().replace(R.id.signIn_loh_in,
                Fragment_viewpager2()).addToBackStack(null).commit()

        }
    }

    override fun onStart() {
        super.onStart()
        val currentUser: FirebaseUser?=firebaseAuth.currentUser
        if(currentUser!=null){
            parentFragmentManager.beginTransaction().replace(R.id.signIn_loh_in,
                Fragment_viewpager2()).addToBackStack(null).commit()

        }
    }

}