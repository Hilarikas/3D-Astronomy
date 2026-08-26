package com.astronomy.solarsystem.render

import android.opengl.Matrix
import com.astronomy.solarsystem.astronomy.Vector3D
import kotlin.math.*

class Camera {
    var distance: Float = 40.0f
    var rotX: Float = 25.0f
    var rotY: Float = 0.0f
    var targetX: Float = 0.0f
    var targetY: Float = 0.0f
    var targetZ: Float = 0.0f

    val viewMatrix = FloatArray(16)
    val projectionMatrix = FloatArray(16)
    val mvpMatrix = FloatArray(16)

    fun updatePerspective(width: Int, height: Int) {
        val aspect = width.toFloat() / height.toFloat().coerceAtLeast(1.0f)
        Matrix.perspectiveM(projectionMatrix, 0, 45.0f, aspect, 0.1f, 1000.0f)
    }

    fun computeViewMatrix() {
        val eyeX = targetX + distance * sin(Math.toRadians(rotY.toDouble())).toFloat() * cos(Math.toRadians(rotX.toDouble())).toFloat()
        val eyeY = targetY + distance * sin(Math.toRadians(rotX.toDouble())).toFloat()
        val eyeZ = targetZ + distance * cos(Math.toRadians(rotY.toDouble())).toFloat() * cos(Math.toRadians(rotX.toDouble())).toFloat()

        Matrix.setLookAtM(viewMatrix, 0, eyeX, eyeY, eyeZ, targetX, targetY, targetZ, 0.0f, 1.0f, 0.0f)
    }

    fun getMvp(modelMatrix: FloatArray): FloatArray {
        val temp = FloatArray(16)
        Matrix.multiplyMM(temp, 0, viewMatrix, 0, modelMatrix, 0)
        Matrix.multiplyMM(mvpMatrix, 0, projectionMatrix, 0, temp, 0)
        return mvpMatrix
    }
}
