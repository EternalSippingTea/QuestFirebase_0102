package com.example.a10_firebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a10_firebase.modeldata.DetailSiswa
import com.example.a10_firebase.modeldata.UIStateSiswa
import com.example.a10_firebase.modeldata.toDataSiswa
import com.example.a10_firebase.modeldata.toUiStateSiswa
import com.example.a10_firebase.repositori.RepositorySiswa
import com.example.a10_firebase.view.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val siswaId: Long = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    init {
        viewModelScope.launch {
            uiStateSiswa = repositorySiswa.getSatuSiswa(siswaId)?.toUiStateSiswa(true) ?: UIStateSiswa()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = detailSiswa.nama.isNotBlank() && detailSiswa.alamat.isNotBlank() && detailSiswa.telpon.isNotBlank()
        )
    }

    suspend fun updateSiswa() {
        if (uiStateSiswa.isEntryValid) {
            repositorySiswa.editSatuSiswa(siswaId, uiStateSiswa.detailSiswa.toDataSiswa())
        }
    }
}
