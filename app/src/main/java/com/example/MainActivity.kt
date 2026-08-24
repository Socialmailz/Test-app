package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.RoseError
import com.example.ui.theme.SamplTheme
import com.example.ui.theme.TealAccent

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      SamplTheme {
        SampleAppScreen()
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SampleAppScreen(viewModel: SampleViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  var selectedTab by remember { mutableIntStateOf(0) }

  Scaffold(
    modifier = Modifier
      .fillMaxSize()
      .testTag("main_screen_scaffold"),
    topBar = {
      TopAppBar(
        title = {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Box(
              modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.primary),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = Icons.Default.Science,
                contentDescription = "App Icon",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(20.dp)
              )
            }
            Column {
              Text(
                text = "sampl",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
              )
              Text(
                text = "com.sample.app.test",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        },
        actions = {
          IconButton(
            onClick = { viewModel.resetAll() },
            modifier = Modifier.testTag("top_bar_reset_button")
          ) {
            Icon(
              imageVector = Icons.Default.Refresh,
              contentDescription = "Reset all state"
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.surface
        )
      )
    },
    bottomBar = {
      NavigationBar(
        modifier = Modifier.testTag("bottom_nav_bar")
      ) {
        NavigationBarItem(
          selected = selectedTab == 0,
          onClick = { selectedTab = 0 },
          icon = { Icon(Icons.Default.Tune, contentDescription = "Controls") },
          label = { Text("Controls") },
          modifier = Modifier.testTag("nav_tab_controls")
        )
        NavigationBarItem(
          selected = selectedTab == 1,
          onClick = { selectedTab = 1 },
          icon = { Icon(Icons.Default.Science, contentDescription = "Test Suite") },
          label = { Text("Test Suite") },
          modifier = Modifier.testTag("nav_tab_tests")
        )
        NavigationBarItem(
          selected = selectedTab == 2,
          onClick = { selectedTab = 2 },
          icon = { Icon(Icons.Default.Terminal, contentDescription = "Logs & Info") },
          label = { Text("Diagnostics") },
          modifier = Modifier.testTag("nav_tab_diagnostics")
        )
      }
    }
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      when (selectedTab) {
        0 -> InteractiveControlsTab(
          uiState = uiState,
          viewModel = viewModel
        )
        1 -> TestSuiteTab(
          uiState = uiState,
          viewModel = viewModel
        )
        2 -> DiagnosticsTab(
          uiState = uiState,
          viewModel = viewModel
        )
      }
    }
  }
}

@Composable
fun InteractiveControlsTab(
  uiState: SampleUiState,
  viewModel: SampleViewModel
) {
  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(horizontal = 16.dp),
    contentPadding = PaddingValues(vertical = 16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Header Banner
    item {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("status_banner_card"),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        shape = RoundedCornerShape(16.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Box(
            modifier = Modifier
              .size(44.dp)
              .clip(CircleShape)
              .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.Speed,
              contentDescription = "Test Harness",
              tint = MaterialTheme.colorScheme.onPrimary
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Test Harness Ready",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
              text = "Interact with components below to verify state binding & assertions.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )
          }
        }
      }
    }

    // Counter Test Card
    item {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("counter_test_card"),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "1. State Counter Test",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold
            )
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = MaterialTheme.colorScheme.surface
            ) {
              Text(
                text = "Step: ${uiState.counterStep}",
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium
              )
            }
          }

          // Counter Value Display
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(12.dp))
              .background(MaterialTheme.colorScheme.surface)
              .padding(vertical = 20.dp),
            contentAlignment = Alignment.Center
          ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Text(
                text = "${uiState.counter}",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.testTag("counter_value_text")
              )
              Text(
                text = "Current Value",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }

          // Step Selector
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            listOf(1, 5, 10).forEach { step ->
              FilterChip(
                selected = uiState.counterStep == step,
                onClick = { viewModel.setStep(step) },
                label = { Text("+$step") },
                modifier = Modifier.testTag("step_chip_$step")
              )
            }
          }

          // Action Buttons
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Button(
              onClick = { viewModel.decrementCounter() },
              modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .testTag("test_tag_counter_decrement"),
              colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
              )
            ) {
              Icon(Icons.Default.Remove, contentDescription = "Decrement")
              Spacer(Modifier.width(4.dp))
              Text("Sub")
            }

            Button(
              onClick = { viewModel.incrementCounter() },
              modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .testTag("test_tag_counter_increment"),
              colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
              )
            ) {
              Icon(Icons.Default.Add, contentDescription = "Increment")
              Spacer(Modifier.width(4.dp))
              Text("Add")
            }

            OutlinedButton(
              onClick = { viewModel.resetCounter() },
              modifier = Modifier
                .height(48.dp)
                .testTag("test_tag_counter_reset")
            ) {
              Text("Reset")
            }
          }
        }
      }
    }

    // Input & Validation Test Card
    item {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("input_test_card"),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Text(
            text = "2. Input Validation Harness",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
          )

          OutlinedTextField(
            value = uiState.inputText,
            onValueChange = { viewModel.onInputTextChange(it) },
            label = { Text("Sample Text Payload") },
            placeholder = { Text("Enter test string...") },
            modifier = Modifier
              .fillMaxWidth()
              .testTag("test_tag_input_field"),
            singleLine = true,
            trailingIcon = {
              if (uiState.inputText.isNotEmpty()) {
                IconButton(
                  onClick = { viewModel.onInputTextChange("") },
                  modifier = Modifier.testTag("test_tag_input_clear")
                ) {
                  Icon(Icons.Default.Clear, contentDescription = "Clear input")
                }
              }
            }
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Button(
              onClick = { viewModel.submitInput() },
              modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .testTag("test_tag_input_submit"),
              enabled = uiState.inputText.isNotBlank()
            ) {
              Icon(Icons.Default.Send, contentDescription = "Submit")
              Spacer(Modifier.width(6.dp))
              Text("Submit")
            }

            OutlinedButton(
              onClick = { viewModel.clearInput() },
              modifier = Modifier
                .height(48.dp)
                .testTag("test_tag_clear_all_inputs")
            ) {
              Text("Clear")
            }
          }

          AnimatedVisibility(visible = uiState.submittedText.isNotEmpty()) {
            Surface(
              modifier = Modifier
                .fillMaxWidth()
                .testTag("submitted_payload_surface"),
              shape = RoundedCornerShape(8.dp),
              color = MaterialTheme.colorScheme.surface
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                Text(
                  text = "Received Payload:",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                  text = uiState.submittedText,
                  style = MaterialTheme.typography.bodyMedium,
                  fontWeight = FontWeight.Medium,
                  modifier = Modifier.testTag("submitted_payload_text")
                )
              }
            }
          }
        }
      }
    }

    // Config Toggles & Slider Card
    item {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("config_toggles_card"),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Text(
            text = "3. Control Toggles & Sliders",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "Strict Assertion Mode",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
              )
              Text(
                text = "Enforces strict boundary checking",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
            Switch(
              checked = uiState.isToggleActive,
              onCheckedChange = { viewModel.toggleSwitch(it) },
              modifier = Modifier.testTag("test_tag_strict_switch")
            )
          }

          Spacer(Modifier.height(4.dp))

          Column {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = "Latency Threshold",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
              )
              Text(
                text = "${uiState.sliderValue.toInt()} ms",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
              )
            }
            Slider(
              value = uiState.sliderValue,
              onValueChange = { viewModel.updateSlider(it) },
              valueRange = 0f..200f,
              modifier = Modifier.testTag("test_tag_latency_slider")
            )
          }

          Text(
            text = "Target Test Environment",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            listOf("Local Mock", "Staging", "Production").forEach { env ->
              FilterChip(
                selected = uiState.selectedEnvironment == env,
                onClick = { viewModel.selectEnvironment(env) },
                label = { Text(env) },
                modifier = Modifier.testTag("env_chip_${env.replace(" ", "_")}")
              )
            }
          }
        }
      }
    }
  }
}

