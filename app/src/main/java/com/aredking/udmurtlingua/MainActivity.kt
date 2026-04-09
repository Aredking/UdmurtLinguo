package com.aredking.udmurtlingua

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.aredking.udmurtlingua.api.data.RetrofitClient
import com.aredking.udmurtlingua.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.getDataBtn.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val users = RetrofitClient.instance.getUsers()
                    // Здесь вы можете обновить UI, например:
                    binding.dataTxt.text = ""
                    users.forEach { user ->
                        binding.dataTxt.append(user.toString() + "\n")
                    }

                } catch (e: Exception) {
                    // Обработка ошибок (сервер выключен, нет интернета)
                    e.printStackTrace()
                }
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}