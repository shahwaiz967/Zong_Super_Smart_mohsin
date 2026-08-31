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

class China : Fragment() {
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

        productList.add(
            Package(
                1,
                "China Weekly IDD Bundle",
                "0",
                "525",
                "0",
                "0",
                "7 Day",
                " Rs 250 Inc. Tax",
                "'Sub CNAW' Send to 4083",
                "'Unsub CNAW' Send to 4083",
                "-",
                "FUP of 75 Minutes per day will be applicable"
            )
        )
        productList.add(
            Package(
                2,
                "China Monthly IDD Bundle",
                "0",
                "2250",
                "0",
                "0",
                "30 Day",
                " Rs 750 Inc. Tax",
                "'Sub CNAW' Send to 4083",
                "'Unsub CNAW' Send to 4083",
                "-",
                "FUP of 75 Minutes per day will be applicable"
            )
        )
        productList.add(
            Package(
                3,
                "China Monthly IDD Postpaid",
                "0",
                "2250",
                "0",
                "0",
                "30 Day",
                " Rs 750 Inc. Tax",
                "'Sub CNAW' Send to 4083",
                "'Unsub CNAW' Send to 4083",
                "-",
                "(Postpaid)FUP of 75 Minutes per day will be applicable"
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