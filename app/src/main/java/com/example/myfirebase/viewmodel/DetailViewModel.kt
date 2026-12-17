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

class DetailViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa: UIStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var isLoading: Boolean by mutableStateOf(true)
        private set

    var isDeleting: Boolean by mutableStateOf(false)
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

    suspend fun deleteSiswa(): Boolean {
        val siswa = uiStateSiswa.detailSiswa
        if (siswa.id == 0L || isDeleting) return false
        isDeleting = true
        val result = repositorySiswa.deleteDataSiswa(siswa.toDataSiswa())
        isDeleting = false
        return result
    }
}
