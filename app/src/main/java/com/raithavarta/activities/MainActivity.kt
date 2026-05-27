package com.raithavarta.activities

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import com.raithavarta.R
import com.raithavarta.RaithaVartaApplication
import com.raithavarta.databinding.ActivityMainBinding
import com.raithavarta.fragments.AskExpertFragment
import com.raithavarta.fragments.BookmarksFragment
import com.raithavarta.fragments.HomeFragment
import com.raithavarta.fragments.SettingsFragment
import com.raithavarta.fragments.StoriesFragment
import com.raithavarta.viewmodel.RaithaViewModel
import com.raithavarta.viewmodel.RaithaViewModelFactory

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    val viewModel: RaithaViewModel by viewModels {
        RaithaViewModelFactory((application as RaithaVartaApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) showFragment(HomeFragment())

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> showFragment(HomeFragment())
                R.id.menu_stories -> showFragment(StoriesFragment())
                R.id.menu_ask -> showFragment(AskExpertFragment())
                R.id.menu_bookmarks -> showFragment(BookmarksFragment())
                R.id.menu_settings -> showFragment(SettingsFragment())
                else -> false
            }
        }

        viewModel.error.observe(this) { message ->
            if (!message.isNullOrBlank()) {
                Snackbar.make(binding.root, getString(R.string.error_loading), Snackbar.LENGTH_LONG).show()
            }
        }
    }

    private fun showFragment(fragment: Fragment): Boolean {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
        return true
    }
}
