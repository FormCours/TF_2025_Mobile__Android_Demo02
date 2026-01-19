package be.tftic.devmobile.demopersistence

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import be.tftic.devmobile.demopersistence.databinding.ActivityExampleFileBinding
import java.io.File
import java.io.FileWriter
import java.time.LocalDate
import java.time.LocalDateTime

class ExampleFileActivity : AppCompatActivity() {

    private lateinit var binding : ActivityExampleFileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityExampleFileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnFileDemo01.setOnClickListener { v -> demo01() }
        binding.btnFileDemo02.setOnClickListener { v -> demo02() }
        binding.btnFileDemo03.setOnClickListener { v -> demo03() }
    }

    private fun demo01() {
        val msg = "Message sauvegardé à ${LocalDateTime.now()}"

        // La méthode "openFileOutput" necessite :
        // - Le fichier cible
        // - Mode de fonctionnement : MODE_PRIVATE ou MODE_APPEND
        openFileOutput("example-01.txt", MODE_APPEND).use { fos ->
            fos.write(msg.toByteArray())
            fos.write("\n".toByteArray())
        }
    }

    private fun demo02() {
        val msg = "Citation sauvegardé à ${LocalDateTime.now()}"

        // Initialiser l'objet File et ensuite utiliser un FileWriter
        val f1 = File(filesDir, "exemple-02.txt")

        val fw = FileWriter(f1, true)
        fw.write(msg)
        fw.write("\n")
        fw.close()
    }

    private fun demo03() {

        Log.d("EXAMPLE_FILE","### Lecture du fichier \"exemple-02.txt\" ###")
        openFileInput("exemple-02.txt").bufferedReader().useLines { lines ->
            Log.d("EXAMPLE_FILE", lines.joinToString("\n"))
        }

    }

}