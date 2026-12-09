package com.garrettforsyth.tankwatch.service

import android.util.Log
import com.garrettforsyth.tankwatch.data.repository.TankWatchRepository
import com.garrettforsyth.tankwatch.di.DispatcherModule
import com.garrettforsyth.tankwatch.manager.TankWatchNotificationManager
import com.garrettforsyth.tankwatch.util.Resource
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@AndroidEntryPoint
class TankWatchFirebaseMessagingService : FirebaseMessagingService() {

    @Inject lateinit var notificationManager: TankWatchNotificationManager
    @Inject lateinit var tankWatchRepository: TankWatchRepository

    // App-wide scope: the service can be destroyed as soon as onNewToken returns,
    // so a service-bound scope would cancel the request mid-flight.
    @Inject @DispatcherModule.ApplicationScope lateinit var applicationScope: CoroutineScope

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCM", "New token received, registering with server")
        // If this fails (e.g. offline), MainActivity registers the current token on next launch.
        applicationScope.launch {
            when (val result = tankWatchRepository.registerFcmToken(token)) {
                is Resource.Success -> Log.d("FCM", "Refreshed token registered")
                is Resource.Error -> Log.w("FCM", "Failed to register refreshed token: ${result.message}")
                Resource.Loading -> Unit
            }
        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        Log.d("FCM", "Message received: ${message.data}")
        if (!notificationManager.handle(message.data)) {
            Log.w("FCM", "No handler found for message.")
        }
    }
}