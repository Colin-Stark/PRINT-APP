package com.collins.collins_print

import java.io.Serializable

class PrintOrder: Serializable {
    // Properties
    private var printType: PrintType = PrintType.PHOTO
    private var printSize: String = "4 x 6"
    private var quantity: Int = 1
    private var phoneNumber: Long = 0
    private var discountAmount: Double = 0.0
    private var discountCode: String = ""
    private var deliverySelected: Boolean = false
    private var taxAmount: Double = 0.0
    private var totalCost: Double = 0.0
    private var grandTotal: Double = 0.0

    // Constructor
    constructor(
        printType: PrintType,
        printSize: String,
        quantity: Int,
        phoneNumber: Long,
        discountCode: String,
        deliverySelected: Boolean
    ) {
        this.printType = printType
        this.printSize = printSize
        this.quantity = quantity
        this.phoneNumber = phoneNumber
        this.discountCode = discountCode
        this.deliverySelected = deliverySelected
    }

    // Mutable list of available sizes for each print type
    val photoSizes = listOf("4 x 6", "6 x 8", "8 x 12")
    val canvasSizes = listOf("12 x 16", "16 x 20", "18 x 24")

    // list of valid discount codes
    val validDiscountCodes = listOf("PRINT10", "PRINT20", "PRINT30","PRINT40", "PRINT50")

    // Delivery fee
    val deliveryFee: Double = 5.99

    val taxPercentage: Double = 0.13 // 13% tax

    // discount price
    val discount: Double = 0.3

    // Methods

    // get print type
    fun getPrintType(): PrintType{
        return this.printType
    }

    // get size
    fun getPrintSize(): String{
        return this.printSize
    }


    // get quantity
    fun getQuantity(): Int{
        return this.quantity
    }

    // get phone number
    fun getPhoneNumber(): Long{
        return this.phoneNumber
    }

    //get total cost
    fun getTotalCost(): Double{
        return this.totalCost
    }

    // get Tax amount
    fun getTaxAmount(): Double{
        return this.taxAmount
    }

    // get discount amount
    fun getDiscountAmount(): Double{
        return this.discountAmount
    }





    fun validatePhoneNumber(): Boolean {
        val phoneString = phoneNumber.toString()
        return phoneString.length == 10 && phoneString.all { it.isDigit() }
    }


    // Get available sizes based on print type
    fun getAvailableSizes(): List<String> {
        return when (printType) {
            PrintType.PHOTO -> photoSizes
            PrintType.CANVAS -> canvasSizes
        }
    }

    // validate selected size
    fun validateSize(): Boolean {
        val availableSizes = getAvailableSizes()
        return availableSizes.contains(printSize)
    }

    // validate quantity based on print type
    fun validateQuantity(): Boolean {
        return when (printType) {
            PrintType.PHOTO -> quantity in 1..10
            PrintType.CANVAS -> quantity in 3..10
        }
    }

    // validate discount code
    fun validateDiscountCode(): Boolean {
        return if (discountCode.isEmpty()) {
            true // No discount code entered, so it's valid
        } else {
            discountCode.uppercase().startsWith("PRINT") &&
                    validDiscountCodes.any { it.equals(discountCode, ignoreCase = false)
            }
        }
    }

    /* Calculate tax amount with a maximum cap of $15
     */
    fun calculateTax(amount: Double): Double {
        this.taxAmount = amount * taxPercentage
        return this.taxAmount
    }

        // Calculate total cost
    fun calculateTotalCost(): Double {
        //  Validate inputs
        if (!validatePhoneNumber() || !validateSize() || !validateQuantity() || !validateDiscountCode()) {
            return 0.0 // Invalid input, return 0.0
        }

        // Determine base price per print based on type and size
        val basePricePerPrint = when (printType) {
            PrintType.PHOTO -> when (printSize) {
                "4 x 6" -> 6.99
                "6 x 8" -> 8.99
                "8 x 12" -> 10.99
                else -> 0.0 // Invalid size
            }

            PrintType.CANVAS -> when (printSize) {
                "12 x 16" -> 14.99
                "16 x 20" -> 18.99
                "18 x 24" -> 22.99
                else -> 0.0 // Invalid size
            }
        }

        // Calculate total amount before discount and tax
        this.totalCost = basePricePerPrint * quantity

        // Apply discount if valid code is provided
        if (validateDiscountCode() && discountCode.isNotEmpty()) {
            this.discountAmount = this.totalCost * discount
            if(this.discountAmount > 15.0){
                this.discountAmount = 15.0
                15.0
            } else {
                this.discountAmount
            }
        }

        // Calculate tax on the amount after discount
        val amountAfterDiscount  = this.totalCost - this.discountAmount
        this.taxAmount = calculateTax(amountAfterDiscount)

        // Final cost calculation
        this.totalCost = amountAfterDiscount + this.taxAmount

        return totalCost
    }


    // Calculate grand total including delivery fee if selected
    fun calculateGrandTotal(): Double {
        this.grandTotal = calculateTotalCost()
        return if (deliverySelected) {
            this.grandTotal + deliveryFee
        } else {
            this.grandTotal
        }
    }


    override fun toString(): String {
        return """
            Print Order Details:
            --------------------
            Phone Number: $phoneNumber
            Print Type: $printType
            Print Size: $printSize
            Quantity: $quantity
            Delivery Selected: $deliverySelected
            
            Cost Breakdown:
            ----------------
            Subtotal: $${"%.2f".format(totalCost)}
            Discount Amount: $${"%.2f".format(discountAmount)}
            Tax Amount: $${"%.2f".format(taxAmount)}
            Delivery Fee: $${if (deliverySelected) "%.2f".format(deliveryFee) else "0.00"}
            Grand Total: $${"%.2f".format(calculateGrandTotal())}
        """.trimIndent()
    }



}