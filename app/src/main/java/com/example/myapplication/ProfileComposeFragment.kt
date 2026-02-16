package com.example.myapplication

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidViewBinding
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.IncludeProfileLegacyBinding

class ProfileComposeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: android.os.Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                MaterialTheme {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Профиль (Compose)", style = MaterialTheme.typography.h5)

                        Button(onClick = { findNavController().popBackStack() }) {
                            Text("Назад")
                        }

                        Text("Ниже вставлен legacy XML внутрь Compose:")

                        // XML внутри Compose
                        AndroidViewBinding(IncludeProfileLegacyBinding::inflate) {
                            tvLegacyTitle.text = "Legacy XML block (из Compose)"
                            cbNotifications.setOnCheckedChangeListener { _, isChecked ->
                                Log.d("Profile", "Notifications = $isChecked")
                            }
                        }
                    }
                }
            }
        }
    }
}
