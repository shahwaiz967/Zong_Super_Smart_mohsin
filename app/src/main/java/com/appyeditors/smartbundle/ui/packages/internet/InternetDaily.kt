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

class InternetDaily : Fragment() {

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
                28,
                "Zong Daily 1 Hour YouTube",
                "0",
                "0",
                "0",
                "Unlimited",
                "1 Hour",
                "2 Inc. Tax",
                "*1987#",
                "-",
                "-",
                "Only YouTube!"
            )
        )
        productList.add(
            Package(
                2,
                "Zong Daily 4G (Daily Basic)",
                "0",
                "0",
                "0",
                "100 MB",
                "1 Day",
                "23",
                "*6464#",
                "-",
                "*102*4#",
                "For Activation Dial: *6464# >1 >1 >1 >1"
            )
        )
        productList.add(
            Package(
                6,
                "Zong Daily Data Max 4G Package",
                "0",
                "0",
                "0",
                "1 GB",
                "1 Day",
                "49",
                "*5#",
                "-",
                "*102*4#",
                "1 GB (500 MB YouTube)"
            )
        )
        productList.add(
            Package(
                224,
                "Zong Daily Social ",
                "0",
                "0",
                "0",
                "1.5 GB",
                "1 Day",
                "23",
                "*386#",
                "-",
                "-",
                "1.5 GB For One Day"
            )
        )
        productList.add(
            Package(
                22,
                "Zong DTO 1 Day ",
                "0",
                "0",
                "0",
                "1.5 GB",
                "1 Day",
                "25",
                "*47#",
                "-",
                "-",
                "1.5 GB Per Day(4 am-7 pm)"
            )
        )
        productList.add(
            Package(
                23,
                "Zong GNO 1 Day ",
                "0",
                "0",
                "0",
                "2.5 GB",
                "1 Day",
                "25",
                "GNO at 6464",
                "-",
                "-",
                "2.5 GB Per Day(1 am-9 am)"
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
