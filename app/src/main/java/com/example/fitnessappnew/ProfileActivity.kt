package com.example.fitnessappnew

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.AndroidEntryPoint

/**
 * Displays the complete information for the entity selected
 * from the Dashboard RecyclerView.
 */
@AndroidEntryPoint
class ProfileActivity : AppCompatActivity() {

    private lateinit var titleText: TextView
    private lateinit var propertiesText: TextView
    private lateinit var descriptionText: TextView
    private lateinit var backButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        initialiseViews()
        displaySelectedEntity()
        configureBackButton()
    }

    /**
     * Connects Kotlin properties to the XML views.
     */
    private fun initialiseViews() {
        titleText = findViewById(R.id.tvDetailsTitle)
        propertiesText = findViewById(R.id.tvDetailsProperties)
        descriptionText = findViewById(R.id.tvDetailsDescription)
        backButton = findViewById(R.id.btnBackToDashboard)
    }

    /**
     * Reads the selected entity JSON passed from HomeActivity.
     */
    private fun displaySelectedEntity() {
        val entityJson =
            intent.getStringExtra(HomeActivity.EXTRA_ENTITY_JSON)

        if (entityJson.isNullOrBlank()) {
            showMissingEntityMessage()
            return
        }

        try {
            val mapType =
                object : TypeToken<Map<String, Any>>() {}.type

            val entity: Map<String, Any> =
                Gson().fromJson(entityJson, mapType)

            bindEntity(entity)
        } catch (exception: Exception) {
            showMissingEntityMessage()
        }
    }

    /**
     * Displays every property and separates the description.
     */
    private fun bindEntity(entity: Map<String, Any>) {
        val nonDescriptionProperties = entity.entries.filterNot {
            it.key.equals("description", ignoreCase = true)
        }

        val firstProperty = nonDescriptionProperties.firstOrNull()

        titleText.text =
            firstProperty?.value?.toDisplayText()
                ?: "Entity Details"

        propertiesText.text = nonDescriptionProperties
            .drop(1)
            .joinToString(separator = "\n\n") { entry ->
                "${entry.key.toReadableLabel()}\n${entry.value.toDisplayText()}"
            }
            .ifBlank {
                "No additional information is available."
            }

        val description = entity.entries
            .firstOrNull {
                it.key.equals("description", ignoreCase = true)
            }
            ?.value
            ?.toDisplayText()

        descriptionText.text =
            description ?: "No description was provided."
    }

    /**
     * Returns to the existing Dashboard instead of creating
     * a new HomeActivity without its keypass.
     */
    private fun configureBackButton() {
        backButton.setOnClickListener {
            finish()
        }
    }

    private fun showMissingEntityMessage() {
        titleText.text = "No entity selected"
        propertiesText.text =
            "Return to the Dashboard and select an item."
        descriptionText.text =
            "The entity information could not be loaded."
    }

    /**
     * Converts API keys into readable labels.
     *
     * Example:
     * yearCompleted becomes Year Completed
     */
    private fun String.toReadableLabel(): String {
        return replace("_", " ")
            .replace(Regex("([a-z])([A-Z])"), "$1 $2")
            .replaceFirstChar { character ->
                character.uppercase()
            }
    }

    /**
     * Removes unnecessary decimals from whole numbers.
     *
     * Example:
     * 1889.0 becomes 1889
     */
    private fun Any?.toDisplayText(): String {
        return when (this) {
            null -> "Not available"

            is Double -> {
                if (this % 1.0 == 0.0) {
                    this.toLong().toString()
                } else {
                    this.toString()
                }
            }

            else -> this.toString()
        }
    }
}