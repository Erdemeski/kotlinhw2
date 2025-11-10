package com.example.kotlinhw2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etMemberName: EditText
    private lateinit var tvSelectedCountry: TextView
    private lateinit var tvSelectedAircraft: TextView
    private lateinit var btnChangeCountry: Button
    private lateinit var btnChangeAircraft: Button
    private lateinit var btnShare: Button
    private lateinit var listView: ListView

    private lateinit var listAdapter: CustomListAdapter
    private var currentListMode = ""

    private lateinit var countryList: List<ListItemModel>
    private lateinit var aircraftList: List<ListItemModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupDataLists()

        etMemberName = findViewById(R.id.etMemberName)
        tvSelectedCountry = findViewById(R.id.tvSelectedCountry)
        tvSelectedAircraft = findViewById(R.id.tvSelectedAircraft)
        btnChangeCountry = findViewById(R.id.btnChangeCountry)
        btnChangeAircraft = findViewById(R.id.btnChangeAircraft)
        btnShare = findViewById(R.id.btnShare)
        listView = findViewById(R.id.listView)

        listAdapter = CustomListAdapter(this, emptyList())
        listView.adapter = listAdapter

        btnChangeCountry.setOnClickListener {
            currentListMode = "country"
            listAdapter.updateData(countryList)
            listView.visibility = View.VISIBLE
        }

        btnChangeAircraft.setOnClickListener {
            currentListMode = "aircraft"
            listAdapter.updateData(aircraftList)
            listView.visibility = View.VISIBLE
        }

        listView.setOnItemClickListener { parent, view, position, id ->
            val selectedItem = parent.getItemAtPosition(position) as ListItemModel

            if (currentListMode == "country") {
                tvSelectedCountry.text = selectedItem.text
            } else if (currentListMode == "aircraft") {
                tvSelectedAircraft.text = selectedItem.text
            }

            listView.visibility = View.GONE
        }

        btnShare.setOnClickListener {
            shareDetails()
        }
    }

    private fun setupDataLists() {
        countryList = listOf(
            ListItemModel("Türkiye", R.drawable.flag_turkiye),
            ListItemModel("USA", R.drawable.flag_usa),
            ListItemModel("Germany", R.drawable.flag_germany),
            ListItemModel("France", R.drawable.flag_france),
            ListItemModel("UK", R.drawable.flag_uk),
            ListItemModel("Italy", R.drawable.flag_italy),
            ListItemModel("Spain", R.drawable.flag_spain),
            ListItemModel("Canada", R.drawable.flag_canada),
            ListItemModel("Japan", R.drawable.flag_japan),
            ListItemModel("Australia", R.drawable.flag_australia),
            ListItemModel("*Other Countries*", R.drawable.ic_flag_placeholder)
        )

        val aircraftIcon = R.drawable.ic_aircraft
        aircraftList = listOf(
            ListItemModel("Boeing 737", aircraftIcon),
            ListItemModel("Airbus A320", aircraftIcon),
            ListItemModel("Boeing 747", aircraftIcon),
            ListItemModel("Airbus A350", aircraftIcon),
            ListItemModel("Cessna 172", aircraftIcon),
            ListItemModel("F-16 Fighting Falcon", aircraftIcon),
            ListItemModel("Boeing 777", aircraftIcon),
            ListItemModel("Airbus A380", aircraftIcon),
            ListItemModel("Bayraktar TB2", aircraftIcon),
            ListItemModel("SR-71 Blackbird", aircraftIcon)
        )
    }

    private fun shareDetails() {
        val name = etMemberName.text.toString()
        val country = tvSelectedCountry.text.toString()
        val aircraft = tvSelectedAircraft.text.toString()

        if (name.isBlank() || country == getString(R.string.default_country_text) || aircraft == getString(R.string.default_aircraft_text)) {
            etMemberName.error = if (name.isBlank()) "Please enter your name" else null
            return
        }

        val shareText = "${getString(R.string.share_hello)} $name" +
                "${getString(R.string.share_from)} $country" +
                "${getString(R.string.share_like)} $aircraft."

        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }

        val shareIntent = Intent.createChooser(sendIntent, null)
        startActivity(shareIntent)
    }
}