package be.tftic.devmobile.demopersistence

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import be.tftic.devmobile.demopersistence.databinding.ActivityDataStoreBinding

class DataStoreActivity : AppCompatActivity() {

    lateinit var binding : ActivityDataStoreBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // View binding
        binding = ActivityDataStoreBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Listener
        binding.btnDatastoreSave.setOnClickListener { v ->  saveDataStore() }
        binding.btnDatastoreLoad.setOnClickListener { v ->  loadDataStore() }
    }

    private fun saveDataStore() {
        TODO("Not yet implemented")
    }

    private fun loadDataStore() {
        TODO("Not yet implemented")
    }

}