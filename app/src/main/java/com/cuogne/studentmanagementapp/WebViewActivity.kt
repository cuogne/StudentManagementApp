package com.cuogne.studentmanagementapp

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WebViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_web_view)

        // find id
        val webView = findViewById<WebView>(R.id.webView)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // get data from intent
        val intent = intent
        val name = intent.getStringExtra("name")
        val birthday = intent.getStringExtra("birthday")
        val idClass = intent.getStringExtra("class")
        val gender = intent.getStringExtra("gender")

        // set webview
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = MyWebViewClient(name, birthday, idClass, gender)
        webView.loadUrl("file:///android_asset/information.html")


        // btn back
        btnBack.setOnClickListener {
            finish()
        }
    }

    private inner class MyWebViewClient(val name: String?, val birthday: String?, val idClass: String?, val gender: String?) : WebViewClient(){
        override fun onPageFinished(view: WebView?, url: String?) {
            super.onPageFinished(view, url)

            val js = "javascript:loadInfoStudent('$name', '$birthday', '$idClass', '$gender')"

            view?.evaluateJavascript(js, null)
        }
    }
}