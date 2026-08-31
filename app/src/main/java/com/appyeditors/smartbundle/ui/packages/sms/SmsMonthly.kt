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

class SmsMonthly : Fragment() {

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

        loadSmsMonthlyPackages()

        adapter = PacakagesAllAdapter(requireContext(), productList)
        binding.recyclerView.adapter = adapter

        return binding.root
    }

    private fun loadSmsMonthlyPackages() {
        productList.add(
            Package(
                4543,
                "Zong Monthly SMS Bundle",
                "0",
                "0",
                "15000",
                "900 MB",
                "30 Day",
                "100",
                "*705#",
                "-",
                "-",
                "500 SMS/Day and 30 MB/Day Only For WhatsApp"
            )
        )
        productList.add(
            Package(
                3,
                "Zong Monthly Shandaar Package",
                "1000",
                "100",
                "1000",
                "1 GB",
                "30 Day",
                "305 Inc. Tax",
                "*1000#",
                "'Unsub Mahana' Send to 7091",
                "-",
                "Call set up charges of PKR 0.15 will be applicable on every call"
            )
        )
        productList.add(
            Package(
                120,
                "Zong Monthly Super Star Offer",
                "3000",
                "500",
                "3000",
                "8 GB",
                "30 Day",
                "575",
                "*7070#",
                "-",
                "-",
                "Enjoy Whole Month"
            )
        )
        productList.add(
            Package(
                131,
                "Zong Super Card",
                "Unlimited",
                "250",
                "Unlimited",
                "12 GB",
                "30 Day",
                "900",
                "*50#",
                "-",
                "-",
                "Enjoy Whole Month"
            )
        )
        productList.add(
            Package(
                142,
                "Zong Supreme Offer",
                "5000",
                "350",
                "5000",
                "20 GB",
                "30 Day",
                "999",
                "*3030#",
                "'Unsub 750' Send to 6464",
                "-",
                "Youtube 2 GB, WhatsApp Free"
            )
        )
        productList.add(
            Package(
                9,
                "Zong Monthly Super Offer",
                "5000",
                "450",
                "5000",
                "30 GB",
                "30 Day",
                "1299",
                "*4567#",
                "-",
                "-",
                "30GB (20GB, 6GB Youtube, 4GB WhatsApp)"
            )
        )
        productList.add(
            Package(
                163,
                "Zong Pro Offer",
                "10000",
                "600",
                "10000",
                "40 GB",
                "30 Day",
                "1400",
                "*1500#",
                "-",
                "-",
                "Enjoy Whole Month!"
            )
        )
        productList.add(
            Package(
                173,
                "Zong Pro Plus Offer",
                "10000",
                "600",
                "10000",
                "60 GB",
                "30 Day",
                "1400",
                "*7088#",
                "-",
                "-",
                "Enjoy Whole Month!"
            )
        )
        productList.add(
            Package(
                146,
                "Zong Digital Max Offer",
                "10000",
                "1000",
                "10000",
                "100 GB",
                "30 Day",
                "1500",
                "*7333#",
                "-",
                "-",
                "Now the streaming, chatting and calling will never stop"
            )
        )
        productList.add(
            Package(
                155,
                "Zong Family Bundle",
                "15000",
                "600",
                "15000",
                "60 GB",
                "30 Day",
                "2000",
                "*505#",
                "-",
                "-",
                "40 GB + 10 GB + 10 GB (Free WhatsApp and Free Facebook for 30 Days)"
            )
        )
        productList.add(
            Package(
                15,
                "Zong Postpaid 700 SMS ",
                "0",
                "0",
                "700",
                "0",
                "30 Day",
                "50 Inc. Tax",
                "-",
                "-",
                "-",
                "Subscribe this Offer From Franchise"
            )
        )
        productList.add(
            Package(
                16,
                "Zong Postpaid 300 SMS ",
                "0",
                "0",
                "300",
                "0",
                "30 Day",
                "25 Inc. Tax",
                "-",
                "-",
                "-",
                "Subscribe this Offer From Franchise"
            )
        )
        productList.add(
            Package(
                17,
                "Zong Postpaid Unlimited SMS",
                "0",
                "0",
                "Unlimited",
                "0",
                "30 Day",
                "90 Inc. Tax",
                "-",
                "-",
                "-",
                "Subscribe this Offer From Franchise"
            )
        )

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
