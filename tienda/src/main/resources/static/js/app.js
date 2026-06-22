// Cargar todos los proveedores
function cargarProveedores() {

    fetch("/api/proveedores")
        .then(response => response.json())
        .then(data => {

            let tabla =
                document.getElementById("tablaProveedores");

            tabla.innerHTML = "";

            data.forEach(proveedor => {

                tabla.innerHTML += `
                    <tr>
                        <td>${proveedor.id}</td>
                        <td>${proveedor.firstname}</td>
                        <td>${proveedor.lastname}</td>
                        <td>${proveedor.email}</td>
                        <td>
                            <button onclick="eliminarProveedor(${proveedor.id})">
                                Eliminar
                            </button>
                        </td>
                    </tr>
                `;
            });

        })
        .catch(error => console.error(error));
}


// Guardar proveedor
function guardarProveedor() {

    const proveedor = {

        firstname:
        document.getElementById("firstname").value,

        lastname:
        document.getElementById("lastname").value,

        email:
        document.getElementById("email").value
    };

    fetch("/api/proveedores", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(proveedor)
    })
        .then(() => {

            document.getElementById("firstname").value = "";
            document.getElementById("lastname").value = "";
            document.getElementById("email").value = "";

            cargarProveedores();

        })
        .catch(error => console.error(error));
}


// Eliminar proveedor
function eliminarProveedor(id) {

    if (!confirm("¿Desea eliminar este proveedor?")) {
        return;
    }

    fetch(`/api/proveedores/${id}`, {
        method: "DELETE"
    })
        .then(() => cargarProveedores())
        .catch(error => console.error(error));
}


// Cargar automáticamente al abrir la página
window.onload = cargarProveedores;