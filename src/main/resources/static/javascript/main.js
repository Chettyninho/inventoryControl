function createWarehouse(){
    crearModal();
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

    const nombreOK = comprobarNombre(nombre);

    const ciudadOK =
        ciudad &&
        ciudad.trim().length >= 2 &&
        /^[a-zA-ZÀ-ÿ\s]+$/.test(ciudad)
    const paisOK =
        pais &&
        pais.trim().length >= 2 &&
        /^[a-zA-ZÀ-ÿ\s]+$/.test(pais);

    return [nombreOK, ciudadOK, paisOK];
}

function comprobarNombre(nombre){
    return nombre &&
    nombre.trim().length <= 100 &&
    /^[a-zA-Z0-9\s]+$/.test(nombre);
}

function addWarehouseCard(warehouse){

    const container =
        document.getElementById("warehouseContainer");

    const card = document.createElement("a");
    card.classList.add("warehouseCardLink");
    card.href = `/warehouse/contain/${warehouse.id}`;
    card.innerHTML = `
        <div class="warehouseCard">
            <h4>${warehouse.nombreAlmacen}</h4>
            <p>Location: <span>${warehouse.ciudad}</span></p>
        </div>
    `;

    container.appendChild(card);
}

function borrarModal(){
    const modal =
        document.getElementById("warehouseModal");
    const modalNewBox =
        document.getElementById("warehouseModal_newBox");
    if(modal){
        modal.remove();
    }
    if (modalNewBox){
        modalNewBox.remove();
    }
}



//JS DE WHAREHOUSE (LISTAR CAJAS DE UN ALMACÉN)
function createNewBox(){
    crearModalNewBox();
}

function crearModalNewBox(){
    const modalNewBox = document.createElement("div");

    modalNewBox.id = "warehouseModal_newBox";
    modalNewBox.innerHTML = `
        <div class="modalContainer">
            <div class="modalContent">
                <h2>Nuevo almacén</h2>
                <label class="label-modal-createWarehouse">
                    Dale un nombre a tu caja...
                    <input id="nombreBox-create" placeholder="Nombre" type="text" maxlength="50">
                </label><br>
                <div class="modal-buttonsContainer">
                    <button onclick="guardarBox()">
                        Guardar
                    </button>
                    <button onclick="borrarModal()">
                        Cancelar
                    </button>
                </div>
            </div>
        </div>
    `;

    document.body.appendChild(modalNewBox);
}

async function guardarBox(){
    var valorNombreBox = document.getElementById("nombreBox-create").value;
    var id_almacen = location.href.split("/").at(-1);
    console.log(id_almacen);

    if(comprobarNombre(valorNombreBox)){
        const data = {
            nombreCaja: valorNombreBox,
            locationId: id_almacen
        };

        try{
            const response = await fetch("/warehouses/box/api", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(data)
            });

            if(!response.ok){
                throw new Error("Error creando caja, " + response);
            }else{
                const box = await response.json();
                addBoxCard(box);
                borrarModal();
            }

        }catch(error){
            console.error(error);
            alert("Error al crear caja");
        }
    }else{
        alert("Revise los campos al crear su caja.");
    }
}
function addBoxCard(box){

    const containerLink = document.createElement("a")
    containerLink.classList.add("warehouseCardLink");
    const container =
    document.getElementById("warehouseContainer");
    const card = document.createElement("div");
    card.classList.add("warehouseCard");
    card.id = "box-" + box.id;
    card.innerHTML = `
        <h3>${box.nombre}</h3>
        
    `;
    card.innerHTML += `
    <div id="|detalleCard-Box-${box.id}|">
            <p>Cantidad Total: ${box.cantidadTotal}</p>
        </div>
    `;

    containerLink.appendChild(card);
    container.appendChild(containerLink);
}