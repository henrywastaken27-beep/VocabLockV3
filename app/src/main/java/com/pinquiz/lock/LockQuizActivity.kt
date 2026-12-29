package com.pinquiz.lock

import android.app.KeyguardManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.pinquiz.lock.ui.screens.LockQuizScreen
import com.pinquiz.lock.ui.theme.PinQuizTheme
import com.pinquiz.lock.ui.viewmodel.QuizViewModel

/**
 * Màn hình hiển thị đè khi người dùng bật sáng điện thoại.
 * Chặn nút Back cho tới khi trả lời đúng để bấm "Mở khóa điện thoại".
 */
class LockQuizActivity : ComponentActivity() {
    private val viewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        configureShowOnLockScreen()
        viewModel.setLockMode(true)

        setContent {
            PinQuizTheme {
                BackHandler(enabled = true) {
                    // Yêu cầu trả lời đúng trước khi rời khỏi màn hình
                }
                val uiState by viewModel.uiState.collectAsState()

                LockQuizScreen(
                    uiState = uiState,
                    onSelectOption = viewModel::selectOption,
                    onSubmitAnswer = viewModel::submitAnswer,
                    onNextQuestion = viewModel::loadNextQuestion,
                    onUnlockDevice = { finishAndRemoveTask() },
                    onDirectionChange = viewModel::setDirection,
                    onRetry = viewModel::loadNextQuestion,
                    onImportExcelClick = { },
                    onOpenSettings = { }
                )
            }
        }
    }

    private fun configureShowOnLockScreen() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
            val keyguard = getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager
            keyguard.requestDismissKeyguard(this, null)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                    WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
            )
        }
    }
}
