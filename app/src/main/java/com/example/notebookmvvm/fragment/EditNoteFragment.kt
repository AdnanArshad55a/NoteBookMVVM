package com.example.notebookmvvm.fragment

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.MenuProvider
import androidx.lifecycle.Lifecycle
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.notebookmvvm.MainActivity
import com.example.notebookmvvm.R
import com.example.notebookmvvm.databinding.FragmentEditNoteBinding
import com.example.notebookmvvm.model.Note
import com.example.notebookmvvm.viewmodel.NoteViewModel


class EditNoteFragment : Fragment(R.layout.fragment_edit_note), MenuProvider {

    private var _binding: FragmentEditNoteBinding? = null
    private val binding get() = _binding!!   // non-null accessor, only valid between onCreateView and onDestroyView
    private lateinit var noteViewModel: NoteViewModel
    private lateinit var currentNote: Note
    private val args: EditNoteFragmentArgs by navArgs()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentEditNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val menuHost = requireActivity()
        menuHost.addMenuProvider(this, viewLifecycleOwner, Lifecycle.State.RESUMED)
        noteViewModel = (activity as MainActivity).noteViewModel
        currentNote = args.note!!

        binding.editNoteTitle.setText(currentNote.title)
        binding.editNoteDesc.setText(currentNote.description)
        binding.editNoteFab.setOnClickListener {
            val title = binding.editNoteTitle.text.toString().trim()
            val description = binding.editNoteDesc.text.toString().trim()
            if (title.isNotEmpty()) {
                val note = Note(currentNote.id, title, description)
                noteViewModel.updateNote(note)
                view.findNavController().popBackStack(R.id.homeNoteFragment, false)
            } else {
                Toast.makeText(context, "please enter title", Toast.LENGTH_SHORT).show()
            }

        }
    }

    fun deleteNote() {
        AlertDialog.Builder(activity).apply {
            setTitle("Delete Note")
            setMessage("Are you sure you want to delete this note?")
            setPositiveButton("Delete") { _, _ ->
                noteViewModel.deleteNote(currentNote)
                view?.findNavController()?.popBackStack(R.id.homeNoteFragment, false)
            }
            setNegativeButton("Cancel", null)
        }.create().show()

    }



    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menu.clear()
        menuInflater.inflate(R.menu.menu_edit_note, menu)
    }

    override fun onMenuItemSelected(p0: MenuItem): Boolean {
        return when (p0.itemId) {
            R.id.saveMenu -> {
                saveNodefun()
                true
            }

            R.id.deleteMenu -> {
                deleteNote()
                true
            }
            else -> false
        }
    }

    private fun saveNodefun() {
        val title = binding.editNoteTitle.text.toString().trim()
        val description = binding.editNoteDesc.text.toString().trim()
        if (title.isNotEmpty()) {
            val note = Note(currentNote.id, title, description)
            noteViewModel.updateNote(note)
            findNavController().popBackStack(R.id.homeNoteFragment, false)
        } else {
            Toast.makeText(context, "please enter title", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null   // avoid memory leaks
    }


}