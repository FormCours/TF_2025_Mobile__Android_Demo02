package be.tftic.devmobile.demopersistence

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import be.tftic.devmobile.demopersistence.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Setup de la view
        binding = ActivityMainBinding.inflate(layoutInflater);
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Listener pour les boutons du menu
        binding.btnMainPref.setOnClickListener { v -> openUpdatePref() }
        binding.btnMainFile.setOnClickListener {
            val intent = Intent(this, ExampleFileActivity::class.java)
            startActivity(intent)
        }
        binding.btnMainDatastore.setOnClickListener {
            val intent = Intent(this, DataStoreActivity::class.java)
            startActivity(intent)
        }

    }

    val updatePrefLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {

        when(it.resultCode) {
            RESULT_OK -> {
                Toast.makeText(this, "Préference mise à jours !", Toast.LENGTH_LONG).show()
            }
            RESULT_CANCELED -> {
                Toast.makeText(this, "Préference non modifier", Toast.LENGTH_LONG).show()
            }
        }
    }
    private fun openUpdatePref() {
        val intent = Intent(this, UpdatePrefActivity::class.java)
        updatePrefLauncher.launch(intent)

        // Pour lancer une activé et attendre le résultat
        // → Anciennement, on utiliser la méthode "startActivityForResult" qui demande à l'activité de traiter le resultat
        // → Mtn, on créer un launcher qui est dédié au traitement du resultat de l'activité lancé !
    }
}
