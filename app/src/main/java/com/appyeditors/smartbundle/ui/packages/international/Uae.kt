package com.appyeditors.smartbundle.ui.packages.international

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.adapter.PacakagesAllAdapter
import com.appyeditors.smartbundle.model.Package
import com.appyeditors.smartbundle.databinding.FragmentMainBinding

class Uae : Fragment() {
    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!
    private val productList = ArrayList<Package>()
    private var adapter: PacakagesAllAdapter? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.setHasFixedSize(true)

        productList!!.add(
            Package(
                1,
                "UAE Data Roaming Bundle 1",
                "0",
                "0",
                "0",
                "2 GB",
                "7 Day",
                " Rs 999 Inc. Tax",
                "*4255#",
                "-",
                "-",
                "2GB - 7 Day Only Data Roaming Bundle"
            )
        )
        productList!!.add(
            Package(
                2,
                "UAE Data Roaming Bundle 2",
                "0",
                "0",
                "0",
                "4 GB",
                "15 Day",
                " Rs 1999 Inc. Tax",
                "*4255#",
                "-",
                "-",
                "4GB - 15 Day Only Data Roaming Bundle"
            )
        )

        adapter = PacakagesAllAdapter(requireContext(), productList)
        binding.recyclerView.adapter = adapter
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}