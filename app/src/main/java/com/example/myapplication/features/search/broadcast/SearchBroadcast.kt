package com.example.myapplication.features.search.broadcast

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.BatteryManager
import android.widget.Toast
import com.example.myapplication.core.util.FavPokemon.EXTRA_POKEMON_ID

class SearchBroadcast : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        var data = intent?.data
//        val level = intent?.getIntExtra(BatteryManager.EXTRA_LEVEL,-1)
        val fav = intent?.getIntExtra(EXTRA_POKEMON_ID,-1)
        Toast.makeText(context,  fav.toString(), Toast.LENGTH_SHORT).show()
    }
}