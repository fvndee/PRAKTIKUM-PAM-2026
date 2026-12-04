package com.example.tugas10.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.example.tugas10.data.SumberUji
import com.example.tugas10.viewmodel.FormLaporanViewModel
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class FormLaporanUiTest {
    @Test
    fun kirimAktifSetelahFormDiisi() = runComposeUiTest {
        setContent {
            FormLaporanScreen(vm = FormLaporanViewModel(SumberUji()))
        }

        onNodeWithTag("tombolKirim").assertIsNotEnabled()
        onNodeWithTag("kolomJudul").performTextInput("AC mati")
        onNodeWithTag("kolomLokasi").performTextInput("GKU 1 R201")
        onNodeWithTag("tombolKirim").assertIsEnabled()
    }
}
