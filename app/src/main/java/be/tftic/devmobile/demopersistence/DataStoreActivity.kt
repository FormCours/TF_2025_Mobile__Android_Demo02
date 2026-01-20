package be.tftic.devmobile.demopersistence

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import be.tftic.devmobile.demopersistence.databinding.ActivityDataStoreBinding
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

// Utilisation d'un Datastore (https://developer.android.com/topic/libraries/architecture/datastore?hl=fr)
// Necessite d'ajouter dans le module grade
//  → implementation "androidx.datastore:datastore-preferences:1.2.0"
val Context.dataStore : DataStore<Preferences> by preferencesDataStore(name= "debug-man")

class DataStoreActivity : AppCompatActivity() {

    // Définir la clef qui est utiliser pour le stockage dans la datastore
    val EXEMPLE_MSG = stringPreferencesKey("exemple_msg")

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
        binding.btnDatastoreSave.setOnClickListener { v ->
            val msg = binding.etDatastoreContent.text.toString()
            runBlocking { saveDataStore(msg) }
        }
        binding.btnDatastoreLoad.setOnClickListener { v ->
            var msg : String
            runBlocking { msg = loadDataStore() }
            binding.etDatastoreContent.setText(msg)
        }
    }

    private suspend fun saveDataStore(msg: String) {
        dataStore.updateData {
            it.toMutablePreferences().also { preferences ->
               preferences[EXEMPLE_MSG] = msg
            }
        }
    }

    private suspend fun loadDataStore() : String {
        // Lecture de donnée dans le datastore
        val dataReader : Flow<String> = dataStore.data.map { preferences ->
            preferences[EXEMPLE_MSG] ?: ""
        }
        return  dataReader.first()
    }

}