package be.tftic.devmobile.demopersistence

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import be.tftic.devmobile.demopersistence.databinding.ActivityUpdatePrefBinding

class UpdatePrefActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityUpdatePrefBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // View via le binding
        binding = ActivityUpdatePrefBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Add listener on button
        binding.btnUpdateSave.setOnClickListener(this);
        binding.btnUpdateCancel.setOnClickListener(this);

        // Chargemement des données depuis les preferences
        loadDataFromPreference();
    }

    private fun loadDataFromPreference() {

        // Récuperation des preferences
        val pref = getSharedPreferences("demo.pref", MODE_PRIVATE)

        // Lecture des données pour les afficher
        binding.etUpdateEmail.setText(pref.getString("Email", ""))
        binding.etUpdateNumber.setText(pref.getInt("Number", 0).toString())
        binding.ckUpdateSpam.isChecked = pref.getBoolean("Spam", false)
    }

    override fun onClick(v: View?) {
        if(v == null) return

        // Récuperation des preferences
        val pref = getSharedPreferences("demo.pref", MODE_PRIVATE)

        if(v.id == binding.btnUpdateSave.id) {
            // Modification des préférences → Editor
            pref.edit()
                .putString("Email", binding.etUpdateEmail.text.toString())
                .putInt("Number", binding.etUpdateNumber.text.toString().toInt())
                .putBoolean("Spam", binding.ckUpdateSpam.isChecked)
                .apply()

            // Définition du resultat de l'activité
            setResult(RESULT_OK)
        }
        else {
            // Définition du resultat de l'activité
            setResult(RESULT_CANCELED)
        }

        finish();
    }
}