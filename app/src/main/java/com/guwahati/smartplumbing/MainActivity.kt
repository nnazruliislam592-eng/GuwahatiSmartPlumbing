package com.guwahati.smartplumbing

import android.app.Activity
import android.app.DatePickerDialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import java.net.URLEncoder
import java.util.Calendar

class MainActivity : Activity() {
    private val blue = Color.rgb(18, 59, 104)
    private val pale = Color.rgb(239, 246, 253)
    private var lang = "en"
    private lateinit var nameInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var addressInput: EditText
    private lateinit var dateButton: Button
    private lateinit var timeSpinner: Spinner
    private lateinit var serviceSpinner: Spinner
    private var selectedDate = ""
    private var bookingMessage = ""

    private val services = listOf(
        "Pipe Leakage Repair", "Bathroom Fitting", "Kitchen Plumbing",
        "Water Tank Installation", "Tap & Shower Repair", "Drainage Cleaning", "Other Plumbing Work"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        render()
    }

    private fun t(en: String, hi: String, assamese: String): String = when (lang) {
        "hi" -> hi
        "as" -> assamese
        else -> en
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(28))
        }
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(24), dp(18), dp(24))
            setBackgroundColor(blue)
        }
        header.addView(label("🔧  GSP", 30, Color.WHITE, true, Gravity.CENTER))
        header.addView(label("Guwahati Smart Plumbing", 22, Color.WHITE, true, Gravity.CENTER))
        header.addView(label("Professional Plumbing Services", 14, Color.WHITE, false, Gravity.CENTER))
        content.addView(header, matchWrap())

        val languageRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER; setPadding(0, dp(12), 0, dp(8)) }
        listOf("English" to "en", "हिंदी" to "hi", "অসমীয়া" to "as").forEach { (title, code) ->
            val b = Button(this).apply {
                text = title
                isAllCaps = false
                textSize = 12f
                setOnClickListener { lang = code; render() }
            }
            languageRow.addView(b, LinearLayout.LayoutParams(0, dp(46), 1f).apply { setMargins(dp(3), 0, dp(3), 0) })
        }
        content.addView(languageRow)
        content.addView(label(t("Book a Plumbing Service", "प्लंबिंग सर्विस बुक करें", "প্লাম্বিং সেৱা বুক কৰক"), 21, blue, true))
        content.addView(label(t("Service", "सर्विस", "সেৱা"), 14, Color.DKGRAY, true))
        serviceSpinner = Spinner(this)
        serviceSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, services)
        content.addView(serviceSpinner, matchWrap())

        nameInput = field(t("Customer name", "ग्राहक का नाम", "গ্ৰাহকৰ নাম"))
        phoneInput = field(t("Customer mobile number", "ग्राहक का मोबाइल नंबर", "গ্ৰাহকৰ মোবাইল নম্বৰ"), android.text.InputType.TYPE_CLASS_PHONE)
        addressInput = field(t("Full address in Guwahati", "गुवाहाटी में पूरा पता", "গুৱাহাটীৰ সম্পূৰ্ণ ঠিকনা"), multiline = true)
        content.addView(nameInput, fieldParams())
        content.addView(phoneInput, fieldParams())
        content.addView(addressInput, fieldParams())

        content.addView(label(t("Preferred date", "पसंदीदा तारीख", "পছন্দৰ তাৰিখ"), 14, Color.DKGRAY, true))
        dateButton = Button(this).apply {
            text = t("Choose date", "तारीख चुनें", "তাৰিখ বাছনি কৰক")
            isAllCaps = false
            setOnClickListener { chooseDate() }
        }
        content.addView(dateButton, matchWrap())
        content.addView(label(t("Preferred time", "पसंदीदा समय", "পছন্দৰ সময়"), 14, Color.DKGRAY, true))
        timeSpinner = Spinner(this)
        timeSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listOf("Morning", "Afternoon", "Evening"))
        content.addView(timeSpinner, matchWrap())

        val submit = Button(this).apply {
            text = t("Prepare Booking Message", "बुकिंग संदेश तैयार करें", "বুকিং বাৰ্তা প্ৰস্তুত কৰক")
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(blue)
            setOnClickListener { prepareBooking() }
        }
        content.addView(submit, LinearLayout.LayoutParams(-1, dp(52)).apply { topMargin = dp(18) })

        val quote = Button(this).apply {
            text = t("Ask Price on WhatsApp", "WhatsApp पर कीमत पूछें", "WhatsApp-ত দাম সোধক")
            isAllCaps = false
            setOnClickListener { openWhatsApp("Hello, I would like to ask the price for your plumbing services.") }
        }
        content.addView(quote, matchWrap())
        val call = Button(this).apply {
            text = t("Call 9577003233", "कॉल करें 9577003233", "ফোন কৰক 9577003233")
            isAllCaps = false
            setOnClickListener { startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:9577003233"))) }
        }
        content.addView(call, matchWrap())
        content.addView(label("WhatsApp: 9864746227  •  Service area: Guwahati", 12, Color.GRAY, false, Gravity.CENTER))
        content.addView(label("English  •  অসমীয়া  •  हिन्दी", 12, Color.GRAY, false, Gravity.CENTER))

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun prepareBooking() {
        val customer = nameInput.text.toString().trim()
        val phone = phoneInput.text.toString().trim()
        val address = addressInput.text.toString().trim()
        if (customer.isEmpty() || phone.isEmpty() || address.isEmpty() || selectedDate.isEmpty()) {
            Toast.makeText(this, t("Please enter name, phone, address and date.", "कृपया नाम, फोन, पता और तारीख भरें।", "অনুগ্ৰহ কৰি নাম, ফোন, ঠিকনা আৰু তাৰিখ দিয়ক।"), Toast.LENGTH_LONG).show()
            return
        }
        val service = serviceSpinner.selectedItem.toString()
        val time = timeSpinner.selectedItem.toString()
        bookingMessage = "New plumbing booking - Guwahati Smart Plumbing\nCustomer: $customer\nPhone: $phone\nService: $service\nAddress: $address\nDate: $selectedDate\nTime: $time\nPlease contact the customer to confirm."
        android.app.AlertDialog.Builder(this)
            .setTitle("Booking details ready")
            .setMessage("To notify the business through BOTH channels, send the prepared message once in WhatsApp and once in SMS. Android will open each app; you must tap Send in each one.")
            .setPositiveButton("Open WhatsApp") { _, _ -> openWhatsApp(bookingMessage) }
            .setNeutralButton("Open SMS") { _, _ -> openSms(bookingMessage) }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun chooseDate() {
        val c = Calendar.getInstance()
        DatePickerDialog(this, { _, y, m, d ->
            selectedDate = String.format("%04d-%02d-%02d", y, m + 1, d)
            dateButton.text = selectedDate
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).apply {
            datePicker.minDate = System.currentTimeMillis() - 1000
        }.show()
    }

    private fun openWhatsApp(message: String) {
        val url = "https://wa.me/919864746227?text=" + URLEncoder.encode(message, "UTF-8")
        try { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
        catch (_: ActivityNotFoundException) { Toast.makeText(this, "Could not open WhatsApp or browser.", Toast.LENGTH_LONG).show() }
    }

    private fun openSms(message: String) {
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:9577003233")).apply { putExtra("sms_body", message) }
        try { startActivity(intent) }
        catch (_: ActivityNotFoundException) { Toast.makeText(this, "No SMS app found.", Toast.LENGTH_LONG).show() }
    }

    private fun field(hint: String, inputType: Int = android.text.InputType.TYPE_CLASS_TEXT, multiline: Boolean = false): EditText = EditText(this).apply {
        this.hint = hint
        this.inputType = if (multiline) android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE else inputType
        if (multiline) minLines = 2
        textSize = 16f
        setPadding(dp(12), dp(8), dp(12), dp(8))
        setBackgroundColor(pale)
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean, gravityValue: Int = Gravity.START): TextView = TextView(this).apply {
        this.text = text; textSize = size.toFloat(); setTextColor(color); gravity = gravityValue
        if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
        setPadding(0, dp(7), 0, dp(7))
    }

    private fun fieldParams() = LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(8); bottomMargin = dp(8) }
    private fun matchWrap() = LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT)
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
}
