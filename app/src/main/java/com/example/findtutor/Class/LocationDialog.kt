package com.example.findtutor.Class

import android.app.Dialog
import android.content.Context
import android.view.WindowManager
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import com.example.findtutor.R
import android.widget.Spinner


data class District(
    val name: String,
    val thanas: List<String>
)

data class MyLocation(
    val division: String,
    val districts: List<District>
)

class LocationDialog(
    context: Context,
    private val onLocationSelected: (division: String, district: String, thana: String, area: String) -> Unit
) : Dialog(context) {

    private lateinit var spinnerDivision: Spinner
    private lateinit var spinnerDistrict: Spinner
    private lateinit var spinnerThana: Spinner
    private lateinit var editTextArea: EditText
    private lateinit var btnOk: Button
    private lateinit var btnCancel: Button

    // Bangladesh data
    private val locations: List<MyLocation> = listOf(
        MyLocation("Dhaka", listOf(
            District("Dhaka", listOf("Dhanmondi", "Gulshan", "Mirpur", "Uttara", "Motijheel", "Savar")),
            District("Gazipur", listOf("Tongi", "Kaliakair", "Kapasia", "Sreepur")),
            District("Narsingdi", listOf("Palash", "Shibpur", "Belabo", "Raipura")),
            District("Kishoreganj", listOf("Bhairab", "Katiadi", "Karimganj")),
            District("Narayanganj", listOf("Siddhirganj", "Rupganj", "Sonargaon"))
        )),
        MyLocation("Chattogram", listOf(
            District("Chattogram", listOf("Pahartali", "Panchlaish", "Kotwali", "Chandgaon", "Rangunia")),
            District("Cox's Bazar", listOf("Chakaria", "Ukhiya", "Teknaf", "Ramu")),
            District("Bandarban", listOf("Thanchi", "Rowangchhari", "Lama")),
            District("Khagrachhari", listOf("Dighinala", "Mahalchhari", "Lakshmichhari"))
        )),
        MyLocation("Khulna", listOf(
            District("Khulna", listOf("Khalishpur", "Sonadanga", "Daulatpur", "Paikgachha")),
            District("Bagerhat", listOf("Mongla", "Bagerhat Sadar", "Fakirhat", "Rampal")),
            District("Satkhira", listOf("Shyamnagar", "Tala", "Assasuni", "Debhata"))
        )),
        MyLocation("Rajshahi", listOf(
            District("Rajshahi", listOf("Boalia", "Paba", "Godagari", "Tanore")),
            District("Bogra", listOf("Sadar", "Shibganj", "Sherpur", "Dhunat")),
            District("Natore", listOf("Singra", "Gurudaspur", "Bagatipara"))
        )),
        MyLocation("Barishal", listOf(
            District("Barishal", listOf("Babuganj", "Agailjhara", "Mehendiganj", "Muladi")),
            District("Patuakhali", listOf("Bauphal", "Kalapara", "Galachipa", "Dashmina")),
            District("Bhola", listOf("Lalmohan", "Char Fasson", "Tazumuddin"))
        )),
        MyLocation("Sylhet", listOf(
            District("Sylhet", listOf("Beanibazar", "Balaganj", "Kanaighat", "Zakiganj")),
            District("Moulvibazar", listOf("Sreemangal", "Kulaura", "Juri")),
            District("Habiganj", listOf("Madhabpur", "Bahubal", "Nabiganj")),
            District("Sunamganj", listOf("Chhatak", "Jagannathpur", "Derai"))
        )),
        MyLocation("Rangpur", listOf(
            District("Rangpur", listOf("Kaunia", "Gangachara", "Mithapukur", "Pirganj")),
            District("Thakurgaon", listOf("Ranisankail", "Haripur", "Pirganj")),
            District("Kurigram", listOf("Ulipur", "Chilmari", "Nageshwari")),
            District("Gaibandha", listOf("Gobindaganj", "Sundarganj", "Saghata"))
        )),
        MyLocation("Mymensingh", listOf(
            District("Mymensingh", listOf("Trishal", "Muktagachha", "Ishwarganj", "Bhaluka")),
            District("Netrokona", listOf("Durgapur", "Purbadhala", "Madan")),
            District("Jamalpur", listOf("Dewanganj", "Melandaha", "Islampur")),
            District("Sherpur", listOf("Nakla", "Nalitabari", "Jhenaigati"))
        ))
    )


    init {
        setContentView(R.layout.dialog_location)
        setCancelable(true)

        // --- Make dialog window background transparent ---
        window?.setBackgroundDrawableResource(android.R.color.transparent)

        // --- Fix dialog width to 95% of screen ---
        window?.setLayout(
            (context.resources.displayMetrics.widthPixels * 0.95).toInt(),
            WindowManager.LayoutParams.WRAP_CONTENT
        )

        spinnerDivision = findViewById(R.id.spinnerDivision)
        spinnerDistrict = findViewById(R.id.spinnerDistrict)
        spinnerThana = findViewById(R.id.spinnerThana)
        editTextArea = findViewById(R.id.editTextArea)
        btnOk = findViewById(R.id.btnOk)
        btnCancel = findViewById(R.id.btnCancel)

        setupDivisionSpinner()
        btnCancel.setOnClickListener { dismiss() }
        btnOk.setOnClickListener {
            val division = spinnerDivision.selectedItem.toString()
            val district = spinnerDistrict.selectedItem.toString()
            val thana = spinnerThana.selectedItem.toString()
            val area = editTextArea.text.toString()
            onLocationSelected(division, district, thana, area)
            dismiss()
        }
    }



    private fun setupDivisionSpinner() {
        val divisionNames = locations.map { it.division }
        val divisionAdapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, divisionNames)
        divisionAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerDivision.adapter = divisionAdapter

        spinnerDivision.setSelection(0)
        setupDistrictSpinner(0)

        spinnerDivision.setOnItemSelectedListener { position ->
            setupDistrictSpinner(position)
        }
    }

    private fun setupDistrictSpinner(divisionIndex: Int) {
        val districts = locations[divisionIndex].districts.map { it.name }
        val districtAdapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, districts)
        districtAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerDistrict.adapter = districtAdapter

        spinnerDistrict.setSelection(0)
        setupThanaSpinner(divisionIndex, 0)

        spinnerDistrict.setOnItemSelectedListener { position ->
            setupThanaSpinner(divisionIndex, position)
        }
    }

    private fun setupThanaSpinner(divisionIndex: Int, districtIndex: Int) {
        val thanas = locations[divisionIndex].districts[districtIndex].thanas
        val thanaAdapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, thanas)
        thanaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerThana.adapter = thanaAdapter
        spinnerThana.setSelection(0)
    }

    private fun Spinner.setOnItemSelectedListener(onItemSelected: (position: Int) -> Unit) {
        this.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: android.widget.AdapterView<*>?,
                view: android.view.View?,
                position: Int,
                id: Long
            ) {
                onItemSelected(position)
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        }
    }
}
