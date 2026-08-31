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

class Saudia : Fragment() {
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
                2,
                "Saudia Arabia Bundle 1",
                "0",
                "15",
                "0",
                "0",
                "7 Day",
                "300 Inc. Tax ",
                "SMS SUB1 to 6966",
                "-",
                "-",
                "(Prepaid)Packages are Available for Saudia Arabia Mobily Network Only"
            )
        )
        productList!!.add(
            Package(
                3,
                "Saudia Arabia Bundle 2",
                "0",
                "40",
                "0",
                "0",
                "7 Day",
                "700 Inc. Tax ",
                "SMS SUB2 to 6966",
                "-",
                "-",
                "(Prepaid)Packages are Available for Saudia Arabia Mobily Network Only"
            )
        )
        productList!!.add(
            Package(
                4,
                "Saudia Arabia Bundle 3",
                "0",
                "90",
                "0",
                "0",
                "30 Day",
                "1200 Inc. Tax ",
                "*6911#",
                "-",
                "-",
                "(Prepaid)Packages are Available for Saudia Arabia Mobily Network Only"
            )
        )
        productList!!.add(
            Package(
                52,
                "Saudia Arabia Bundle 4",
                "0",
                "200",
                "0",
                "0",
                "30 Day",
                "2400 Inc. Tax ",
                "SMS SUB4 to 6966",
                "-",
                "-",
                "(Prepaid)Packages are Available for Saudia Arabia Mobily Network Only"
            )
        )
        productList!!.add(
            Package(
                53,
                "Saudia Arabia Bundle 5 Postpaid",
                "0",
                "90",
                "0",
                "0",
                "30 Day",
                "1200 Inc. Tax ",
                "SMS SUB5 to 6966",
                "-",
                "-",
                "(Postpaid)Packages are Available for Saudia Arabia Mobily Network Only"
            )
        )
        productList!!.add(
            Package(
                54,
                "Saudia Arabia Bundle 6 Postpaid",
                "0",
                "200",
                "0",
                "0",
                "30 Day",
                "2400 Inc. Tax ",
                "SMS SUB6 to 6966",
                "-",
                "-",
                "(Postpaid)Packages are Available for Saudia Arabia Mobily Network Only"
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