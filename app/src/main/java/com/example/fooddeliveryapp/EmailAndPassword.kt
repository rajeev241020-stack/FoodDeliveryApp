package com.example.fooddeliveryapp

import com.google.firebase.auth.FirebaseAuth

class EmailAndPassword(val Auth: FirebaseAuth) {
    fun getSign_Up(credential: ArrayList<String>,callBack:()-> Unit){
        Auth.createUserWithEmailAndPassword(credential[0],credential[1]).addOnCompleteListener { task ->
            if(task.isSuccessful){
                callBack()
        }
        }
    }
    fun getSign_In(Set: ArrayList<String>, callBack:()-> Unit){
        Auth.signInWithEmailAndPassword(Set[0],Set[1]).addOnCompleteListener { task ->
            if(task.isSuccessful){
                callBack()
            }
        }
    }
    fun setForget_Password(email: String,callback:()-> Unit){
        Auth.sendPasswordResetEmail(email).addOnCompleteListener { task ->
            if (task.isSuccessful){
                callback()
            }
        }
    }
}