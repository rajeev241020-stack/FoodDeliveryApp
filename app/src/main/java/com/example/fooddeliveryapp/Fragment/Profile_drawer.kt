package com.example.fooddeliveryapp.Fragment

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import com.example.fooddeliveryapp.ListAdapter
import com.example.fooddeliveryapp.Log_In_Page_Activity
import com.example.fooddeliveryapp.Menu_data
import com.example.fooddeliveryapp.R
import com.example.fooddeliveryapp.databinding.FragmentNotification1Binding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class Profile_drawer : Fragment() {
    private lateinit var Auth: FirebaseAuth
    private lateinit var Credential: CredentialManager
    private lateinit var binding: FragmentNotification1Binding

    val ListS=arrayListOf<Menu_data>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

     binding= FragmentNotification1Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

          initialization()
        ListS.add(Menu_data(R.drawable.order, "My Order"))
        ListS.add(Menu_data(R.drawable.profile_new, "My Profile"))
        ListS.add(Menu_data(R.drawable.location, "Delivery Address"))
        ListS.add(Menu_data(R.drawable.card_icon, "Payment Methods"))
        ListS.add(Menu_data(R.drawable.phone, "Contacts Us"))
        ListS.add(Menu_data(R.drawable.message, "Help & FAQs"))
        ListS.add(Menu_data(R.drawable.setting, "Settings"))

        val ListAapter = ListAdapter(requireContext(), ListS)
        binding.listView.adapter = ListAapter
        binding.name.setOnClickListener {
            val dialog = AlertDialog.Builder(requireContext())
            dialog.setIcon(R.drawable.outline_bus_alert_24)
            dialog.setTitle("Log out")
            dialog.setMessage("log out your account")
            dialog.setCancelable(true)
            dialog.setPositiveButton("Log out", object : DialogInterface.OnClickListener {
                override fun onClick(dialog: DialogInterface?, which: Int) {
                    CoroutineScope(Dispatchers.Main).launch {
                        try {
                            val clear = ClearCredentialStateRequest()
                            Credential.clearCredentialState(clear)
                            Auth.signOut()
                            val intent =
                                Intent(requireContext(), Log_In_Page_Activity::class.java)
                            intent.flags = Intent.FLAG_ACTIVITY_TASK_ON_HOME
                            requireActivity().finish()
                        } catch (e: Exception) {
                            Toast.makeText(requireContext(), e.message, Toast.LENGTH_LONG).show()
                        }
                    }
                    dialog?.dismiss()
                }
            })
            dialog.setNeutralButton("Cancel", object : DialogInterface.OnClickListener {
                override fun onClick(dialog: DialogInterface?, which: Int) {
                    Toast.makeText(requireContext(), "cancel", Toast.LENGTH_LONG).show()
                }
            })
            dialog.show()
        }
        binding.gimelLogIn.text = Auth.currentUser?.email
//        binding.profile.setOnClickListener {
//            if (checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
//                registerPhoto.launch(null)
//            } else {
//                request.launch(Manifest.permission.CAMERA)
//            }
//        }

    }



private fun initialization(){
    Auth= Firebase.auth
    Credential= CredentialManager.create(requireContext())
}

////private fun getSystem(){
////    val intent=Intent(Intent.ACTION_GET_CONTENT)
////    intent.type="image/*"
////    intent.addCategory(Intent.CATEGORY_OPENABLE)
////    startActivityForResult(intent,Request)
////}
////
////override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
////    super.onActivityResult(requestCode, resultCode, data)
////    if(requestCode==Request && resultCode==RESULT_OK){
////        val data=data?.data
////        binding.listViews.profile.setImageURI(data)
////    }
////}
////companion object{
////    const val Request=101
////}
////val registerImage=registerForActivityResult(ActivityResultContracts.GetContent()){
////        result ->
////    if(result!=null){
////        binding.listViews.profile.setImageURI(result)
////    }
////}
//val registerPhoto=registerForActivityResult(ActivityResultContracts.TakePicturePreview()){
//        idGrand->
//    if(idGrand!=null){
//        binding.listViews.profile.setImageBitmap(idGrand)
//    }
//}
//val request=registerForActivityResult(ActivityResultContracts.RequestPermission()){
//        result->
//    registerPhoto.launch(null)
//}

}
