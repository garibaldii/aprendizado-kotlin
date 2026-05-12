package com.example.relativelayout

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.relativelayout.databinding.ActivityRelativeLayoutBinding
import com.example.relativelayout.utils.AppConstants

class RelativeLayout : AppCompatActivity() {

    lateinit var binding: ActivityRelativeLayoutBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        binding = ActivityRelativeLayoutBinding.inflate(layoutInflater)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left + binding.root.paddingLeft,
                systemBars.top,
                systemBars.right + binding.root.paddingRight,
                systemBars.bottom
            )
            insets
        }

        getUsername()
    }


    private fun getUsername(){
        intent.extras?.let {
            val fullName = "${it.getString(AppConstants.NAME)} ${it.getString(AppConstants.SURNAME)}"

            binding.textviewUsername.text = getString(R.string.welcome_user, fullName)
        }
    }
}