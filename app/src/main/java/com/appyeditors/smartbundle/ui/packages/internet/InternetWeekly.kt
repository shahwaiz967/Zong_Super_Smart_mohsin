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

class InternetWeekly : Fragment() {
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
                22,
                "Zong Weekly TikTok Offer",
                "0",
                "0",
                "0",
                "5 GB",
                "7 Day",
                "100",
                "*606#",
                "-",
                "*102*4#",
                "MB Valid between: valid for TikTok only."
            )
        )
        productList.add(
            Package(
                283,
                "Zong Weekly TikTok + YouTube Offer",
                "0",
                "0",
                "0",
                "8 GB",
                "7 Day",
                "169",
                "*570#",
                "-",
                "*102*4#",
                "MB Valid between: valid for TikTok and YouTube only."
            )
        )
        productList.add(
            Package(
                292,
                "Zong Weekly Social Offer",
                "500",
                "20",
                "200",
                "5 GB",
                "7 Day",
                "140",
                "*6688#",
                "-",
                "*102*4#",
                "Enjoy Whole Week!"
            )
        )
        productList.add(
            Package(
                343,
                "Zong Stay From Home Offer",
                "1000",
                "0",
                "0",
                "10 GB",
                "7 Day",
                "190",
                "*3434#",
                "-",
                "-",
                "10GB internet (6AM to 6PM) and 1000 Zong Minutes (6AM to 6PM)"
            )
        )
        productList.add(
            Package(
                45,
                "Zong Mega Data Offer",
                "0",
                "0",
                "0",
                "100 GB",
                "7 Day",
                "200",
                "*808#",
                "-",
                "*102*4#",
                "100GB internet (1AM to 9AM)"
            )
        )
        productList.add(
            Package(
                46,
                "Zong Super Weekly Offer",
                "0",
                "0",
                "0",
                "4 GB",
                "7 Day",
                "250",
                "*6464#",
                "-",
                "*102*4#",
                "This offer is not auto-recursive."
            )
        )
        productList.add(
            Package(
                67,
                "Zong Super Weekly Max",
                "5000",
                "100",
                "5000",
                "20 GB",
                "7 Day",
                "420",
                "*220#",
                "-",
                "*102*4#",
                "15 GB Data for YouTube"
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
        productList.add(
            Package(
                41,
                "Zong Super Weekly Plus Internet Sim",
                "0",
                "0",
                "0",
                "8 GB",
                "7 Day",
                "350",
                "*6666#",
                "-",
                "*102*4#",
                "Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                42,
                "Zong Super Weekly Max Internet Sim",
                "0",
                "0",
                "0",
                "25 GB",
                "7 Day",
                "450",
                "*6666#",
                "-",
                "*102*4#",
                "Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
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