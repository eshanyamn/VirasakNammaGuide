package com.example.virasatnamma.repository

import com.example.virasatnamma.data.SampleData
import com.example.virasatnamma.firebase.FirestoreService
import com.example.virasatnamma.model.CheckIn
import com.example.virasatnamma.model.HeritageSite
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class HeritageRepository {

    suspend fun getHeritageSites(): List<HeritageSite> {
        val firestoreSites = FirestoreService.getHeritageSites()
        return if (firestoreSites.isNotEmpty()) firestoreSites else SampleData.heritageSites
    }

    suspend fun getHeritageSiteById(id: String): HeritageSite? {
        val firestoreSite = FirestoreService.getHeritageSiteById(id)
        return firestoreSite ?: SampleData.getSiteById(id)
    }

    suspend fun checkIn(site: HeritageSite): Boolean {
        val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        val checkIn = CheckIn(
            id = UUID.randomUUID().toString(),
            siteName = site.name,
            visitDate = dateFormat.format(Date()),
            timestamp = System.currentTimeMillis()
        )
        return FirestoreService.saveCheckIn(checkIn)
    }

    suspend fun getCheckIns(): List<CheckIn> {
        return FirestoreService.getCheckIns()
    }

    fun getSiteIdFromQr(qrValue: String): String? {
        return SampleData.qrToSiteMap[qrValue]
    }
}
