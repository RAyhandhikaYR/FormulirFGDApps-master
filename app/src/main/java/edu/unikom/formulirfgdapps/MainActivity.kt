package edu.unikom.formulirfgdapps

//NIM : 10122905
//Nama : Rayhandhika Yusuf Rafiansyah
//Kelas : IF13

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import  edu.unikom.formulirfgdapps.databinding.ActivityMainBinding
import edu.unikom.formulirfgdapps.model.Participant

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val categories = listOf("Akademisi", "Bisnis", "Komunitas", "Pemerintah", "Media", "Organisasi", "NGO")

    private val skillMap by lazy {
        listOf(
            Pair(binding.chkAlgo, "Algoritma"),
            Pair(binding.chkProblemSolving, "Problem Solving"),
            Pair(binding.chkPrograming, "Programing"),
            Pair(binding.chkDesignthinking, "Design Thinking"),
            Pair(binding.chkCriticalthinking, "Critical Thinking")
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // Adapter Spinner
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spCategori.adapter = adapter

        binding.btnSubmit.setOnClickListener {
            val name = binding.edtNama.text.toString()
            val phone = binding.edtTelefon.text.toString()
            val email = binding.edtEmail.text.toString()
            val gender = when{
                binding.radLakilaki.isChecked -> "Laki-laki"
                binding.radPerempuan.isChecked -> "Perempuan"
                else -> ""
            }
//            Checkbox
            val skillset = skillMap.filter { it.first.isChecked }.map{ it.second }
            if (skillset.isEmpty()){
                Toast.makeText(this, "Pilih Minimal Satu Skillset Anda", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val categori = binding.spCategori.selectedItem.toString()

            if(name.isEmpty() || phone.isEmpty() || email.isEmpty() || gender.isEmpty() || categori.isEmpty()){
                Toast.makeText(this, "Semua Field Harus Diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val participant = Participant(name, phone, email, gender, skillset, categori)
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("participant", participant)
            startActivity(intent)
        }


    }
}