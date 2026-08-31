package com.appyeditors.smartbundle.ui.packages.internet

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.adapter.PacakagesAllAdapter
import com.appyeditors.smartbundle.model.Package
import com.appyeditors.smartbundle.databinding.FragmentMainBinding

class InternetThree : Fragment() {
    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    private val productList: ArrayList<Package> = ArrayList()
    private var adapter: PacakagesAllAdapter? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
        }


        productList.add(
            Package(
                1,
                "Zong 3 Day Bundle",
                "1000",
                "10",
                "0",
                "1 GB",
                "3 Day",
                "100",
                "*3433#",
                "-",
                "-",
                "Enjoy Full 3 Days"
            )
        )
        productList.add(
            Package(
                2,
                "Zong 3 Day Super Recharge Offer",
                "300",
                "25",
                "700",
                "1.5 GB",
                "3 Day",
                "50",
                "*3454#",
                "-",
                "-",
                "Note: This offer is only available for DG Khan, Rajanpur, Jampur, Taunsa Shareef"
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