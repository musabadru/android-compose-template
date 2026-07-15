
package com.t8rin.imagetoolbox.core.domain.remote

data class RemoteResources(
    val name: String,
    val list: List<RemoteResource>
) {

    companion object {
        const val CUBE_LUT = "cubelut/luts.zip"
        const val MESH_GRADIENTS = "mesh_gradient/mesh_gradients.zip"

        val CubeLutDefault = RemoteResources(
            name = CUBE_LUT,
            list = emptyList()
        )

        val MeshGradientsDefault = RemoteResources(
            name = MESH_GRADIENTS,
            list = emptyList()
        )
    }

}

data class RemoteResource(
    val uri: String,
    val name: String
)