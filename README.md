# Collins_PRINT

An Android application designed for creating and placing custom print orders for photos and canvases. This app allows users to select print types, sizes, quantities, and add delivery options, providing a seamless ordering experience with order summaries and confirmations.

## Features

- **Print Type Selection**: Choose between Photo or Canvas prints.
- **Size Options**:
  - Photo: 4x6, 6x8, 8x12 inches
  - Canvas: 12x16, 16x20, 18x24 inches
- **Quantity Adjustment**: Increase or decrease the number of prints.
- **Phone Number Input**: Enter contact information for the order.
- **Discount Code**: Optional discount application.
- **Delivery Option**: Add delivery for an additional fee ($5.99).
- **Order Summary**: View detailed order breakdown including subtotal, tax (13%), and total.
- **Order Confirmation**: Receive confirmation after placing the order.

## Screenshots

![App Design](screenshot/app_design.png)

## Installation

### Prerequisites
- Android Studio (latest version recommended)
- Android SDK API 24 or higher
- Kotlin 1.9.0 or higher

### Steps
1. Clone the repository:
   ```
   git clone https://github.com/Colin-Stark/PRINT-APP.git
   ```
2. Open the project in Android Studio.
3. Sync the project with Gradle files.
4. Build and run the app on an emulator or physical device.

## Usage

1. Launch the app.
2. Select the print type (Photo or Canvas).
3. Choose the desired size.
4. Adjust the quantity using the +/- buttons.
5. Enter your phone number.
6. (Optional) Enter a discount code.
7. (Optional) Toggle delivery option.
8. Tap "Place Order" to proceed.
9. Review the order summary and confirm.

## Technologies Used

- **Language**: Kotlin
- **Framework**: Android SDK
- **UI**: Material Design Components
- **Build Tool**: Gradle
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 36

## Project Structure

- `app/src/main/java/`: Main source code
  - `MainActivity.kt`: Main activity for order creation
  - `Summary.kt`: Activity for order summary and confirmation
- `app/src/main/res/`: Resources (layouts, strings, etc.)
- `app/build.gradle.kts`: App-level build configuration
- `build.gradle.kts`: Project-level build configuration

## Contributing

This project is part of a Mobile Application Programming course at Seneca College. Contributions are welcome for improvements and bug fixes.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Author

- **Colin Stark** - [GitHub](https://github.com/Colin-Stark)