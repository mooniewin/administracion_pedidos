// cargar pedidos desde rest
function cargarPedidos(){

    fetch("http://localhost:8080/shein_rest/api/pedido/listar")
    .then(response => response.json())
    .then(data => {
        agregarPedidos(data);
        agregarTablaPedidos(data);
    });

}

// agregar cards de pedidos
function agregarPedidos(lista){

    let html = "";

    lista.forEach(p => {

        html += `
            <div class="col-md-4 mb-3">
                <div class="card shadow">
                    <div class="card-body text-center">

                        <h5>${p.nombre}</h5>

                        <button class="btn btn-purple"
                            onclick="verProductos(${p.idPedido})">

                            Ver productos

                        </button>

                    </div>
                </div>
            </div>
            `;


    });

    document.getElementById("contenedorPedidos").innerHTML = html;

}

// consumir productos del pedido
function verProductos(idPedido){

    fetch(
        `http://localhost:8080/shein_rest/api/pedido/productos?idPedido=${idPedido}`
    )
    .then(response => response.json())
    .then(data => {

        agregarProductos(data);

    });

}
// agregar productos
function agregarProductos(lista){

    let html = "";
    let total = 0;

    lista.forEach(p => {

        total += p.precio * p.cantidad;
        
        html += `
            <div class="col-md-3 mb-3">

                <div class="card shadow h-100">

                    <img src="${p.imagen}" class="card-img-top">

                    <div class="card-body text-center">

                        <h6>${p.nombre}</h6>

                        <p>$${p.precio}</p>

                        <p>Cantidad: ${p.cantidad}</p>

                    </div>

                </div>

            </div>
            `;


    });

    document.getElementById("contenedorProductos").innerHTML = html;
    
    document.getElementById("totalPedido").innerHTML = "Total del pedido: $" + total.toFixed(2);

}

// agregar pedidos en tabla
function agregarTablaPedidos(lista){

    let html = `
        <table class="table table-bordered table-hover">

            <thead class="thead-purple">
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Acción</th>
                </tr>
            </thead>

            <tbody>
    `;

    lista.forEach(p => {

        html += `
            <tr>
                <td>${p.idPedido}</td>
                <td>${p.nombre}</td>
                <td>
                    <button class="btn btn-purple"
                        onclick="verProductos(${p.idPedido})">
                        Ver productos
                    </button>
                </td>
            </tr>
        `;
    });

    html += `
            </tbody>
        </table>
    `;

    document.getElementById("tablaPedidos").innerHTML = html;

}