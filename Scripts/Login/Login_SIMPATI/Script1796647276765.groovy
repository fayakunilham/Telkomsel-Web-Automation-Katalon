import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

// ========================================
// VERIFIKASI TOMBOL LANJUT MENJELAJAH
// ========================================
WebUI.click(findTestObject('Object Repository/Page_Beranda  Telkomsel/source_Login_header-revamp-intro__caret-icon'))

// ========================================
// VERIFIKASI HALAMAN PILIHAN LAYANAN LOGIN
// ========================================
WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/h1_Masuk ke Akun Telkomsel'), 'Masuk ke Akun Telkomsel')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/p_Masuk sesuai layanan Telkomsel yang digunakan'), 
    'Masuk sesuai layanan Telkomsel yang digunakan')

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Masuk ke SIMPATI'), 0)

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Masuk ke Halo'))

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_Login_Service_Options')

// ========================================
// MEMILIH LAYANAN SIMPATI
// ========================================
WebUI.click(findTestObject('Object Repository/Page_Beranda  Telkomsel/span_Masuk ke SIMPATI'))

// ========================================
// VERIFIKASI HALAMAN LOGIN SIMPATI
// ========================================
WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/h1_Masuk ke Akun SIMPATI'), 'Masuk ke Akun SIMPATI')

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/div_Masuk ke Akun SIMPATI_enter-identifier-banner'))

WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/p_Cek Kuota, Akses Fitur Favoritmu, dan dap_1f9893'), 
    'Cek Kuota, Akses Fitur Favoritmu, dan dapatkan Penawaran Menarik!')

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/input_Masuk ke Akun SIMPATI_enter-identifier-input'))

WebUI.verifyElementNotClickable(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Masuk'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Masuk'))

// ========================================
// PERSIAPAN INPUT NOMOR HP
// ========================================
WebUI.click(findTestObject('Object Repository/Page_Beranda  Telkomsel/body_Masuk ke Akun SIMPATI  Cek Kuota, Akse_5791ab'))

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Ready_To_Input_Phone_Number')

// ========================================
// MENGAMBIL DATA NOMOR HP DARI DATA FILES
// ========================================
def loginData = findTestData('Login_Data')

String noHP = loginData.getValue('no_hp', 1)

WebUI.comment('Nomor HP dari Data Files: ' + noHP)

// ========================================
// INPUT NOMOR HP
// ========================================
WebUI.setText(findTestObject('Object Repository/Page_Beranda  Telkomsel/input_Masuk ke Akun SIMPATI_enter-identifier-input'), 
    noHP)

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Input_Phone_Number')

// ========================================
// VERIFIKASI TOMBOL MASUK AKTIF
// ========================================
WebUI.verifyElementClickable(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Masuk'))

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_Login_Button_Clickable')

// ========================================
// MENJALANKAN PROSES LOGIN
// ========================================
WebUI.click(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Masuk'))

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Submit_Login')

// ========================================
// VERIFIKASI HALAMAN OTP
// ========================================
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/img_Verifikasi OTP_h-full object-contain'))

WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/h1_Verifikasi OTP'), 'Verifikasi OTP')

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/div_Verifikasi OTP_flex gap-4'))

// WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/span_Kode OTP berhasil dikirim'))

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_OTP_Page')

WebUI.delay(5)


// ========================================
// VERIFIKASI TOMBOL VERIFIKASI BELUM AKTIF
// ========================================

WebUI.verifyElementNotClickable(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Verifikasi'))

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_Button_Verifikasi_Disabled')

// ========================================
// MENUNGGU TOMBOL VERIFIKASI AKTIF
// ========================================
def verifyButton = findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Verifikasi')

boolean buttonReady = false

// Menunggu tombol bisa diklik maksimal 60 detik
for (int i = 0; i < 60; i++) {
    if (WebUI.verifyElementClickable(verifyButton, FailureHandling.OPTIONAL)) {
        buttonReady = true

        WebUI.comment('Tombol Verifikasi sudah aktif')

        break
    }
    
    WebUI.delay(1)
}

// ========================================
// VALIDASI STATUS TOMBOL VERIFIKASI
// ========================================
// Jika tombol belum aktif
if (!(buttonReady)) {
    KeywordUtil.markFailedAndStop('Timeout: Tombol Verifikasi belum aktif')
}

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_Button_Verifikasi_Enabled')

WebUI.verifyElementClickable(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Verifikasi'))

// ========================================
// MENJALANKAN PROSES VERIFIKASI OTP
// ========================================
// Klik tombol ketika sudah aktif
WebUI.click(verifyButton)

WebUI.delay(5)

// ========================================
// MENGAMBIL DATA LINK HALAMAN USER SIMPATI
// ========================================
def LinkData = findTestData('Link')

String LinkUserSIMPATI = LinkData.getValue('Link_User_SIMPATI', 1)

// ========================================
// VERIFIKASI LOGIN BERHASIL
// ========================================
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/img_Login Berhasil, Selamat Datang_w-full h_41c932'))

WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/h1_Login Berhasil, Selamat Datang'), 'Login Berhasil, Selamat Datang!')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/p_Yuk cek kuota, akses fitur favorit, dan d_1326a2'), 
    'Yuk cek kuota, akses fitur favorit, dan dapatkan penawaran menarik!')

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_Login_Success')

// ========================================
// VERIFIKASI TOMBOL LANJUT MENJELAJAH
// ========================================
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Lanjut Menjelajah'))

// ========================================
// VERIFIKASI TOMBOL LIHAT AKUN
// ========================================
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Lihat Akun'))

WebUI.verifyElementClickable(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Lihat Akun'))

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_Lihat_Akun_Button')

// ========================================
// KLIK LIHAT AKUN
// ========================================
// Klik tombol Lihat Akun
WebUI.click(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Lihat Akun'))

WebUI.delay(5)

// ========================================
// VERIFIKASI HALAMAN USER SIMPATI
// ========================================
// Verifikasi URL halaman SIMPATI
WebUI.verifyMatch(WebUI.getUrl(), LinkUserSIMPATI, false)

CustomKeywords.'screenshot.ScreenshotHelper.takeShot'('Verify_SIMPATI_User_Page')

// Menampilkan hasil verifikasi
WebUI.comment('Berhasil masuk ke halaman SIMPATI')

// ========================================
// VERIFIKASI IDENTITAS LAYANAN SIMPATI
// ========================================
WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/img_Gunakan_header-revamp-main__brand-image'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_Beranda  Telkomsel/span_SIMPATI'))

// ========================================
// VERIFIKASI BAGIAN REKOMENDASI
// ========================================
WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/h2_Rekomendasi Untukmu'), 'Rekomendasi Untukmu')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/button_Lihat Semua'), 'Lihat Semua')

// ========================================
// VERIFIKASI PRODUK TELKOMSEL
// ========================================
WebUI.verifyElementText(findTestObject('Object Repository/Page_Beranda  Telkomsel/h2_Produk Telkomsel Lainnya'), 'Produk Telkomsel Lainnya')

