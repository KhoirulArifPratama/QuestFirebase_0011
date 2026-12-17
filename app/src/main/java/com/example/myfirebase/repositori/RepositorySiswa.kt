package com.example.myfirebase.repositori

import android.util.Log
import com.example.myfirebase.modeldata.Siswa
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

/** Kontrak akses data siswa (CRUD). */
interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun getSiswa(id: Long): Siswa?
    suspend fun postDataSiswa(siswa: Siswa): Boolean
    suspend fun updateDataSiswa(siswa: Siswa): Boolean
    suspend fun deleteDataSiswa(siswa: Siswa): Boolean
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    private fun DocumentSnapshot.toSiswa(): Siswa {
        val rawId = get("id")
        val parsedId = when (rawId) {
            is Number -> rawId.toLong()
            is String -> rawId.toLongOrNull() ?: id.toLongOrNull() ?: kotlin.math.abs(id.hashCode().toLong())
            else -> id.toLongOrNull() ?: kotlin.math.abs(id.hashCode().toLong())
        }
        return Siswa(
            id = parsedId,
            nama = getString("nama") ?: "",
            alamat = getString("alamat") ?: "",
            telpon = getString("telpon") ?: ""
        )
    }

    private fun dataSiswa(siswa: Siswa): HashMap<String, Any> = hashMapOf(
        "id" to siswa.id,
        "nama" to siswa.nama,
        "alamat" to siswa.alamat,
        "telpon" to siswa.telpon
    )

    private suspend fun cariDokumen(id: Long): DocumentReference? {
        val docById = try {
            collection.document(id.toString()).get().await()
        } catch (e: Exception) {
            null
        }
        if (docById != null && docById.exists()) return docById.reference

        val queryByField = try {
            collection.whereEqualTo("id", id).get().await().documents.firstOrNull()?.reference
        } catch (e: Exception) {
            null
        }
        if (queryByField != null) return queryByField

        return try {
            collection.get().await().documents.firstOrNull { doc ->
                doc.toSiswa().id == id
            }?.reference
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { doc -> doc.toSiswa() }
        } catch (e: Exception) {
            Log.e("FirebaseRepository", "Error getDataSiswa: ${e.message}", e)
            emptyList()
        }
    }

    override suspend fun getSiswa(id: Long): Siswa? {
        return try {
            cariDokumen(id)?.get()?.await()?.toSiswa()
        } catch (e: Exception) {
            Log.e("FirebaseRepository", "Error getSiswa: ${e.message}", e)
            null
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa): Boolean {
        return try {
            val id = if (siswa.id == 0L) System.currentTimeMillis() else siswa.id
            val docRef = collection.document(id.toString())
            docRef.set(dataSiswa(siswa.copy(id = id))).await()
            true
        } catch (e: Exception) {
            Log.e("FirebaseRepository", "Error postDataSiswa: ${e.message}", e)
            false
        }
    }

    override suspend fun updateDataSiswa(siswa: Siswa): Boolean {
        return try {
            val docRef = cariDokumen(siswa.id) ?: collection.document(siswa.id.toString())
            docRef.set(dataSiswa(siswa)).await()
            true
        } catch (e: Exception) {
            Log.e("FirebaseRepository", "Error updateDataSiswa: ${e.message}", e)
            false
        }
    }

    override suspend fun deleteDataSiswa(siswa: Siswa): Boolean {
        return try {
            val docRef = cariDokumen(siswa.id) ?: collection.document(siswa.id.toString())
            docRef.delete().await()
            true
        } catch (e: Exception) {
            Log.e("FirebaseRepository", "Error deleteDataSiswa: ${e.message}", e)
            false
        }
    }
}

