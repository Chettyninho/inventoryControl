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
        <div class="modalContainer">
            <div class="modalContent">
                <h2>Nuevo almacén</h2>
                <label class="label-modal-createWarehouse">
                    Nombre del almacén:
                    <input id="nombreAlmacen-create" placeholder="Nombre" type="text" maxlength="100">
                </label><br>
                <label class="label-modal-createWarehouse">
                    Ciudad:
                    <input id="ciudadAlmacen-create" placeholder="Ciudad" type="text" maxlength="50">
                </label><br>
                <label class="label-modal-createWarehouse">
                    País:
                    <input id="paisAlmacen-create" placeholder="País" type="text" maxlength="50">
                </label><br>
                <div class="modal-buttonsContainer">
                    <button onclick="guardarWarehouse()">
                        Guardar
                    </button>
                    <button onclick="borrarModal()">
                        Cancelar
                    </button>
                </div>
            </div>
        </div>
    `;

    document.body.appendChild(modal);
}

async function guardarWarehouse(){
    var valorNombreAlmacen = document.getElementById("nombreAlmacen-create").value;
    var valorCiudadAlmacen = document.getElementById("ciudadAlmacen-create").value;
    var valorPaisAlmacen = document.getElementById("paisAlmacen-create").value;

    if(comprobarValoresInput(valorNombreAlmacen, valorCiudadAlmacen, valorPaisAlmacen).every(Boolean)){
        const data = {
            nombreAlmacen: valorNombreAlmacen,
            ciudad: valorCiudadAlmacen,
            pais: valorPaisAlmacen
        };

        try{
            const response = await fetch("/warehouses/api", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(data)
            });

            if(!response.ok){
                throw new Error("Error creando almacén");
            }else{
                const warehouse = await response.json();
                addWarehouseCard(warehouse);
                borrarModal();
            }

        }catch(error){
            console.error(error);
            alert("Error al crear almacén");
        }
    }else{
        alert("Revise los campos al crear el almacén.");
    }
}


function comprobarValoresInput(nombre, ciudad, pais){

    const nombreOK =
        nombre &&
        nombre.trim().length >= 3 &&
        nombre.trim().length <= 100 &&
        /^[a-zA-Z0-9\s]+$/.test(nombre);

    const ciudadOK =
        ciudad &&
        ciudad.trim().length >= 2 &&
        /^[a-zA-ZÀ-ÿ\s]+$/.test(ciudad);

    const paisOK =
        pais &&
        pais.trim().length >= 2 &&
        /^[a-zA-ZÀ-ÿ\s]+$/.test(pais);

    return [nombreOK, ciudadOK, paisOK];
}


function addWarehouseCard(warehouse){

    const container =
        document.getElementById("warehouseContainer");
    const card = document.createElement("div");
    card.classList.add("warehouseCard");
    card.innerHTML = `
        <h4>${warehouse.nombreAlmacen}</h4>
        <p>Location: <span>${warehouse.ciudad}</span></p>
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

