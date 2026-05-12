package com.example.relativelayout

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.relativelayout.business.UserBusiness
import com.example.relativelayout.databinding.ActivityMainBinding
import com.example.relativelayout.utils.AppConstants


class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var binding: ActivityMainBinding

    val userBusiness = UserBusiness()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.buttonLogin.setOnClickListener(this)

    }

    override fun onClick(v: View) {
        if(v.id == R.id.button_login){
            val name = binding.edittextName.text.toString()
            val surname = binding.edittextSurname.text.toString()

            if(userBusiness.checkCredentials(name, surname)){
                val bundle = Bundle()
                bundle.putString(AppConstants.Companion.NAME, name)
                bundle.putString(AppConstants.Companion.SURNAME, surname)

                val intent = Intent(this, RelativeLayout::class.java)
                intent.putExtras(bundle)

                startActivity(intent)

            } else {
                Toast.makeText(this, R.string.data_validation, Toast.LENGTH_SHORT)
            }
        }
    }
}





















