package com.example.fitnessappnew

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fitnessappnew.ui.dashboard.DashboardAdapter
import com.example.fitnessappnew.ui.dashboard.DashboardViewModel
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeActivity : AppCompatActivity() {

    private val viewModel: DashboardViewModel by viewModels()

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorText: TextView
    private lateinit var subtitleText: TextView

    private lateinit var dashboardAdapter: DashboardAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        initialiseViews()

        configureRecyclerView()

        observeViewModel()

        val keypass = intent.getStringExtra(LoginActivity.EXTRA_KEYPASS)

        if (keypass.isNullOrBlank()) {

            showError("The login keypass was not received.")

        } else {

            viewModel.loadDashboard(keypass)
        }
    }

    private fun initialiseViews() {

        recyclerView = findViewById(R.id.rvDashboard)

        progressBar = findViewById(R.id.dashboardProgressBar)

        errorText = findViewById(R.id.tvDashboardError)

        subtitleText = findViewById(R.id.tvDashboardSubtitle)
    }

    private fun configureRecyclerView() {

        dashboardAdapter = DashboardAdapter { entity ->

            openDetailsScreen(entity)

        }

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = dashboardAdapter

        recyclerView.setHasFixedSize(false)
    }

    private fun observeViewModel() {

        viewModel.isLoading.observe(this) {

            progressBar.visibility =
                if (it) View.VISIBLE else View.GONE
        }

        viewModel.entities.observe(this) { entities ->

            dashboardAdapter.submitList(entities)

            subtitleText.text =
                "${entities.size} entities available — select one to view details"

            errorText.visibility = View.GONE
        }

        viewModel.errorMessage.observe(this) { message ->

            if (!message.isNullOrBlank()) {

                showError(message)
            }
        }
    }

    private fun openDetailsScreen(entity: Map<String, Any>) {

        val json = Gson().toJson(entity)

        val intent = Intent(this, ProfileActivity::class.java)

        intent.putExtra(EXTRA_ENTITY_JSON, json)

        startActivity(intent)
    }

    private fun showError(message: String) {

        errorText.visibility = View.VISIBLE

        errorText.text = message
    }

    companion object {

        const val EXTRA_ENTITY_JSON = "extra_entity_json"
    }
}