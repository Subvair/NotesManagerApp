package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.FragmentNotesListBinding

class NotesListFragment : Fragment(R.layout.fragment_notes_list) {

    private var _binding: FragmentNotesListBinding? = null
    private val binding get() = _binding!!

    private val notes = listOf(
        1 to "Купить молоко",
        2 to "Сделать лабу",
        3 to "Сделать зарядку"
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentNotesListBinding.bind(view)

        binding.rvNotes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotes.adapter = NotesAdapter(notes) { id ->
            val bundle = Bundle().apply { putInt("noteId", id) }
            findNavController().navigate(R.id.action_notesList_to_details, bundle)
        }

        binding.btnProfile.setOnClickListener {
            findNavController().navigate(R.id.action_notesList_to_profile)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
