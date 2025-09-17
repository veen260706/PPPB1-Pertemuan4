package com.example.countryapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.OnBackPressedCallback

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val datePicker: DatePicker = findViewById(R.id.datePicker)
        val timePicker: TimePicker = findViewById(R.id.timePicker)
        val spinner: Spinner = findViewById(R.id.spinnerPresensi)
        val edtKeterangan: EditText = findViewById(R.id.edtKeterangan)
        val btnSubmit: Button = findViewById(R.id.btnSubmit)
        val tvResult: TextView = findViewById(R.id.tvResult)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.presensi_options,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        btnSubmit.setOnClickListener {
            val day = datePicker.dayOfMonth
            val month = datePicker.month + 1
            val year = datePicker.year

            val hour = timePicker.hour
            val minute = timePicker.minute

            val status = spinner.selectedItem.toString()
            val keterangan = edtKeterangan.text.toString()

            val result = """
                Presensi berhasil!
                Tanggal : $day/$month/$year
                Jam     : $hour:$minute
                Status  : $status
                Keterangan: $keterangan
            """.trimIndent()

            tvResult.text = result
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val dialog = DialogExit()
                dialog.show(supportFragmentManager, "dialogExit")
            }
        })
    }
}
