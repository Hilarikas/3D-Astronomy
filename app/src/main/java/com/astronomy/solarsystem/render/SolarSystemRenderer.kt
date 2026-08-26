package com.astronomy.solarsystem.render

import android.content.Context
import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.opengl.Matrix
import com.astronomy.solarsystem.data.PlanetRepository
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class SolarSystemRenderer(private val sceneState: SceneState) : GLSurfaceView.Renderer {

    val camera = Camera()

    private var sphereMesh: MeshData? = null
    private var shaderProgram: Int = 0
    private var uMVPMatrixHandle: Int = 0
    private var uColorHandle: Int = 0
    private var aPositionHandle: Int = 0

    private val vertexShaderCode = """
        uniform mat4 uMVPMatrix;
        attribute vec4 aPosition;
        void main() {
            gl_Position = uMVPMatrix * aPosition;
        }
    """.trimIndent()

    private val fragmentShaderCode = """
        precision mediump float;
        uniform vec4 uColor;
        void main() {
            gl_FragColor = uColor;
        }
    """.trimIndent()

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES20.glClearColor(0.02f, 0.02f, 0.05f, 1.0f)
        GLES20.glEnable(GLES20.GL_DEPTH_TEST)

        val vertexShader = loadShader(GLES20.GL_VERTEX_SHADER, vertexShaderCode)
        val fragmentShader = loadShader(GLES20.GL_FRAGMENT_SHADER, fragmentShaderCode)

        shaderProgram = GLES20.glCreateProgram().also {
            GLES20.glAttachShader(it, vertexShader)
            GLES20.glAttachShader(it, fragmentShader)
            GLES20.glLinkProgram(it)
        }

        uMVPMatrixHandle = GLES20.glGetUniformLocation(shaderProgram, "uMVPMatrix")
        uColorHandle = GLES20.glGetUniformLocation(shaderProgram, "uColor")
        aPositionHandle = GLES20.glGetAttribLocation(shaderProgram, "aPosition")

        sphereMesh = GeometryBuilder.buildSphere(1.0f)
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES20.glViewport(0, 0, width, height)
        camera.updatePerspective(width, height)
    }

    override fun onDrawFrame(gl: GL10?) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT or GLES20.GL_DEPTH_BUFFER_BIT)
        GLES20.glUseProgram(shaderProgram)

        camera.computeViewMatrix()

        val mesh = sphereMesh ?: return

        // Render Sun
        val sunModel = FloatArray(16)
        Matrix.setIdentityM(sunModel, 0)
        Matrix.scaleM(sunModel, 0, 2.5f, 2.5f, 2.5f)
        drawMesh(mesh, camera.getMvp(sunModel), floatArrayOf(1.0f, 0.9f, 0.2f, 1.0f))

        // Render Planets
        PlanetRepository.PLANETS.forEachIndexed { idx, planet ->
            val pos = sceneState.planetPositions[planet.id]
            val px: Float
            val py: Float
            val pz: Float

            if (pos != null) {
                val scaleFactor = when (sceneState.distanceScaleMode) {
                    DistanceScaleMode.REALISTIC -> 15.0f
                    DistanceScaleMode.COMPRESSED -> 8.0f
                    DistanceScaleMode.COMPACT -> 4.0f
                }
                px = (pos.x * scaleFactor).toFloat()
                py = (pos.z * scaleFactor).toFloat() // Swap Y and Z for 3D orientation
                pz = (pos.y * scaleFactor).toFloat()
            } else {
                val orbitalRadius = (idx + 1) * 3.5f
                px = orbitalRadius
                py = 0.0f
                pz = 0.0f
            }

            val pModel = FloatArray(16)
            Matrix.setIdentityM(pModel, 0)
            Matrix.translateM(pModel, 0, px, py, pz)

            val pRadius = when (sceneState.planetScaleMode) {
                PlanetScaleMode.REALISTIC -> (planet.radiusKm / 60000.0).toFloat().coerceAtLeast(0.2f)
                PlanetScaleMode.ENHANCED -> (planet.radiusKm / 20000.0).toFloat().coerceIn(0.3f, 1.5f)
                PlanetScaleMode.EDUCATIONAL -> 0.8f
            }
            Matrix.scaleM(pModel, 0, pRadius, pRadius, pRadius)

            val r = ((planet.colorHex shr 16) and 0xFF) / 255.0f
            val g = ((planet.colorHex shr 8) and 0xFF) / 255.0f
            val b = (planet.colorHex and 0xFF) / 255.0f

            drawMesh(mesh, camera.getMvp(pModel), floatArrayOf(r, g, b, 1.0f))
        }
    }

    private fun drawMesh(mesh: MeshData, mvp: FloatArray, color: FloatArray) {
        GLES20.glUniformMatrix4fv(uMVPMatrixHandle, 1, false, mvp, 0)
        GLES20.glUniform4fv(uColorHandle, 1, color, 0)

        mesh.vertexBuffer.position(0)
        GLES20.glVertexAttribPointer(aPositionHandle, 3, GLES20.GL_FLOAT, false, 6 * 4, mesh.vertexBuffer)
        GLES20.glEnableVertexAttribArray(aPositionHandle)

        GLES20.glDrawElements(GLES20.GL_TRIANGLES, mesh.indexCount, GLES20.GL_UNSIGNED_SHORT, mesh.indexBuffer)
        GLES20.glDisableVertexAttribArray(aPositionHandle)
    }

    private fun loadShader(type: Int, shaderCode: String): Int {
        return GLES20.glCreateShader(type).also { shader ->
            GLES20.glShaderSource(shader, shaderCode)
            GLES20.glCompileShader(shader)
        }
    }
}
