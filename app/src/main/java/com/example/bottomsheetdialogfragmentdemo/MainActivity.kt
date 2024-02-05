package com.example.bottomsheetdialogfragmentdemo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.bottomsheetdialogfragmentdemo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        initView()

    }

    private fun initView() {
        binding.webView.loadUrl("https://www.google.com")


        binding.btnBottomSheet.setOnClickListener {
            BottomSheetWithWebView().show(supportFragmentManager, "BottomSheet")
        }

        binding.btnBottomSheet2.setOnClickListener {
            BottomSheetScrollview().show(supportFragmentManager, "BottomSheetScrollview")
        }
    }
}