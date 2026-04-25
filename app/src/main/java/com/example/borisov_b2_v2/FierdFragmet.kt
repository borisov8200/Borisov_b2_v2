package com.example.borisov_b2_v2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class FierdFragmet : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fierd_activity, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tvResult = view.findViewById<TextView>(R.id.tvResult2)
        val btn = view.findViewById<AppCompatButton>(R.id.registerBtn)
        var resultText = arguments?.getString("result", "Нет данных")
        tvResult.text = resultText
        btn.setOnClickListener{
            parentFragmentManager.beginTransaction().replace(R.id.container, FirstFragment()).commit()
        }
    }
}