package com.example.a20200799_p4_4

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var textView1: TextView
    private lateinit var switchAgree: Switch
    private lateinit var textView2: TextView
    private lateinit var rGroup1: RadioGroup
    private lateinit var rOreo: RadioButton
    private lateinit var rPie: RadioButton
    private lateinit var rQ: RadioButton
    private lateinit var imgAndroid: ImageView
    private lateinit var btnEnd: Button
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 뷰 바인딩
        textView1 = findViewById(R.id.textView1)
        switchAgree = findViewById(R.id.switchAgree)
        textView2 = findViewById(R.id.textView2)
        rGroup1 = findViewById(R.id.rGroup1)
        rOreo = findViewById(R.id.rOreo)
        rPie = findViewById(R.id.rPie)
        rQ = findViewById(R.id.rQ)
        imgAndroid = findViewById(R.id.imgAndroid)
        btnEnd = findViewById(R.id.btnEnd)
        btnReset = findViewById(R.id.btnReset)

        // 초기에는 숨김 처리
        textView2.visibility = View.INVISIBLE
        rGroup1.visibility = View.INVISIBLE
        imgAndroid.visibility = View.INVISIBLE
        btnEnd.visibility = View.INVISIBLE
        btnReset.visibility = View.INVISIBLE

        // 스위치 작동 시 나머지 요소 보이기/숨기기
        switchAgree.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                textView2.visibility = View.VISIBLE
                rGroup1.visibility = View.VISIBLE
                btnEnd.visibility = View.VISIBLE
                btnReset.visibility = View.VISIBLE
            } else {
                textView2.visibility = View.INVISIBLE
                rGroup1.visibility = View.INVISIBLE
                imgAndroid.visibility = View.INVISIBLE
                btnEnd.visibility = View.INVISIBLE
                btnReset.visibility = View.INVISIBLE
                rGroup1.clearCheck()
            }
        }

        // 라디오 버튼 선택 시 즉시 이미지 변경
        rGroup1.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rOreo -> {
                    imgAndroid.setImageResource(R.drawable.oreo)
                    imgAndroid.visibility = View.VISIBLE
                }
                R.id.rPie -> {
                    imgAndroid.setImageResource(R.drawable.pie)
                    imgAndroid.visibility = View.VISIBLE
                }
                R.id.rQ -> {
                    imgAndroid.setImageResource(R.drawable.q10)
                    imgAndroid.visibility = View.VISIBLE
                }
            }
        }

        // 종료 버튼 클릭 시 앱 종료
        btnEnd.setOnClickListener {
            finishAffinity()
        }

        // 처음으로 버튼 클릭 시 초기화
        btnReset.setOnClickListener {
            switchAgree.isChecked = false
            rGroup1.clearCheck()
            imgAndroid.visibility = View.INVISIBLE
        }
    }
}