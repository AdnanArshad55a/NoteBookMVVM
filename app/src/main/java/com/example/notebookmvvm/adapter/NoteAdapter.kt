package com.example.notebookmvvm.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.notebookmvvm.databinding.NoteLayoutBinding
import com.example.notebookmvvm.fragment.HomeNoteFragmentDirections
import com.example.notebookmvvm.model.Note

class NoteAdapter : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    class NoteViewHolder(val binding: NoteLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)

    private val differCallback = object : DiffUtil.ItemCallback<Note>() {
        override fun areItemsTheSame(
            p0: Note,
            p1: Note
        ): Boolean {
            return p0.id == p1.id && p0.description == p1.description && p0.title == p1.title
        }

        override fun areContentsTheSame(
            p0: Note,
            p1: Note
        ): Boolean {
            return p0 == p1
        }


    }

    val differ = AsyncListDiffer(this, differCallback)
    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): NoteViewHolder {
        return NoteViewHolder(
            NoteLayoutBinding.inflate(
                LayoutInflater.from(p0.context), p0, false
            )
        )
    }

    override fun onBindViewHolder(
        p0: NoteViewHolder,
        p1: Int
    ) {
        val currentNote = differ.currentList[p1]
        p0.binding.noteTitle.text = currentNote.title
        p0.binding.noteDesc.text = currentNote.description
        p0.itemView.setOnClickListener {
            val direction = HomeNoteFragmentDirections.actionHomeNoteFragmentToEditNoteFragment(currentNote)
            it.findNavController().navigate(direction)
        }
    }

    override fun getItemCount(): Int {
        return differ.currentList.size

    }

}