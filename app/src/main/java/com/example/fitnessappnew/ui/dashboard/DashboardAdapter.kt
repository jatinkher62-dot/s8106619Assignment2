package com.example.fitnessappnew.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fitnessappnew.R

/**
 * RecyclerView adapter used to display dynamic dashboard entities.
 *
 * Entity properties can differ depending on the keypass returned by
 * the login API. A Map is used so the adapter can display any topic.
 */
class DashboardAdapter(
    private val onEntityClicked: (Map<String, Any>) -> Unit
) : RecyclerView.Adapter<DashboardAdapter.EntityViewHolder>() {

    private val entities = mutableListOf<Map<String, Any>>()

    /**
     * Replaces the current RecyclerView content with new API data.
     */
    fun submitList(newEntities: List<Map<String, Any>>) {
        entities.clear()
        entities.addAll(newEntities)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): EntityViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dashboard_entity, parent, false)

        return EntityViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: EntityViewHolder,
        position: Int
    ) {
        holder.bind(entities[position])
    }

    override fun getItemCount(): Int = entities.size

    inner class EntityViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        private val titleText: TextView =
            itemView.findViewById(R.id.tvEntityTitle)

        private val summaryText: TextView =
            itemView.findViewById(R.id.tvEntitySummary)

        /**
         * Converts the dynamic entity map into readable dashboard text.
         */
        fun bind(entity: Map<String, Any>) {

            val visibleProperties = entity.entries.filterNot { entry ->
                entry.key.equals("description", ignoreCase = true)
            }

            /*
             * The first non-description property is used as the card title.
             */
            val firstProperty = visibleProperties.firstOrNull()

            titleText.text = firstProperty?.value
                ?.toDisplayText()
                ?: "Dashboard Entity"

            /*
             * Remaining properties are displayed as a clean summary.
             */
            val summary = visibleProperties
                .drop(1)
                .joinToString(separator = "\n") { entry ->
                    "${entry.key.toReadableLabel()}: ${entry.value.toDisplayText()}"
                }

            summaryText.text =
                if (summary.isBlank()) {
                    "Tap to view complete information."
                } else {
                    summary
                }

            itemView.setOnClickListener {
                onEntityClicked(entity)
            }
        }
    }

    /**
     * Converts property names such as release_year or releaseYear
     * into readable labels.
     */
    private fun String.toReadableLabel(): String {
        return replace("_", " ")
            .replace(Regex("([a-z])([A-Z])"), "$1 $2")
            .replaceFirstChar { character ->
                character.uppercase()
            }
    }

    /**
     * Gson usually converts JSON numbers into Double values.
     * This removes unnecessary decimal places such as 2024.0.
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