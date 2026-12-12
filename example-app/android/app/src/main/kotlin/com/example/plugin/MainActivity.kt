package com.example.plugin

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import com.getcapacitor.BridgeActivity

class MainActivity : BridgeActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    // Capacitor 9 enables edge-to-edge by default; the WebView manages its own insets.
    enableEdgeToEdge()
  }

}
