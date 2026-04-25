package com.example.borisov_b2_v2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class SecondFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.second_activity, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val etEnterNum = view.findViewById<EditText>(R.id.etEnterNum)
        val spinner1 = view.findViewById<Spinner>(R.id.spinner1)
        val spinner2 = view.findViewById<Spinner>(R.id.spinner2)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)
        val btn = view.findViewById<AppCompatButton>(R.id.btn)

        val units = arrayOf("Байт", "Килобайт", "Мегабайт", "Гигабайт")

        val adapter1 =  ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, units)
        adapter1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner1.adapter = adapter1

        val adapter2 =  ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, units)
        adapter2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner2.adapter = adapter2

        btn.setOnClickListener{
            val numStr = etEnterNum.text.toString()
            if (numStr.isEmpty()){
                Toast.makeText(requireContext(), "Введите число", Toast.LENGTH_SHORT).show()
            }
            val num = numStr.toDoubleOrNull()
            if (num == null){
                Toast.makeText(requireContext(), "Введите значение", Toast.LENGTH_SHORT).show()
            }
            else{
                val position1 = spinner1.selectedItemPosition
                val result = when(position1){
                    0-> num
                    1-> num * 1024
                    2-> num * 1024 * 1024
                    3-> num * 1024 * 1024 * 1024
                    else-> num
                }

                val position2 = spinner2.selectedItemPosition
                val result2 = when(position2){
                    0-> result
                    1-> result / 1024
                    2-> result / (1024 * 1024)
                    3-> result / (1024 * 1024 * 1024)
                    else-> result
                }
                val resultText = "%.2f".format(result2)
                tvResult.text = resultText
                val bundle = Bundle()
                bundle.putString("result", resultText)
                val fierdFragment = FierdFragmet()
                fierdFragment.arguments = bundle
                parentFragmentManager.beginTransaction().replace(R.id.container, fierdFragment).addToBackStack(null).commit()
            }

        }
    }
}