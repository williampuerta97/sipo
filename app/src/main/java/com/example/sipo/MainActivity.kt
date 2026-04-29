package com.example.sipo

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.sipo.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar
import com.example.sipo.ui.menu.MenuIzquierdoFragment

class MainActivity : AppCompatActivity(), MenuIzquierdoFragment.MenuCallback {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment_content_main) as NavHostFragment
        navController = navHostFragment.navController

        setSupportActionBar(binding.appBarMain.toolbar)

        binding.appBarMain.fab.setOnClickListener { anchor ->
            Snackbar.make(anchor, getString(R.string.fab_publicar), Snackbar.LENGTH_LONG)
                .setAnchorView(anchor)
                .show()
        }

        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_catalogo,
                R.id.nav_perfil,
                R.id.nav_video,
                R.id.nav_web,
                R.id.nav_botones
            ),
            binding.drawerLayout
        )
        setupActionBarWithNavController(navController, appBarConfiguration)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            binding.root.post {
                val enLogin = destination.id == R.id.nav_login
                val enChat = destination.id == R.id.nav_chat
                if (enLogin || enChat) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START)
                    binding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED)
                } else {
                    binding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)
                }
                val visBarraSuperior =
                    if (enLogin || enChat) View.GONE else View.VISIBLE
                binding.appBarMain.layoutAppBar.visibility = visBarraSuperior
                binding.appBarMain.fab.visibility =
                    if (enLogin || enChat) View.GONE else View.VISIBLE
            }
        }
    }

    override fun onMenuOptionSelected(option: String) {
        binding.drawerLayout.closeDrawer(GravityCompat.START)
        val destination = when (option) {
            "Perfil" -> R.id.nav_perfil
            "Fotos" -> R.id.nav_catalogo
            "Video" -> R.id.nav_video
            "Web" -> R.id.nav_web
            "Botones" -> R.id.nav_botones
            else -> R.id.nav_perfil
        }
        if (navController.currentDestination?.id != destination) {
            navController.navigate(destination)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}
