package com.example.myfirstapp


import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintSet
import androidx.recyclerview.widget.RecyclerView

class MahasiswaAdapter(private val datalist: List<Mahasiswa>)
    : RecyclerView.Adapter<MahasiswaAdapter.ViewHolder>(){
    @SuppressLint("ResourceType")
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val itemView = LayoutInflater.from(parent.context)
    }
    }
{
}