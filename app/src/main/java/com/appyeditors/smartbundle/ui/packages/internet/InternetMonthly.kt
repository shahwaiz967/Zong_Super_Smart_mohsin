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

class InternetMonthly : Fragment() {
    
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
                2,
                "Zong Monthly Social Mini Offer",
                "0",
                "0",
                "0",
                "6 GB",
                "30 Day",
                "170",
                "*250#",
                "-",
                "*102*4#",
                "MB Valid between: valid for Facebook and WhatsApp only."
            )
        )
        productList.add(
            Package(
                3,
                "Zong Monthly IMO Offer",
                "0",
                "0",
                "0",
                "2.5 GB",
                "30 Day",
                "100",
                "*466#",
                "-",
                "*102*4#",
                "MB Valid between: valid for IMO only."
            )
        )
        productList.add(
            Package(
                4,
                "Zong Monthly WhatsApp and IMO Plus Offer",
                "200",
                "30",
                "0",
                "5 GB",
                "30 Day",
                "270",
                "*4000#",
                "-",
                "*102*4#",
                "MB Valid between: valid for WhatsApp and IMO only."
            )
        )
        productList.add(
            Package(
                5,
                "Zong Monthly WhatsApp Offer",
                "0",
                "0",
                "0",
                "5 GB",
                "30 Day",
                "120",
                "*247#",
                "-",
                "*102*4#",
                "MB Valid between: valid for WhatsApp only."
            )
        )
        productList.add(
            Package(
                132,
                "Zong Monthly Social Offer",
                "250",
                "50",
                "250",
                "12 GB",
                "30 Day",
                "350",
                "*6000#",
                "-",
                "-",
                "12 GB for All Social Media"
            )
        )
        productList.add(
            Package(
                633,
                "Zong Monthly 5 GB Super",
                "0",
                "0",
                "0",
                "5 GB",
                "30 Day",
                "400",
                "*3#",
                "-",
                "*102*4#",
                "5 GB Full Enjoy!"
            )
        )
        productList.add(
            Package(
                612,
                "Zong Monthly 20 GB Super Plus",
                "0",
                "0",
                "0",
                "20 GB",
                "30 Day",
                "700",
                "*3#",
                "-",
                "*102*4#",
                "20 GB(10GB 1am-9am)"
            )
        )
        productList.add(
            Package(
                712,
                "Zong Monthly 40 GB Super Max",
                "0",
                "0",
                "0",
                "40 GB",
                "30 Day",
                "1000",
                "*6#",
                "-",
                "*102*4#",
                "40 GB(20 GB 1am-9am)"
            )
        )
        productList.add(
            Package(
                312,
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
                912,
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
                166,
                "Zong Monthly Internet Sim 9 GB",
                "0",
                "0",
                "0",
                "9 GB",
                "30 Day",
                "785",
                "*6666#",
                "-",
                "*102*4#",
                "4GB + 5GB(4am-4pm) Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                17,
                "Zong Internet SIM Monthly 27 GB",
                "0",
                "0",
                "0",
                "27 GB",
                "30 Day",
                "1250",
                "*6666#",
                "-",
                "*102*4#",
                "12GB + 15GB(4am-4pm) Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                18,
                "Zong Internet SIM Monthly 65 GB",
                "0",
                "0",
                "0",
                "65 GB",
                "30 Day",
                "2100",
                "*6666#",
                "-",
                "*102*4#",
                "Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                19,
                "Zong Internet SIM Exclusive Monthly 175 GB",
                "0",
                "0",
                "0",
                "175 GB",
                "30 Day",
                "3300",
                "-",
                "-",
                "*102*4#",
                "175GB (Inc. 100 GB from 1AM – 9AM) Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                20,
                "Zong Internet SIM 3 Months 5 GB",
                "0",
                "0",
                "0",
                "5 GB",
                "90 Day",
                "785",
                "*6666#",
                "-",
                "*102*4#",
                "3 GB Per Month Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                215,
                "Zong Internet SIM 3 Months 15 GB",
                "0",
                "0",
                "0",
                "15 GB",
                "90 Day",
                "1300",
                "*6666#",
                "-",
                "*102*4#",
                "12 GB Per Month Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                214,
                "Zong Internet SIM 3 Months 65 GB",
                "0",
                "0",
                "0",
                "65 GB",
                "90 Day",
                "5750",
                "*6666#",
                "-",
                "*102*4#",
                "12 GB Per Month Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                213,
                "Zong Internet SIM 6 Months 105 GB",
                "0",
                "0",
                "0",
                "105 GB",
                "180 Day",
                "12500",
                "*6666#",
                "-",
                "*102*4#",
                "105 GB + 30 GB(4am-4pm) Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                212,
                "Zong Internet SIM 1 Year 105 GB",
                "0",
                "0",
                "0",
                "105 GB",
                "180 Day",
                "23000",
                "*6666#",
                "-",
                "*102*4#",
                "105 GB + 30 GB(4am-4pm) Go to your nearest CSC/Franchise or a Zong retailer and get your internet SIM."
            )
        )
        productList.add(
            Package(
                24,
                "Zong Postpaid ZData 20 GB",
                "0",
                "0",
                "0",
                "20 GB",
                "30 Day",
                "1000 Inc. Tax",
                "*567#",
                "-",
                "-",
                "Activation points: *567#, 310 Smart IVR, My Zong APP, *310#, E-Care, Online Shop."
            )
        )
        productList.add(
            Package(
                25,
                "Zong Postpaid ZData 10 GB",
                "0",
                "0",
                "0",
                "10 GB",
                "30 Day",
                "600 Inc. Tax",
                "*567#",
                "-",
                "-",
                "Activation points: *567#, 310 Smart IVR, My Zong APP, *310#, E-Care, Online Shop."
            )
        )
        productList.add(
            Package(
                26,
                "Zong Postpaid ZData 3 GB",
                "0",
                "0",
                "0",
                "3 GB",
                "30 Day",
                "250 Inc. Tax",
                "*567#",
                "-",
                "-",
                "Activation points: *567#, 310 Smart IVR, My Zong APP, *310#, E-Care, Online Shop."
            )
        )
        productList.add(
            Package(
                27,
                "Zong Postpaid YouTube 25 GB",
                "0",
                "0",
                "0",
                "25 GB",
                "30 Day",
                "800 Inc. Tax",
                "*567#",
                "-",
                "-",
                "Activation points: *567#, 310 Smart IVR, My Zong APP, *310#, E-Care, Online Shop."
            )
        )
        productList.add(
            Package(
                28,
                "Zong Postpaid YouTube 12 GB",
                "0",
                "0",
                "0",
                "12 GB",
                "30 Day",
                "500 Inc. Tax",
                "*567#",
                "-",
                "-",
                "Activation points: *567#, 310 Smart IVR, My Zong APP, *310#, E-Care, Online Shop."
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