@Composable
fun TestSuiteTab(
  uiState: SampleUiState,
  viewModel: SampleViewModel
) {
  val passedCount = uiState.testCases.count { it.status == TestStatus.PASSED }
  val totalCount = uiState.testCases.size
  val progress = if (totalCount > 0) passedCount.toFloat() / totalCount else 0f

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(horizontal = 16.dp),
    contentPadding = PaddingValues(vertical = 16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Summary Card
    item {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("suite_summary_card"),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column {
              Text(
                text = "Automated Test Suite",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
              )
              Text(
                text = "$passedCount / $totalCount Passed",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
            Button(
              onClick = { viewModel.runAllTests() },
              modifier = Modifier
                .height(44.dp)
                .testTag("test_tag_run_all_tests"),
              enabled = !uiState.isRunningSuite
            ) {
              if (uiState.isRunningSuite) {
                CircularProgressIndicator(
                  modifier = Modifier.size(16.dp),
                  color = MaterialTheme.colorScheme.onPrimary,
                  strokeWidth = 2.dp
                )
                Spacer(Modifier.width(6.dp))
                Text("Running...")
              } else {
                Icon(Icons.Default.PlayArrow, contentDescription = "Run")
                Spacer(Modifier.width(4.dp))
                Text("Run All")
              }
            }
          }

          LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
              .fillMaxWidth()
              .height(8.dp)
              .clip(CircleShape)
              .testTag("suite_progress_bar"),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surface
          )
        }
      }
    }

    // Test Cases List
    items(uiState.testCases, key = { it.id }) { testCase ->
      TestCaseCard(
        testCase = testCase,
        onRunSingle = { viewModel.runSingleTest(testCase.id) },
        isRunningSuite = uiState.isRunningSuite
      )
    }
  }
}

