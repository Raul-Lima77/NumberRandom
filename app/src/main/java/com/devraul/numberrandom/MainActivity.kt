package com.devraul.numberrandom

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.devraul.numberrandom.databinding.ActivityMainBinding
import kotlin.random.Random

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var preferences: SecurityPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferences = SecurityPreferences(this)

        showUserName()

        binding.buttonRandom.setOnClickListener(this)
    }

    private fun showUserName(){

        val name = preferences.getString("USER_NAME")

        binding.textName.text = "Olá, $name"
    }

    override fun onClick(v: View) {

        if(v.id == R.id.buttonRandom){
            generateNumber()
        }

    }

    private fun generateNumber(){

        val maxValue = binding.editNumber.text.toString().toInt()

        val randomNumber = Random.nextInt(0, maxValue + 1)

        val number = randomNumber.toString()

        binding.textResult.text = "Resultado: $number"
    }
}