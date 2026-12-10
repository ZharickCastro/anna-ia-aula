package co.edu.ub.annaaula.data.mapper.request

import co.edu.ub.annaaula.data.remote.request.CuentaRequest
import co.edu.ub.annaaula.domain.model.CuentaInput

fun CuentaInput.toRequest() = CuentaRequest(
    usuario = usuario.trim().lowercase(),
    clave = clave,
    rol = "docente",
    docenteId = docenteId
)