@Composable
fun TestCaseCard(
  testCase: TestCase,
  onRunSingle: () -> Unit,
  isRunningSuite: Boolean
) {
  val statusColor = when (testCase.status) {
    TestStatus.IDLE -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
    TestStatus.RUNNING -> MaterialTheme.colorScheme.primary
    TestStatus.PASSED -> EmeraldSuccess
    TestStatus.FAILED -> RoseError
  }

  val statusIcon: ImageVector = when (testCase.status) {
    TestStatus.IDLE -> Icons.Default.HourglassTop
    TestStatus.RUNNING -> Icons.Default.HourglassTop
    TestStatus.PASSED -> Icons.Default.CheckCircle
    TestStatus.FAILED -> Icons.Default.Error
  }

  Card(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("test_case_card_${testCase.id}"),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surface
    ),
    shape = RoundedCornerShape(12.dp),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Icon(
        imageVector = statusIcon,
        contentDescription = testCase.status.name,
        tint = statusColor,
        modifier = Modifier.size(24.dp)
      )

      Column(modifier = Modifier.weight(1f)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Text(
            text = testCase.name,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold
          )
          Surface(
            shape = RoundedCornerShape(4.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
          ) {
            Text(
              text = testCase.category,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
              style = MaterialTheme.typography.labelSmall,
              fontSize = 10.sp
            )
          }
        }
        Text(
          text = testCase.description,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
        if (testCase.message.isNotEmpty()) {
          Text(
            text = testCase.message + if (testCase.durationMs > 0) " (${testCase.durationMs}ms)" else "",
            style = MaterialTheme.typography.labelSmall,
            color = statusColor,
            fontWeight = FontWeight.Medium
          )
        }
      }

      OutlinedButton(
        onClick = onRunSingle,
        enabled = !isRunningSuite && testCase.status != TestStatus.RUNNING,
        contentPadding = PaddingValues(horizontal = 8.dp),
        modifier = Modifier
          .height(36.dp)
          .testTag("run_test_btn_${testCase.id}")
      ) {
        Text("Test", fontSize = 12.sp)
      }
    }
  }
}

@Composable
fun DiagnosticsTab(
  uiState: SampleUiState,
  viewModel: SampleViewModel
) {
  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(horizontal = 16.dp),
    contentPadding = PaddingValues(vertical = 16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // App Meta Information
    item {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("diagnostics_meta_card"),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Text(
            text = "Application Metadata",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
          )

          InfoRow("App Name", "sampl")
          InfoRow("Package / App ID", "com.sample.app.test")
          InfoRow("Namespace", "com.example")
          InfoRow("Framework", "Android Jetpack Compose + M3")
          InfoRow("Target SDK", "36 (Android 16)")
          InfoRow("Min SDK", "24 (Android 7.0)")
        }
      }
    }

    // Live Execution Console
    item {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("diagnostics_console_card"),
        colors = CardDefaults.cardColors(
          containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              Icon(Icons.Default.Terminal, contentDescription = "Terminal")
              Text(
                text = "Live Execution Log",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
              )
            }
            IconButton(
              onClick = { viewModel.clearLogs() },
              modifier = Modifier
                .size(32.dp)
                .testTag("clear_logs_button")
            ) {
              Icon(Icons.Default.Clear, contentDescription = "Clear logs", modifier = Modifier.size(18.dp))
            }
          }

          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(200.dp)
              .clip(RoundedCornerShape(8.dp))
              .background(Color(0xFF090D16))
              .padding(10.dp)
          ) {
            LazyColumn(
              modifier = Modifier
                .fillMaxSize()
                .testTag("terminal_logs_list"),
              reverseLayout = false
            ) {
              items(uiState.logs) { log ->
                Text(
                  text = log,
                  color = Color(0xFF4ADE80),
                  fontFamily = FontFamily.Monospace,
                  fontSize = 11.sp,
                  lineHeight = 16.sp
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun InfoRow(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodySmall,
      fontWeight = FontWeight.SemiBold
    )
  }
}

// Backward compatibility composable for tests
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
  Text(
    text = "Hello $name!",
    modifier = modifier.testTag("greeting_text"),
    style = MaterialTheme.typography.titleMedium
  )
}

@Preview(showBackground = true)
@Composable
fun SampleAppPreview() {
  SamplTheme {
    SampleAppScreen()
  }
}
