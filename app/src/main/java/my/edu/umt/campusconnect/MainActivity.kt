package my.edu.umt.campusconnect

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import my.edu.umt.campusconnect.databinding.ActivityMainBinding
import my.edu.umt.campusconnect.partA.ExplicitSenderActivity
import my.edu.umt.campusconnect.partA.ImplicitActivity

data class Lab(val code: String, val title: String, val slide: String, val target:
Class<*>)
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val labs = listOf<Lab>(
        // Add one line per task, for example (from A1):
        Lab("A1", "Explicit Intent", "5.2", ExplicitSenderActivity::class.java),
        Lab("A2", "Implicit Intent", "5.2", ImplicitActivity::class.java),
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "CampusConnect Labs"
        labs.forEach { lab ->
            val button = MaterialButton(this).apply {
                text = "${lab.code} ${lab.title}\nSlide section: ${lab.slide}"
                isAllCaps = false
                setOnClickListener {
                    startActivity(Intent(this@MainActivity, lab.target))
                    // explained in A1
                }
            }
            binding.labList.addView(button)
        }
    }
}