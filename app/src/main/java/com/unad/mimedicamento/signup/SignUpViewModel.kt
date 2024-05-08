package com.unad.mimedicamento.signup

import android.util.Log
import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.auth.userProfileChangeRequest

open class SignUpViewModel : ViewModel() {

    private var auth: FirebaseAuth = Firebase.auth

    private val _email = MutableLiveData<String>()
    val email: LiveData<String> = _email

    private val _name = MutableLiveData<String>()
    val name: LiveData<String> = _name

    private val _password = MutableLiveData<String>()
    val password: LiveData<String> = _password

    private val _isButtonEnable = MutableLiveData<Boolean>()
    val isButtonEnable: LiveData<Boolean> = _isButtonEnable

    fun onRegisterChanged(email: String, password: String, name: String) {
        _email.value = email
        _password.value = password
        _name.value = name
        _isButtonEnable.value = enableButton(email, password, name)
    }

    fun enableButton(email: String, password: String, name: String) =
        Patterns.EMAIL_ADDRESS.matcher(email).matches() && password.length > 6 && name.length > 3

    fun signUpUser(home: () -> Unit) {
        _isButtonEnable.value = false
        auth.createUserWithEmailAndPassword(_email.value!!, _password.value!!)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val firebaseUser = auth.currentUser
                    val profileUpdates = userProfileChangeRequest {
                        displayName = _name.value
                    }
                    firebaseUser?.updateProfile(profileUpdates)
                        ?.addOnCompleteListener { profileTask ->
                            if (profileTask.isSuccessful) {
                                Log.d("SignUp", "User profile updated.")
                                home()
                            } else {
                                Log.e("SignUp", "Error updating profile: ${profileTask.exception}")
                            }
                        }
                } else {
                    Log.e("SignUp", "createUserWithEmailAndPassword failed: ${task.exception}")
                }
            }
    }

}