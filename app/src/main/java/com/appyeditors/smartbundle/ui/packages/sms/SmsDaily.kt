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

class SmsDaily : Fragment() {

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
                "500",
                "31 MB",
                "1 Day",
                "10",
                "*700#",
                "'Unsub' Send to 700",
                "*102*2#",
                "30 MB Only For WhatsApp"
            )
        )
        productList.add(
            Package(
                2,
                "Zong Full Gup Shup Offer",
                "75",
                "0",
                "100",
                "30 MB",
                "1 Day",
                "5 Inc. Tax",
                "*118*1#",
                "'Unsub' Send to 1181",
                "-",
                "30 MB Valid between(Whatsapp Only), Offer is renewed daily at mid-night"
            )
        )
        productList.add(
            Package(
                3,
                "Zong Super Sixer Package",
                "Unlimited",
                "0",
                "500",
                "1 MB",
                "1 Day",
                "8 Inc. Tax",
                "*666#",
                "'Unsub' Send to 666111",
                "-",
                "Onnet Mins and SMS valid for 6am-6pm"
            )
        )
        productList.add(
            Package(
                6,
                "Zong Shandaar Package",
                "Unlimited",
                "0",
                "800",
                "50 MB",
                "1 Day",
                "17 Inc. Tax",
                "*999#",
                "-",
                "-",
                "Subscription is valid for one calendar day. The offer will not be autorecursive and will expire at midnight"
            )
        )
        productList.add(
            Package(
                8,
                "Zong Hello 1 Din Plus",
                "150",
                "0",
                "150",
                "50 MB",
                "1 Day",
                "13 Inc. Tax",
                "*2200*1#",
                "'Unsub' Send to 4952",
                "-",
                "The offer will be autorecursive, provided customer has sufficient balance"
            )
        )
        productList.add(
            Package(
                9,
                "Zong Flutter Offer",
                "120",
                "0",
                "120",
                "50 MB",
                "1 Day",
                "12 Inc. Tax",
                "*118*2#",
                "'Unsub' Send to 7171",
                "-",
                "Offer will deactivate midnight at same day"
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
