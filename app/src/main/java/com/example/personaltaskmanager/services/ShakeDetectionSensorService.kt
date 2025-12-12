package com.example.personaltaskmanager.services

import android.app.Service
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.IBinder
import kotlin.math.abs

class ShakeDetectionSensorService(): Service(), SensorEventListener {

    var xAccel: Float = 0.0f
    var yAccel: Float = 0.0f
    var zAccel: Float = 0.0f

    var xPreviousAccel: Float = 0.0f
    var yPreviousAccel: Float = 0.0f
    var zPreviousAccel: Float = 0.0f

    var firstUpdate = true
    var shakeInitiated = false

    var shakeThreshold: Float = 0.009f

    var accelerometer: Sensor? = null
    var sm: SensorManager? = null


    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onCreate(){
        super.onCreate()
        sm = getSystemService(SENSOR_SERVICE)as SensorManager
        accelerometer = sm?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        sm?.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL)

    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit // no implementation needed in the app

    override fun onSensorChanged(event: SensorEvent?) {
        updateAccelParameters(event!!.values[0], event.values[1], event.values[2])

        if(!shakeInitiated && isAccelerationChanged()){
            shakeInitiated = true
        }
        else if (shakeInitiated && isAccelerationChanged()){
            executeShakeAction()
        }
        else if (shakeInitiated && !isAccelerationChanged()){
            shakeInitiated = false
        }
    }

    private fun executeShakeAction() {
        println("Shake motion detected -> " +
                "acceleration x:${abs(xPreviousAccel - xAccel)} y:${abs(yPreviousAccel - yAccel)} z:${abs(zPreviousAccel - zAccel)}") // currently just log the info into console
    }

    private fun isAccelerationChanged(): Boolean {
        //Detect if acceleration values are changed

        val deltaX: Float = abs(xPreviousAccel - xAccel)
        val deltaY: Float = abs(yPreviousAccel - yAccel)
        val deltaZ: Float = abs(zPreviousAccel - zAccel)

        return (deltaX > shakeThreshold && deltaY > shakeThreshold
                || (deltaX > shakeThreshold && deltaZ > shakeThreshold)
                || (deltaY > shakeThreshold && deltaZ > shakeThreshold)
                )

    }

    private fun updateAccelParameters(xNewAccel: Float, yNewAccel: Float, zNewAccel: Float) {
        if(firstUpdate){
            xPreviousAccel = xNewAccel
            yPreviousAccel = yNewAccel
            zPreviousAccel = zNewAccel
            firstUpdate = false
        }
        else{
            xPreviousAccel = xAccel
            yPreviousAccel = yAccel
            zPreviousAccel = zAccel
        }

        xAccel = xNewAccel
        yAccel = yNewAccel
        zAccel = zNewAccel

    }


}