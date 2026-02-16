package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentNoteDetailsBinding

class NoteDetailsFragment : Fragment(R.layout.fragment_note_details) {

    private var _binding: FragmentNoteDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentNoteDetailsBinding.bind(view)

        val noteId = arguments?.getInt("noteId") ?: -1
        binding.tvBody.text = "Заметка #$noteId\n\nТут любой текст..."

        // Compose внутри XML
        binding.composeActions.setContent {
            MaterialTheme {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = {
                            Toast.makeText(requireContext(), "Like!", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.weight(1f)
                    ) { Text("Like (Compose)") }

                    Button(
                        onClick = { findNavController().popBackStack() },
                        modifier = Modifier.weight(1f)
                    ) { Text("Back") }
                }
            }
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
