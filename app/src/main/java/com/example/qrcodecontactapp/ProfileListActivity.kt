package com.example.qrcodecontactapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.qrcodecontactapp.adapter.ProfileAdapter
import com.example.qrcodecontactapp.data.AppDatabase
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ProfileListActivity : AppCompatActivity() {

    private lateinit var adapter: ProfileAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_list)

        val recycler = findViewById<RecyclerView>(R.id.profileRecycler)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = ProfileAdapter(this, mutableListOf()) { profile ->
            lifecycleScope.launch {
                AppDatabase.getDatabase(this@ProfileListActivity)
                    .profileDao().delete(profile)
            }
        }
        recycler.adapter = adapter

        lifecycleScope.launch {
            AppDatabase.getDatabase(this@ProfileListActivity)
                .profileDao().getAll()  // must return Flow<List<Profile>>
                .collectLatest { adapter.updateList(it) }
        }
    }
}
