package com.astronomy.solarsystem.render

import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import java.nio.ShortBuffer
import kotlin.math.cos
import kotlin.math.sin

class MeshData(
    val vertexBuffer: FloatBuffer,
    val indexBuffer: ShortBuffer,
    val indexCount: Int
)

object GeometryBuilder {
    /**
     * Builds a UV sphere centered at (0,0,0) with given radius and stacks/slices.
     */
    fun buildSphere(radius: Float, stacks: Int = 24, slices: Int = 24): MeshData {
        val vertexCount = (stacks + 1) * (slices + 1)
        val vertices = FloatArray(vertexCount * 6) // pos (3) + normal (3)

        var vIdx = 0
        for (i in 0..stacks) {
            val phi = Math.PI * i / stacks
            val sinPhi = sin(phi).toFloat()
            val cosPhi = cos(phi).toFloat()

            for (j in 0..slices) {
                val theta = 2.0 * Math.PI * j / slices
                val sinTheta = sin(theta).toFloat()
                val cosTheta = cos(theta).toFloat()

                val nx = sinPhi * cosTheta
                val ny = cosPhi
                val nz = sinPhi * sinTheta

                vertices[vIdx++] = radius * nx
                vertices[vIdx++] = radius * ny
                vertices[vIdx++] = radius * nz

                vertices[vIdx++] = nx
                vertices[vIdx++] = ny
                vertices[vIdx++] = nz
            }
        }

        val indexCount = stacks * slices * 6
        val indices = ShortArray(indexCount)
        var iIdx = 0
        for (i in 0 until stacks) {
            for (j in 0 until slices) {
                val first = (i * (slices + 1) + j).toShort()
                val second = (first + slices + 1).toShort()

                indices[iIdx++] = first
                indices[iIdx++] = second
                indices[iIdx++] = (first + 1).toShort()

                indices[iIdx++] = (first + 1).toShort()
                indices[iIdx++] = second
                indices[iIdx++] = (second + 1).toShort()
            }
        }

        val vBuf = ByteBuffer.allocateDirect(vertices.size * 4).order(ByteOrder.nativeOrder()).asFloatBuffer()
        vBuf.put(vertices).position(0)

        val iBuf = ByteBuffer.allocateDirect(indices.size * 2).order(ByteOrder.nativeOrder()).asShortBuffer()
        iBuf.put(indices).position(0)

        return MeshData(vBuf, iBuf, indexCount)
    }

    /**
     * Generates circle vertices for orbit visualization rings.
     */
    fun buildOrbitRing(radius: Float, segments: Int = 120): FloatBuffer {
        val vertices = FloatArray(segments * 3)
        var vIdx = 0
        for (i in 0 until segments) {
            val theta = 2.0 * Math.PI * i / segments
            vertices[vIdx++] = (radius * cos(theta)).toFloat()
            vertices[vIdx++] = 0.0f
            vertices[vIdx++] = (radius * sin(theta)).toFloat()
        }
        val vBuf = ByteBuffer.allocateDirect(vertices.size * 4).order(ByteOrder.nativeOrder()).asFloatBuffer()
        vBuf.put(vertices).position(0)
        return vBuf
    }
}
