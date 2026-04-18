package com.devraul.numberrandom

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.devraul.numberrandom.databinding.ActivityStartBinding

class StartActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityStartBinding
    private lateinit var preferences: SecurityPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityStartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferences = SecurityPreferences(this)

        binding.buttonStart.setOnClickListener(this)
    }

    override fun onClick(v: View) {

        if(v.id == R.id.buttonStart){
            saveName()
        }

    }

    private fun saveName(){

        val name = binding.editName.text.toString()

        preferences.storeString("USER_NAME", name)

        startActivity(Intent(this, MainActivity::class.java))
    }
}