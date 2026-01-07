package com.example.apptinhtuoi

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apptinhtuoi.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

private lateinit var binding: ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //khởi tạo viewbinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnDate.setOnClickListener {
            selectDate()
        }
    }

    private fun selectDate() {
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH)
        val day = cal.get(Calendar.DAY_OF_MONTH)

        var dp = DatePickerDialog(
            this, DatePickerDialog.OnDateSetListener { view, sYear, sMonth, sDay ->

                val dateBirth = "$sDay/${sMonth + 1}/$sYear"
                binding.txtDateSelected.text = dateBirth

                val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.US)
                val birthDate = sdf.parse(dateBirth)
                val birthMinute = birthDate.time / 60000

                val current = sdf.parse(sdf.format(System.currentTimeMillis()))
                val currenMinute = current.time / 60000

                val minute = currenMinute - birthMinute
                binding.txtMinute.text = minute.toString()
            }, year, month, day
        )

        dp.datePicker.maxDate = System.currentTimeMillis() - 86400000
        dp.show()


    }
}