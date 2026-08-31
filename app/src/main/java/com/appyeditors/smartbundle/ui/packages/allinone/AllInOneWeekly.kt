package com.appyeditors.smartbundle.ui.packages.allinone

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.adapter.PacakagesAllAdapter
import com.appyeditors.smartbundle.model.Package
import com.appyeditors.smartbundle.databinding.FragmentMainBinding

class AllInOneWeekly : Fragment() {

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

        populatePackages()

        adapter = PacakagesAllAdapter(requireContext(), productList)
        binding.recyclerView.adapter = adapter

        return binding.root
    }

    private fun populatePackages() {
        productList.add(
            Package(
                45,
                "Zong Weekly Azadi Package",
                "10000",
                "1000",
                "5000",
                "80 GB",
                "7 Day",
                "500",
                "*1600#",
                "-",
                "-",
                "Enjoy Whole Week!"
            )
        )
        productList.add(
            Package(
                6,
                "Zong Weekly Call Package",
                "2000",
                "30",
                "2000",
                "0",
                "7 Day",
                "140",
                "*4141#",
                "-",
                "-",
                "Call set up charges of Rs. 0.15 inc. tax will be applicable on every call"
            )
        )
        productList.add(
            Package(
                1,
                "Zong Weekly HLO Package",
                "Unlimited",
                "100",
                "Unlimited",
                "12 GB",
                "7 Day",
                "370",
                "*70#",
                "-",
                "-",
                "Call set up charges of Rs. 0.15 inc. tax will be applicable on every call"
            )
        )
        productList.add(
            Package(
                2,
                "Zong Weekly All in One Package",
                "5000",
                "60",
                "5000",
                "4 GB",
                "7 Day",
                "240",
                "*707#",
                "-",
                "-",
                "Dial *707# or *6464# > 4 > 1 > 2"
            )
        )
        productList.add(
            Package(
                32,
                "Zong Weekly Super Plus Package",
                "Unlimited",
                "60",
                "Unlimited",
                "8 GB",
                "7 Day",
                "350",
                "*20#",
                "-",
                "-",
                "Enjoy Whole Week!"
            )
        )
        productList.add(
            Package(
                3,
                "Zong Weekly Premium Package",
                "Unlimited",
                "180",
                "Unlimited",
                "30 GB",
                "7 Day",
                "440",
                "*225#",
                "-",
                "-",
                "Enjoy Whole Week!"
            )
        )
        productList.add(
            Package(
                4,
                "Zong Weekly Pro Package",
                "5000",
                "250",
                "5000",
                "40 GB",
                "7 Day",
                "460",
                "*794#",
                "-",
                "-",
                "Enjoy Whole Week!"
            )
        )
        productList.add(
            Package(
                5,
                "Zong Weekly Shandaar Package",
                "500",
                "40",
                "500",
                "500 MB",
                "7 Day",
                "120 Inc. Tax",
                "*7#",
                "-",
                "-",
                "Call set up charges of Rs. 0.15 inc. tax will be applicable on every call"
            )
        )

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
