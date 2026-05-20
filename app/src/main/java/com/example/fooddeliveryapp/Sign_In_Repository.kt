package com.example.fooddeliveryapp

import com.example.fooddeliveryapp.databinding.ActivityLogInPageActivityBinding

class Sign_In_Repository(val binding: ActivityLogInPageActivityBinding){
    fun setSign_In(): ArrayList<String>{
        val email=binding.emailNumber.text.toString()
        val password=binding.passwordEdit.text.toString()

        if(!email.matches(Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}\$"))){

            binding.emailNumber.error="invalid Email"
        }
        if (!password.matches(Regex("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*\\W)(?!.* ).{8,16}$"))){
            binding.passwordToggle.isPasswordVisibilityToggleEnabled=false
            binding.passwordEdit.error="invalid password"

        }
        return arrayListOf(email,password)
    }


}