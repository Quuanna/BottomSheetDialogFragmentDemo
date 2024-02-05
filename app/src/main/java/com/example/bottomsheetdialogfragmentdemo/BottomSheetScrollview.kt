package com.example.bottomsheetdialogfragmentdemo

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bottomsheetdialogfragmentdemo.databinding.DialogMyBottomSheetWBinding
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class BottomSheetScrollview : BottomSheetDialogFragment() {
    private var _binding: DialogMyBottomSheetWBinding? = null
    private val binding get() = _binding
    private lateinit var myAdapter: MyAdapter


    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        _binding = DialogMyBottomSheetWBinding.inflate(LayoutInflater.from(context))
        binding?.root?.let { dialog.setContentView(it) }


        return dialog
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        initView()
        return super.onCreateView(inflater, container, savedInstanceState)
    }

    private fun initView() {
        binding?.apply {
            recycleView.layoutManager =
                LinearLayoutManager(requireContext(), RecyclerView.VERTICAL, false)
            myAdapter = MyAdapter(
                arrayListOf(
                    "1",
                    "2",
                    "3",
                    "4",
                    "5",
                    "6",
                    "7",
                    "8",
                    "9",
                    "10",
                    "1",
                    "2",
                    "3",
                    "4",
                    "5",
                    "6",
                    "7",
                    "8",
                    "9",
                    "10",
                    "1",
                    "2",
                    "3",
                    "4",
                    "5",
                    "6",
                    "7",
                    "8",
                    "9",
                    "10"
                )
            )
            recycleView.adapter = myAdapter
        }
    }

    override fun onStart() {
        super.onStart()
        setExpandedHeight(0.9) // 展开到螢幕高度的90%
    }

    private fun setExpandedHeight(heightPercentage: Double) {
        // 取螢幕高度
        val screenHeight = resources.displayMetrics.heightPixels
        //拿到系統的 bottom_sheet
        val view: FrameLayout? =
            dialog?.findViewById(com.google.android.material.R.id.design_bottom_sheet)
        //獲取behavior
        view?.let {
            val behavior = BottomSheetBehavior.from(it)
            //設定彈出高度
            val desiredHeight = (screenHeight * heightPercentage).toInt()
            behavior.peekHeight = desiredHeight
            behavior.setMaxHeight(desiredHeight)
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}