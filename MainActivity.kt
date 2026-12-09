package com.zubairmedicinepoint.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var signedInEmail: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvSummary = findViewById<TextView>(R.id.tvSummary)
        val tvAuthStatus = findViewById<TextView>(R.id.tvAuthStatus)
        val tvMedicineList = findViewById<TextView>(R.id.tvMedicineList)
        val btnGoogleSignIn = findViewById<Button>(R.id.btnGoogleSignIn)
        val btnSync = findViewById<Button>(R.id.btnSync)

        val totalMedicines = INITIAL_INVOICE_DATA.size
        val totalUnits = INITIAL_INVOICE_DATA.sumOf { it.stock }

        tvSummary.text = "Total Stock: $totalMedicines medicines | $totalUnits total units"

        val formattedList = INITIAL_INVOICE_DATA.mapIndexed { index, item ->
            "${index + 1}. ${item.name} | Batch: ${item.batch} | Qty: ${item.stock} | Exp: ${item.expiry}"
        }.joinToString("\n")

        tvMedicineList.text = formattedList

        btnGoogleSignIn.setOnClickListener {
            Toast.makeText(
                this,
                "Firebase google-services.json add karne par native Google Sign-In active hoga",
                Toast.LENGTH_LONG
            ).show()
        }

        btnSync.setOnClickListener {
            val statusMsg = if (signedInEmail != null) {
                "Syncing for $signedInEmail..."
            } else {
                "Local stock ($totalMedicines items / $totalUnits units) ready. Sign in for cloud sync."
            }
            tvAuthStatus.text = statusMsg
            Toast.makeText(this, statusMsg, Toast.LENGTH_SHORT).show()
        }
    }
}
