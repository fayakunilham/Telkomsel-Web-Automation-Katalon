
package screenshot

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

class ScreenshotHelper {

	static String base = 'C:/Users/Hype/Katalon Studio/Telkomsel Web/Reports/Screenshots/'
	static String path
	static int shot = 1

	@Keyword
	static void startFolder(String testName = 'Login') {

		File baseDir = new File(base)
		baseDir.mkdirs()

		def folders = baseDir.listFiles()?.findAll {
			it.isDirectory() && it.name ==~ /^\d{3}_.*$/
		} ?: []

		int no = (folders.collect {
			it.name.substring(0, 3).toInteger()
		}.max() ?: 0) + 1

		path = "$base/${String.format('%03d', no)}_${testName}_${new Date().format('yyyyMMdd_HHmmss')}"

		new File(path).mkdirs()

		shot = 1
	}

	@Keyword
	static void takeShot(String name) {

		if (!path) {
			throw new IllegalStateException('Jalankan startFolder terlebih dahulu!')
		}

		String fileName = "${String.format('%03d', shot++)}_${name}.png"

		WebUI.takeScreenshot("$path/$fileName")
	}
}
