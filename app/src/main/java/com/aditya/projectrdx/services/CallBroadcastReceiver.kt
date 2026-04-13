package com.aditya.projectrdx.services

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import android.util.Log
import androidx.lifecycle.MutableLiveData
import com.aditya.projectrdx.Utils

class CallBroadcastReceiver : BroadcastReceiver() {
    var callData : MutableLiveData<String> = MutableLiveData()
    override fun onReceive(p0: Context?, p1: Intent?) {
        val state = p1?.getStringExtra(TelephonyManager.EXTRA_STATE)
        Log.i("KELA", "Receiver triggered! State: $state")

        if (state == TelephonyManager.EXTRA_STATE_RINGING) {
            Log.i("KELA", "Mai hu don call aa gya" )
            val phoneNumber = p1.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)
            Log.i("KELA", "Phone Number: $phoneNumber")
            callData.postValue(phoneNumber.toString())
            Utils.data=phoneNumber.toString()


        }
    }


}