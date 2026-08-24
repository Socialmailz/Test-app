package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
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
    assertEquals("sampl", appName)
  }

  @Test
  fun `test counter state operations`() {
    val viewModel = SampleViewModel()
    assertEquals(0, viewModel.uiState.value.counter)

    viewModel.setStep(5)
    viewModel.incrementCounter()
    assertEquals(5, viewModel.uiState.value.counter)

    viewModel.decrementCounter()
    assertEquals(0, viewModel.uiState.value.counter)

    viewModel.resetCounter()
    assertEquals(0, viewModel.uiState.value.counter)
  }

  @Test
  fun `test input submission logic`() {
    val viewModel = SampleViewModel()
    viewModel.onInputTextChange("Test Payload 123")
    viewModel.submitInput()

    assertEquals("Test Payload 123", viewModel.uiState.value.submittedText)
    assertEquals("", viewModel.uiState.value.inputText)
  }
}
