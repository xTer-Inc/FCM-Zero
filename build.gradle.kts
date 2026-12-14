import java.util.Base64

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.google.devtools.ksp) apply false
  alias(libs.plugins.secrets) apply false
  alias(libs.plugins.google.services) apply false
}

// On clean CI checkouts (e.g. GitHub Actions) where gitignored debug.keystore is absent,
// restore it from the committed debug.keystore.base64 so :app:validateSigningDebug succeeds.
run {
  val debugKeystoreFile = rootProject.file("debug.keystore")
  val debugKeystoreBase64File = rootProject.file("debug.keystore.base64")
  if (!debugKeystoreFile.exists() && debugKeystoreBase64File.exists()) {
    val cleanedBase64 = debugKeystoreBase64File.readText().replace("\\s".toRegex(), "")
    debugKeystoreFile.writeBytes(Base64.getMimeDecoder().decode(cleanedBase64))
  }
}
