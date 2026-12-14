package my.edu.umt.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.campusconnect.databinding.ActivityExplicitReceiverBinding

class ExplicitReceiverActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_YEAR = "extra_year"
        const val EXTRA_INTERNATIONAL = "extra_international"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val binding = ActivityExplicitReceiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(EXTRA_NAME) ?: "(no name)"
        val year = intent.getIntExtra(EXTRA_YEAR, 0)
        val isInternational = intent.getBooleanExtra(
            EXTRA_INTERNATIONAL,
            false
        )

        binding.tvGreeting.text =
            "Hello, $name (year $year)\nInternational: $isInternational"

        binding.btnClose.setOnClickListener {
            finish()
        }
    }
}
