package com.example.borisov_b2_v2

import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar

class FirstFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.first_activity, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val etpassword = view.findViewById<EditText>(R.id.etPassword)
        val btn = view.findViewById<AppCompatButton>(R.id.regBtn)
        val prefs = requireActivity().getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
        etLogin.setText(prefs.getString("login", ""))
        etpassword.setText(prefs.getString("password", ""))
        btn.setOnClickListener{
            val login = etLogin.text.toString().trim()
            val password = etpassword.text.toString().trim()
            if (login.isEmpty() || password.isEmpty()){
                Snackbar.make(it, "введите логин или пароль", Snackbar.LENGTH_SHORT).show()
            }
            else if(login == "ects" && password == "ects2026"){
                prefs.edit().putString("login", login).putString("password", password).apply()
                parentFragmentManager.beginTransaction().replace(R.id.container, SecondFragment()).commit()
            }
            else{
                Snackbar.make(it, "неверный логин или пароль", Snackbar.LENGTH_SHORT).show()
            }
        }

    }
}