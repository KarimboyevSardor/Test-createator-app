package com.sardor.testcreateator.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sardor.testcreateator.databinding.TestRvItemBinding
import com.sardor.testcreateator.models.Catigory

class CatigorysAdapter(var catigorys: MutableList<Catigory>, val onClick: (catigory: Catigory) -> Unit) : Adapter<CatigorysAdapter.CatigorysAdapterViewHolder>() {

    fun updateList(catigorys: MutableList<Catigory>) {
        val diffCallback = BaholashDiffUtil(this.catigorys, catigorys)
        val diffResult = DiffUtil.calculateDiff(diffCallback)
        this.catigorys = catigorys
        diffResult.dispatchUpdatesTo(this)  // faqat o'zgargan elementlarni yangilaydi
    }

    class BaholashDiffUtil(
        private val oldList: List<Catigory>,
        private val newList: List<Catigory>
    ) : DiffUtil.Callback() {

        override fun getOldListSize(): Int = oldList.size
        override fun getNewListSize(): Int = newList.size

        override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition] == newList[newItemPosition]
        }

        override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition] == newList[newItemPosition]
        }
    }

    inner class CatigorysAdapterViewHolder(val binding: TestRvItemBinding) : ViewHolder(binding.root) {
        fun onBind(catigory: Catigory) {
            binding.testTitle.text = catigory.name
            binding.testQuestionsCount.text = catigory.testCount.toString() + " ta savol"
            binding.testGoButton.setOnClickListener {
                onClick(catigory)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatigorysAdapterViewHolder {
        return CatigorysAdapterViewHolder(TestRvItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount() = catigorys.size

    override fun onBindViewHolder(holder: CatigorysAdapterViewHolder, position: Int) {
        holder.onBind(catigorys[position])
    }
}