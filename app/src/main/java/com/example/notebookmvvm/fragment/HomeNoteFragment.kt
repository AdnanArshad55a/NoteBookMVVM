package com.example.notebookmvvm.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.core.view.MenuProvider
import androidx.lifecycle.Lifecycle
import androidx.navigation.findNavController
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.notebookmvvm.MainActivity
import com.example.notebookmvvm.R
import com.example.notebookmvvm.adapter.NoteAdapter
import com.example.notebookmvvm.databinding.FragmentHomeNoteBinding
import com.example.notebookmvvm.model.Note
import com.example.notebookmvvm.viewmodel.NoteViewModel

class HomeNoteFragment : Fragment(R.layout.fragment_home_note), SearchView.OnQueryTextListener,
    MenuProvider {

    private var _binding: FragmentHomeNoteBinding? = null
    private val binding get() = _binding!!   // non-null accessor, only valid between onCreateView and onDestroyView

    private lateinit var noteViewModel: NoteViewModel
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val menuHost = requireActivity()
        menuHost.addMenuProvider(this, viewLifecycleOwner, Lifecycle.State.RESUMED)

        noteViewModel = (activity as MainActivity).noteViewModel
        setUpRecyclerView()

        binding.addNoteFab.setOnClickListener {
            it.findNavController().navigate(R.id.action_homeNoteFragment_to_addNoteFragment)
        }
    }


    // function created Here

    private fun updateUI(note: List<Note>?){
        if(note != null){
            if(note.isNotEmpty()){
                binding.homeRecyclerView.visibility = View.VISIBLE
                binding.emptyNotesImage.visibility = View.GONE

            }else{
                binding.homeRecyclerView.visibility = View.GONE
                binding.emptyNotesImage.visibility = View.VISIBLE

            }
        }

    }

    // recycler view fun
    private fun setUpRecyclerView() {
        noteAdapter = NoteAdapter()
        binding.homeRecyclerView.apply {
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
            setHasFixedSize(true)
            adapter = noteAdapter
        }
        activity?.let {
            noteViewModel.getAllNote().observe(viewLifecycleOwner) { note ->
                noteAdapter.differ.submitList(note)
                updateUI(note)
            }
        }
    }
    // function for search query
    private fun searchNote(query: String?) {
        val searchQuery = "%$query%"
        noteViewModel.searchNote(searchQuery).observe(viewLifecycleOwner) { list ->
            noteAdapter.differ.submitList(list)
        }
    }

    override fun onQueryTextChange(p0: String?): Boolean {
        return false
    }

    override fun onQueryTextSubmit(p0: String?): Boolean {
        if (p0 != null) {
            searchNote(p0)
        }
        return true
    }
    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menu.clear()
        menuInflater.inflate(R.menu.home_menu, menu)

        val menuSearch = menu.findItem(R.id.searchMenu).actionView as SearchView
        menuSearch.isSubmitButtonEnabled = false
        menuSearch.setOnQueryTextListener(this)
    }
    override fun onMenuItemSelected(p0: MenuItem): Boolean {
        return false
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null   // avoid memory leaks
    }
}