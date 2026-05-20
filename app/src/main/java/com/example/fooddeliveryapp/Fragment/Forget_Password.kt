package com.example.fooddeliveryapp.Fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.fooddeliveryapp.EmailAndPassword
import com.example.fooddeliveryapp.Log_In_Page_Activity
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.databinding.FragmentForgetPasswordBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth


class Forget_Password : Fragment() {

private var binding: FragmentForgetPasswordBinding?=null
    private lateinit var FirebaseAuths: EmailAndPassword
    private lateinit var Auth: FirebaseAuth
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

      binding= FragmentForgetPasswordBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initialization()

        binding?.createNewPassword?.setOnClickListener {

            val RealPassword = binding?.firstPassword?.text.toString()
            val ConfirmPassword = binding?.ConfirmPassword?.text.toString()

            if (RealPassword.isEmpty() || ConfirmPassword.isEmpty()) {
                Toast.makeText(requireContext(), "Set the details", Toast.LENGTH_LONG).show()
            } else if (RealPassword != ConfirmPassword) {
                Toast.makeText(requireContext(), "Enter the same password", Toast.LENGTH_LONG).show()
            } else {
                FirebaseAuths.setForget_Password(email = RealPassword) {
                    startActivity(Intent(requireContext(), Log_In_Page_Activity::class.java))
                    requireActivity().finish()
                }
            }
        }

    }
    private fun initialization(){
        FirebaseAuths= EmailAndPassword(Firebase.auth)
        Auth= Firebase.auth
    }
}