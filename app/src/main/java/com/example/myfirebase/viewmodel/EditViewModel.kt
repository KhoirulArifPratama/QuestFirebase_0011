package com.example.myfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirebase.modeldata.DetailSiswa
import com.example.myfirebase.modeldata.UIStateSiswa
import com.example.myfirebase.modeldata.toDataSiswa
import com.example.myfirebase.modeldata.toDetailSiswa
import com.example.myfirebase.repositori.RepositorySiswa
import kotlinx.coroutines.launch

class EditViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var isLoading: Boolean by mutableStateOf(true)
        private set

    var isSaving: Boolean by mutableStateOf(false)
        private set

    fun getSiswa(id: Long) {
        viewModelScope.launch {
            isLoading = true
            val siswa = try {
                repositorySiswa.getSiswa(id)
            } catch (e: Exception) {
                null
            }
            uiStateSiswa = UIStateSiswa(detailSiswa = siswa?.toDetailSiswa() ?: DetailSiswa())
            isLoading = false
        }
    }

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    /* Fungsi untuk menyimpan data yang sudah di-update */
    suspend fun updateSiswa(): Boolean {
        if (!validasiInput() || isSaving) return false
        isSaving = true
        val result = repositorySiswa.updateDataSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
        isSaving = false
        return result
    }
}
