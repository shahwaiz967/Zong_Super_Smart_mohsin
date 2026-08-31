package com.appyeditors.smartbundle.ui.packages.sms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.appyeditors.smartbundle.adapter.PacakagesAllAdapter
import com.appyeditors.smartbundle.model.Package
import com.appyeditors.smartbundle.databinding.FragmentMainBinding

class SmsWeekly : Fragment() {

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
                "Zong SMS + WhatsApp Bundle",
                "0",
                "0",
                "1300",
                "200 MB",
                "7 Day",
                "35",
                "*702#",
                "'Unsub' Send to 700",
                "*102*2#",
                "200 MB Only For WhatsApp"
            )
        )
        productList.add(
            Package(
                13,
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
                24,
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
                35,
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
                46,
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
                57,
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


        adapter = PacakagesAllAdapter(requireContext(), productList)
        binding.recyclerView.adapter = adapter

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
