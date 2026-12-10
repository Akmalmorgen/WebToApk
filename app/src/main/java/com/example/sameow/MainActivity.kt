package com.example.sameow

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Получаем ссылку, которую мы вводим при сборке в GitHub
        val url = getString(R.string.website_url)

        // Настраиваем открытие в настоящем Chrome
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(false)          // Убираем заголовок сверху
            .setUrlBarHidingEnabled(true) // Скрываем адресную строку при прокрутке вниз
            .build()

        // Запускаем сайт в настоящем браузере Chrome
        customTabsIntent.launchUrl(this, Uri.parse(url))
        
        // Закрываем пустое окно приложения, чтобы оно не висело в памяти
        finish() 
    }
}
