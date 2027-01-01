package com.ffantiban.panel
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(28,36,28,36) }
  root.addView(TextView(this).apply { text = "FF AntiBan Panel"; textSize = 26f; gravity = Gravity.CENTER })
  root.addView(TextView(this).apply { text = "Safe gaming setup and practice tools only. Does not modify Free Fire or provide cheats."; textSize = 15f; gravity = Gravity.CENTER; setPadding(0,18,0,22) })
  root.addView(Button(this).apply { text = "Enable floating panel"; setOnClickListener {
   if (!Settings.canDrawOverlays(this@MainActivity)) startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
   else { startService(Intent(this@MainActivity, OverlayService::class.java)); finish() }
  } })
  setContentView(root)
 }
}
