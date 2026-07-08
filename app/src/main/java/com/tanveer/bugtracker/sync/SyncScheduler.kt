package com.tanveer.bugtracker.sync

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

class SyncScheduler(private val context: Context) {

    fun schedule() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val syncRequest =
            OneTimeWorkRequestBuilder<IssueSyncWorker>()
                .setConstraints(constraints)
                .setBackoffCriteria(
                    BackoffPolicy.EXPONENTIAL,
                    30,
                    TimeUnit.SECONDS
                )
                .build()

        WorkManager.getInstance(context)
            .enqueueUniqueWork(
                "issue_sync",
                ExistingWorkPolicy.KEEP,
                syncRequest
            )
    }
}
