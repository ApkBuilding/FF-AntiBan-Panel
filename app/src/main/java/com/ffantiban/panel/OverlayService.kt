package com.ffantiban.panel
import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
class OverlayService : Service() {
 private lateinit var wm: WindowManager
 private var bubble: TextView? = null
 private var panel: LinearLayout? = null
 private val enabled = mutableMapOf<String, Boolean>()
 override fun onBind(intent: Intent?): IBinder? = null
 override fun onCreate() {
  super.onCreate()
  wm = getSystemService(WINDOW_SERVICE) as WindowManager
  val b = TextView(this).apply { text = "FF"; textSize = 16f; setTextColor(Color.WHITE); gravity = Gravity.CENTER; setBackgroundColor(Color.rgb(25,95,55)); setPadding(18,14,18,14); setOnClickListener { if (panel == null) showPanel() else closePanel() } }
  bubble = b
  wm.addView(b, WindowManager.LayoutParams(-2,-2,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT).apply { gravity = Gravity.TOP or Gravity.END; x=18; y=180 })
 }
 private fun showPanel() {
  val box = LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(22,18,22,18); setBackgroundColor(Color.rgb(24,27,32)) }
  box.addView(TextView(this).apply { text="FF AntiBan Panel"; textSize=20f; typeface=Typeface.DEFAULT_BOLD; setTextColor(Color.WHITE) })
  box.addView(TextView(this).apply { text="Practice/configuration helpers • No game modification"; textSize=12f; setTextColor(Color.LTGRAY); setPadding(0,4,0,12) })
  listOf("Sensitivity notes","Headshot practice","Aim drill timer","HUD layout guide","FPS optimization tips").forEach { name ->
   val row=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL; gravity=Gravity.CENTER_VERTICAL }
   row.addView(TextView(this).apply { text=name; textSize=15f; setTextColor(Color.WHITE) },LinearLayout.LayoutParams(0,-2,1f))
   row.addView(Button(this).apply { text=if(enabled[name]==true) "ON" else "OFF"; setOnClickListener { val v=enabled[name]!=true; enabled[name]=v; text=if(v) "ON" else "OFF"; Toast.makeText(this@OverlayService,name+" "+(if(v) "enabled" else "disabled"),Toast.LENGTH_SHORT).show() } })
   box.addView(row)
  }
  box.addView(Button(this).apply { text="Close"; setOnClickListener { closePanel() } })
  panel=box
  wm.addView(box,WindowManager.LayoutParams(300,-2,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT).apply { gravity=Gravity.CENTER })
 }
 private fun closePanel() { panel?.let { wm.removeView(it) }; panel=null }
 override fun onDestroy() { closePanel(); bubble?.let { wm.removeView(it) }; bubble=null; super.onDestroy() }
}
