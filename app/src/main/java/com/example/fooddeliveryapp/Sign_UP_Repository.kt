package com.example.fooddeliveryapp

import com.example.fooddeliveryapp.databinding.ActivitySignUpBinding

class Sign_UP_Repository(val binding: ActivitySignUpBinding) {
    fun  getSignUpRepository(): DataList{
        val fullname=binding.fullName.text.toString()
        val passwords=binding.passwordEdit.text.toString()
        val emails=binding.email.text.toString()
        val numbers=binding.number.text.toString()
        val dob=binding.dateOfBirth.text.toString()


        if (!fullname.matches(Regex("^[a-zA-Z]+(?:[-'_\\s][a-zA-Z]+)*$"))) {
            binding.fullName.error = "invalid FullName"
        }

        if (!emails.matches(Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"))) {
            binding.email.error = "invalid UserName"

        }
        if (!numbers.matches(Regex("^(\\()?\\d{3}(\\))?[-.\\s]?\\d{3}[-.\\s]?\\d{4}$"))) {
            binding.number.error = "invalid phone number"

        }
        if(!passwords.matches(Regex("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*\\W)(?!.* ).{8,16}$")))
        { binding.passwordToggleSingUp.isPasswordVisibilityToggleEnabled=false
            binding.passwordEdit.error="invalid password"
        }
        return DataList(Email=emails, Password = passwords, Number = numbers, full_Name = fullname, Date_Of_Birth = dob)
    }
}