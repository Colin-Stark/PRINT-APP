package com.collins.collins_print

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.collins.collins_print.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder


class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // set the edtQuantity to disable keyboard input
//        binding.edtQuantity.showSoftInputOnFocus = false

        binding.printTypeToggleButton.check(binding.photoBtn.id)
        binding.sizeToggleButton.check(binding .smallSizeBtn.id)

        val minimumPhotoQuantityValue = 1
        val minimumCanvasQuantityValue = 3
        val maximumPrintQuantityValue = 10


        // Default size options is Photo
        binding.printTypeToggleButton.addOnButtonCheckedListener { group, checkedId, isChecked ->
            if (isChecked) {

                when (checkedId) {
                    binding.photoBtn.id -> {
                        binding.sizeToggleButton.check(binding.smallSizeBtn.id)
                        binding.smallSizeBtn.text = getString(R.string.sizeSmallPhotoToggleButton)
                        binding.mediumSizeBtn.text = getString(R.string.sizeMediumPhotoToggleButton)
                        binding.largeSizeBtn.text = getString(R.string.sizeLargePhotoToggleButton)
                        binding.edtQuantity.setText(minimumPhotoQuantityValue.toString())
                    }

                    binding.canvasBtn.id -> {
                        binding.sizeToggleButton.check(binding.smallSizeBtn.id)
                        binding.smallSizeBtn.text = getString(R.string.sizeSmallCanvasToggleButton)
                        binding.mediumSizeBtn.text = getString(R.string.sizeMediumCanvasToggleButton)
                        binding.largeSizeBtn.text = getString(R.string.sizeLargeCanvasToggleButton)
                        binding.edtQuantity.setText(minimumCanvasQuantityValue.toString())

                    }
                }
            }
        }

        // the reduce button listener should check the type of print selected and not reduce below the minimum value
        binding.reduceQtyBtn.setOnClickListener {
            val currentQuantity = binding.edtQuantity.text.toString().toInt()
            if (binding.printTypeToggleButton.checkedButtonId == binding.photoBtn.id && currentQuantity > minimumPhotoQuantityValue) {
                binding.edtQuantity.setText((currentQuantity - 1).toString())
            } else if (binding.printTypeToggleButton.checkedButtonId == binding.canvasBtn.id && currentQuantity > minimumCanvasQuantityValue) {
                binding.edtQuantity.setText((currentQuantity - 1).toString())
            }
        }

        // the increase button listener should not increase above the maximum value
        binding.increaseQtyBtn.setOnClickListener {
            val currentQuantity = binding.edtQuantity.text.toString().toInt()
            if (currentQuantity < maximumPrintQuantityValue) {
                binding.edtQuantity.setText((currentQuantity + 1).toString())
            }
        }

        // validate that phone number is 10 digits
        fun isPhoneNumberValid(phoneNumber: String): Boolean {
            if (phoneNumber.length != 10) {
                return false
            }
            return phoneNumber.all { it.isDigit() }
        }


        // submit button listener
        binding.submitBtn.setOnClickListener {
            val phoneNumber = binding.edtPhoneNumber.editText?.text.toString()

            // validate phone number
            if (isPhoneNumberValid(phoneNumber)) {
                binding.edtPhoneNumber.error = null
            } else {
                binding.edtPhoneNumber.error = "Phone number must be 10 digits"
                return@setOnClickListener
            }
            //  end of phone number validation

            // validate discount code
            val discountCode = binding.edtDiscountCode.editText?.text.toString().trim()

            if (discountCode.isEmpty()) {
                binding.edtDiscountCode.error = null // No discount code entered, so it's valid
            } else {
                if (discountCode.uppercase().startsWith("PRINT")) {
                    binding.edtDiscountCode.error = null // Valid discount code
                } else {
                    binding.edtDiscountCode.error = "Invalid discount code"
                }
            }
            // end of discount code validation

            val printType = if (binding.printTypeToggleButton.checkedButtonId == binding.photoBtn.id) {
                PrintType.PHOTO
            } else {
                PrintType.CANVAS
            }

            val printSize = when (binding.sizeToggleButton.checkedButtonId) {
                binding.smallSizeBtn.id -> binding.smallSizeBtn.text.toString()
                binding.mediumSizeBtn.id -> binding.mediumSizeBtn.text.toString()
                binding.largeSizeBtn.id -> binding.largeSizeBtn.text.toString()
                else -> ""
            }

            val quantity = binding.edtQuantity.text.toString().toInt()
            val deliverySelected = binding.deliverySwitch.isChecked

            // Create PrintOrder object
            val printOrder = PrintOrder(
                phoneNumber = phoneNumber.toLong(),
                printType = printType,
                printSize = printSize,
                quantity = quantity,
                discountCode = discountCode,
                deliverySelected = deliverySelected
            )

            if (printOrder.calculateTotalCost() == 0.0) {
                MaterialAlertDialogBuilder(this)
                    .setTitle("Order Summary")
                    .setMessage("There was an error calculating the total cost. Please check your inputs.")
                    .setPositiveButton("OK") { dialog, which ->
                        dialog.dismiss()
                    }
                    .show()
                return@setOnClickListener
            }

            if (!printOrder.validateDiscountCode()) {

                binding.edtDiscountCode.error = "Invalid discount code"
            } else {
                binding.edtDiscountCode.error = null
            }


            printOrder.calculateGrandTotal()

//            println(printOrder)
            // Send to printOrder to Summary Activity
            val summaryIntent = Intent(this, Summary::class.java)
            summaryIntent.putExtra("PRINT_ORDER", printOrder)
            startActivity(summaryIntent)

        }
        // end of submit button listener

    }
}