package com.matheus.primeiroprojeto.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.matheus.primeiroprojeto.utils.AppConstants
import com.matheus.primeiroprojeto.R
import com.matheus.primeiroprojeto.business.UserBusiness
import com.matheus.primeiroprojeto.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var binding:ActivityMainBinding
    private val userBusiness = UserBusiness()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left + binding.main.paddingStart,
                systemBars.top,
                systemBars.right + binding.main.paddingEnd,
                systemBars.bottom
            )
            insets
        }


        binding.buttonLogin.setOnClickListener(this)
        binding.buttonRegister.setOnClickListener(this)
    }

    override fun onClick(v: View) {
        if(v.id == R.id.button_login){
            val email = binding.edittextEmail.text.toString()
            val password = binding.edittextPassword.text.toString()

            if(userBusiness.checkCredentials(email, password)){
                val bundle = Bundle()
                bundle.putString(AppConstants.Companion.EMAIL, email)

                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtras(bundle)

                startActivity(intent)

            } else
                Toast.makeText(this, R.string.data_validation, Toast.LENGTH_SHORT)


        } else if (v.id == R.id.button_register){

        }
    }


}