package com.collins.collins_print

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.collins.collins_print.databinding.ActivitySummaryBinding

class Summary : AppCompatActivity() {
    lateinit var binding: ActivitySummaryBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySummaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if(intent != null){
            val printSummary : PrintOrder = intent.getSerializableExtra("PRINT_ORDER") as PrintOrder

            println(printSummary)

//            binding.printTypeSummaryTxt.text = "Print Type: " + printSummary.getPrintType().toString()
//            binding.printSizeSummaryTxt.text = printSummary.getPrintSize()
//            binding.quantitySummaryTxt.text = printSummary.getQuantity().toString()
//            binding.totalSummaryTxt.text = printSummary.getTotalCost().toString()
//            binding.taxSummaryTxt.text = printSummary.getTaxAmount().toString()
//            binding.grandTotalSummaryTxt.text = printSummary.calculateGrandTotal().toString()
//            binding.printTypeTextView.text = "Print Type: " + printSummary.printType.toString().lowercase()
//            binding.sizeTextView.text = "Size: " + printSummary.size.toString().lowercase()
//            binding.quantityTextView.text = "Quantity: " + printSummary.quantity.toString()
//            binding.totalCostTextView.text = String.format("Total Cost: $%.2f", printSummary.totalCost())

            binding.printTypeSummaryTxt.text = getString(R.string.print_type_summary, printSummary.getPrintType().toString())
            binding.printSizeSummaryTxt.text = getString(R.string.size_summary, printSummary.getPrintSize())
            binding.quantitySummaryTxt.text = getString(R.string.quantity_summary, printSummary.getQuantity())
            binding.phoneSummaryTxt.text = getString(R.string.phone_summary, printSummary.getPhoneNumber())
            binding.discountTxtView.text = getString(R.string.discount_summary, printSummary.getDiscountAmount())
            binding.totalSummaryTxt.text = getString(R.string.subtotal_summary, printSummary.getTotalCost())
            binding.taxSummaryTxt.text = getString(R.string.tax_summary, printSummary.getTaxAmount())
            binding.grandTotalSummaryTxt.text = getString(R.string.total_summary, printSummary.calculateGrandTotal())






        }

    }
}