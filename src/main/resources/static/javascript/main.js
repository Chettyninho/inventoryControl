function createWarehouse(){
    //1.CrearModal
    crearModal();
    //2.EnviarJson
        //devolvera un promise en un tiempo límie, si no se devuelve saltará error.
        //let location =  await envarJson();
    //3.Añadir al DOM la card nueva
    //4.Desacer y borrar modal del DOM
}
function crearModal(){
    const modal = document.createElement("div");

    modal.id = "warehouseModal";

    modal.innerHTML = `
        <div class="modalContent">
            <h2>Nuevo almacén</h2>
            <input id="nombreAlmacen" placeholder="Nombre">
            <input id="ciudad" placeholder="Ciudad">
            <input id="pais" placeholder="País">
            <button onclick="guardarWarehouse()">
                Guardar
            </button>
            <button onclick="borrarModal()">
                Cancelar
            </button>
        </div>
    `;

    document.body.appendChild(modal);
}

async function guardarWarehouse(){

}

function addWarehouseCard(warehouse){

    const container =
        document.getElementById("warehouseContainer");
    const card = document.createElement("div");
    card.classList.add("warehouseCard");
    card.innerHTML = `
        <h3>${warehouse.nombreAlmacen}</h3>
        <p>${warehouse.ciudad}</p>
        <p>${warehouse.pais}</p>
    `;
    container.appendChild(card);
}

function borrarModal(){
    const modal =
        document.getElementById("warehouseModal");
    if(modal){
        modal.remove();
    }
}

