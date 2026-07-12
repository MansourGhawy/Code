package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.security.SecurityUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("تفعيل ميزان الدار", appName)
  }

  @Test
  fun `verify keygen salt and encryption match requirements`() {
    val salt = SecurityUtils.getSalt()
    assertEquals("MizanAlDarSecureSalt2026_Mansour", salt)
  }

  @Test
  fun `verify standard key format matching pattern`() {
    val sampleDevice = "MZ-7F4B-92CD"
    val standardKey = SecurityUtils.generateStandardKey(sampleDevice)
    // Format should be ACT-XXXX-XXXX
    assertTrue(standardKey.startsWith("ACT-"))
    assertEquals(13, standardKey.length)
  }
}
