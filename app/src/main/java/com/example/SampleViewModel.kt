package com.example

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class TestStatus {
  IDLE,
  RUNNING,
  PASSED,
  FAILED
}

data class TestCase(
  val id: String,
  val name: String,
  val category: String,
  val description: String,
  val status: TestStatus = TestStatus.IDLE,
  val durationMs: Long = 0,
  val message: String = ""
)

data class SampleUiState(
  val counter: Int = 0,
  val counterStep: Int = 1,
  val inputText: String = "",
  val submittedText: String = "",
  val isToggleActive: Boolean = true,
  val selectedEnvironment: String = "Local Mock",
  val sliderValue: Float = 50f,
  val isRunningSuite: Boolean = false,
  val testCases: List<TestCase> = listOf(
    TestCase(
      id = "tc_01",
      name = "State Persistence & Sync",
      category = "Unit",
      description = "Validates counter state transitions and step calculations."
    ),
    TestCase(
      id = "tc_02",
      name = "Form Input Sanitization",
      category = "Validation",
      description = "Verifies regex constraints, non-empty bounds, and trim handling."
    ),
    TestCase(
      id = "tc_03",
      name = "Async Latency & Timeout",
      category = "Integration",
      description = "Simulates network response handling with debounce and delay."
    ),
    TestCase(
      id = "tc_04",
      name = "Boundary & Overflow Check",
      category = "Edge Case",
      description = "Ensures integer bounds, negative numbers, and slider ranges."
    ),
    TestCase(
      id = "tc_05",
      name = "UI TestTag Hierarchy",
      category = "Accessibility",
      description = "Confirms test tags are assigned to all interactive elements."
    )
  ),
  val logs: List<String> = listOf("System initialized. Ready for testing.")
)

class SampleViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(SampleUiState())
  val uiState: StateFlow<SampleUiState> = _uiState.asStateFlow()

  private val timeFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())

  private fun addLog(message: String) {
    val timestamp = timeFormat.format(Date())
    _uiState.update { it.copy(logs = listOf("[$timestamp] $message") + it.logs.take(49)) }
  }

  fun incrementCounter() {
    _uiState.update { state ->
      val newCount = state.counter + state.counterStep
      state.copy(counter = newCount)
    }
    addLog("Counter incremented by ${_uiState.value.counterStep} -> ${_uiState.value.counter}")
  }

  fun decrementCounter() {
    _uiState.update { state ->
      val newCount = state.counter - state.counterStep
      state.copy(counter = newCount)
    }
    addLog("Counter decremented by ${_uiState.value.counterStep} -> ${_uiState.value.counter}")
  }

  fun resetCounter() {
    _uiState.update { it.copy(counter = 0) }
    addLog("Counter reset to 0")
  }

  fun setStep(step: Int) {
    _uiState.update { it.copy(counterStep = step) }
    addLog("Step size set to $step")
  }

  fun onInputTextChange(text: String) {
    _uiState.update { it.copy(inputText = text) }
  }

  fun submitInput() {
    val current = _uiState.value.inputText
    if (current.isNotBlank()) {
      _uiState.update { it.copy(submittedText = current.trim(), inputText = "") }
      addLog("Submitted test payload: \"${current.trim()}\"")
    }
  }

  fun clearInput() {
    _uiState.update { it.copy(inputText = "", submittedText = "") }
    addLog("Input fields cleared")
  }

  fun toggleSwitch(enabled: Boolean) {
    _uiState.update { it.copy(isToggleActive = enabled) }
    addLog("Assertion strict mode: $enabled")
  }

  fun selectEnvironment(env: String) {
    _uiState.update { it.copy(selectedEnvironment = env) }
    addLog("Environment changed to: $env")
  }

  fun updateSlider(value: Float) {
    _uiState.update { it.copy(sliderValue = value) }
  }

  fun clearLogs() {
    _uiState.update { it.copy(logs = listOf("[${timeFormat.format(Date())}] Logs cleared")) }
  }

  fun resetAll() {
    _uiState.update {
      SampleUiState(
        counter = 0,
        counterStep = 1,
        inputText = "",
        submittedText = "",
        isToggleActive = true,
        selectedEnvironment = "Local Mock",
        sliderValue = 50f,
        testCases = it.testCases.map { tc -> tc.copy(status = TestStatus.IDLE, durationMs = 0, message = "") },
        logs = listOf("[${timeFormat.format(Date())}] App state reset to defaults")
      )
    }
  }

  fun runAllTests() {
    if (_uiState.value.isRunningSuite) return

    viewModelScope.launch {
      _uiState.update { it.copy(isRunningSuite = true) }
      addLog("Starting Automated Test Suite execution...")

      val cases = _uiState.value.testCases
      for (i in cases.indices) {
        val testCase = cases[i]
        
        // Mark running
        _uiState.update { state ->
          val updated = state.testCases.toMutableList()
          updated[i] = testCase.copy(status = TestStatus.RUNNING, message = "Executing assertions...")
          state.copy(testCases = updated)
        }

        val startTime = System.currentTimeMillis()
        delay((200..450).random().toLong())
        val duration = System.currentTimeMillis() - startTime

        // Pass/Fail simulation
        val isSuccess = when (testCase.id) {
          "tc_04" -> if (_uiState.value.counter < -100) false else true
          else -> true
        }

        val resultMsg = if (isSuccess) "Assertions passed (0 failures)" else "Boundary validation exceeded"
        val finalStatus = if (isSuccess) TestStatus.PASSED else TestStatus.FAILED

        _uiState.update { state ->
          val updated = state.testCases.toMutableList()
          updated[i] = testCase.copy(
            status = finalStatus,
            durationMs = duration,
            message = resultMsg
          )
          state.copy(testCases = updated)
        }

        addLog("${testCase.name}: $finalStatus in ${duration}ms ($resultMsg)")
      }

      _uiState.update { it.copy(isRunningSuite = false) }
      addLog("Test Suite completed: ${cases.count { it.status == TestStatus.PASSED }} passed")
    }
  }

  fun runSingleTest(testId: String) {
    if (_uiState.value.isRunningSuite) return

    viewModelScope.launch {
      val index = _uiState.value.testCases.indexOfFirst { it.id == testId }
      if (index == -1) return@launch

      val testCase = _uiState.value.testCases[index]
      _uiState.update { state ->
        val updated = state.testCases.toMutableList()
        updated[index] = testCase.copy(status = TestStatus.RUNNING, message = "Testing isolated scenario...")
        state.copy(testCases = updated)
      }

      val startTime = System.currentTimeMillis()
      delay(300)
      val duration = System.currentTimeMillis() - startTime

      _uiState.update { state ->
        val updated = state.testCases.toMutableList()
        updated[index] = testCase.copy(
          status = TestStatus.PASSED,
          durationMs = duration,
          message = "Single test passed successfully"
        )
        state.copy(testCases = updated)
      }

      addLog("Single test ${testCase.name} passed in ${duration}ms")
    }
  }
}
