package com.example.notebookmvvm.fragment






import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuProvider
import androidx.lifecycle.Lifecycle
import androidx.navigation.findNavController
import com.example.notebookmvvm.MainActivity
import com.example.notebookmvvm.R
import com.example.notebookmvvm.databinding.FragmentAddNoteBinding
import com.example.notebookmvvm.model.Note
import com.example.notebookmvvm.viewmodel.NoteViewModel
import com.google.android.material.snackbar.Snackbar


class AddNoteFragment : Fragment(R.layout.fragment_add_note) , MenuProvider {

    private var _binding: FragmentAddNoteBinding? = null
    private val binding get() = _binding!!
    // non-null accessor, only valid between onCreateView and onDestroyView
    private lateinit var noteViewModel: NoteViewModel
    private lateinit var addNoteView: View



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentAddNoteBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val menuHost = requireActivity()
        menuHost.addMenuProvider(this, viewLifecycleOwner, Lifecycle.State.RESUMED)
        noteViewModel = (activity as MainActivity).noteViewModel
        addNoteView = view

    }
    fun saveNodefun(view: View) {
        val noteTitle = binding.addNoteTitle.text.toString().trim()
        val noteDescription = binding.addNoteDesc.text.toString().trim()
        if (noteTitle.isNotEmpty()) {
            val note = Note(0, noteTitle, noteDescription)
            noteViewModel.addNote(note)
            Snackbar.make(view, "Note saved successfully", Snackbar.LENGTH_SHORT).show()

            view.findNavController().popBackStack(R.id.homeNoteFragment, false)

        }else{
            Snackbar.make(view, "please enter note title", Snackbar.LENGTH_SHORT).show()
        }

    }




    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menu.clear()
        menuInflater.inflate(R.menu.menu_add_note, menu)


    }

    override fun onMenuItemSelected(menu: MenuItem): Boolean {
        return when(menu.itemId){
            R.id.saveMenu -> {
                saveNodefun(addNoteView)
                true
            }
            else -> false
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null   // memory leak se bachne ke liye
    }


}