package arbolnario;

public class Estructura_Arbol {

    private Nodo raiz;          //Nodo raiz del árbol

    public Estructura_Arbol() {
        this.raiz = null;       //Inicializamos la raíz como null
    }

    public Nodo getRaiz() {
        return raiz;
    }

    //Metodo para mostrar el árboL
    public void mostrar(Nodo r) {
        Nodo p = r;

        while (p != null) {
            if (!p.isSw()) {                             //Si sw=false -> es un dato real
                System.out.println("\nNombre: " + p.getNombre()
                        + "\nCedula: " + p.getCedula()
                        + "\nEdad: " + p.getEdad()); //Lo imprime
            } else {                                     //Si sw=true -> es un nodo interno
                mostrar(p.getLigaLista());               //Baja a sus hijos
            }
            p = p.getLiga();                             //Avanza al siguiente hermano
        }
    }

    //Metodo para gestionar la insercion
    public void insertarNodoArbol(String dato, int cedula, int edad) {
        if (raiz == null) {
            raiz = new Nodo(false, dato, cedula, edad); // Primer nodo -> raiz
            return;
        }
        System.out.println("\nDebe indicar la cedula del padre para insertar cuando el arbol ya tiene raiz.");
    }
    // Insercion indicando el padre por cedula (usado por el menu)
    public void insertarNodoArbol(String dato, int cedula, int edad, int cedulaPadre) {
        if (raiz == null) {
            raiz = new Nodo(false, dato, cedula, edad); // Si esta vacio, crea la raiz
            return;
        }

        boolean insertado = insertarNodo(raiz, cedulaPadre, dato, cedula, edad);
        if (!insertado) {
            System.out.println("\nNo se encontro el padre especificado. No se pudo insertar el nodo.");
        } else {
            System.out.println("\nNodo insertado correctamente.");
        }
    }

    //Metodo para buscar el padre e insertar el nuevo nodo
    public boolean insertarNodo(Nodo r, int cedulaPadre, String dato, int cedula, int edad) {
        Nodo p = r;
        boolean insertado = false;

        while(p != null && !insertado) {

            if(!p.isSw()){ //Nodo normal (sw=false)

                //Si encontramos el padre por cédula
                if(p.getCedula() == cedulaPadre){

                    //Caso 1: El nodo es la raiz o es el 1er nodo de su lista
                    if(p == raiz || p == r){
                        // Crear el nuevo nodo
                        Nodo nuevoNodo = new Nodo(false, dato, cedula, edad);

                        // Insertar ordenado por cédula en la lista de hermanos
                        Nodo actual = p;
                        Nodo anterior = null;

                        // Buscar la posición correcta para insertar
                        while(actual != null && actual.getCedula() < cedula){
                            anterior = actual;
                            actual = actual.getLiga();
                        }

                        // Insertar en la posición encontrada
                        if(anterior == null){
                            // Insertar al inicio (antes del primer hermano)
                            nuevoNodo.setLiga(p.getLiga());
                            p.setLiga(nuevoNodo);
                        } else {
                            // Insertar en medio o al final
                            nuevoNodo.setLiga(actual);
                            anterior.setLiga(nuevoNodo);
                        }

                        insertado = true;
                        return insertado;
                    }

                    //Caso 2: El nodo padre se encuentra en la lista de hermanos (no es el primero)
                    else {
                        //Transforma el nodo padre en un nodo interno
                        Nodo copia = new Nodo(false, p.getNombre(), p.getCedula(), p.getEdad()); //Copia el nodo actual
                        Nodo nuevo = new Nodo(false, dato, cedula, edad); //Crea el nuevo nodo

                        p.setSw(true);  //Marca el nodo como interno

                        // Insertar ordenado por cédula
                        if(copia.getCedula() < nuevo.getCedula()){
                            // copia va primero
                            p.setLigaLista(copia);
                            copia.setLiga(nuevo);
                        } else {
                            // nuevo va primero
                            p.setLigaLista(nuevo);
                            nuevo.setLiga(copia);
                        }

                        insertado = true;
                        return insertado;
                    }
                }

                p = p.getLiga(); //Avanza al siguiente hermano

            } else {             //Nodo interno (sw=true)
                insertado = insertarNodo(p.getLigaLista(), cedulaPadre, dato, cedula, edad); //Busca recursivamente en sus hijos
                if (!insertado) {
                    p = p.getLiga(); //Si no se insertó, avanza al siguiente hermano
                }
            }
        }
        return insertado; //Retorna si se insertó o no
    }

    //Metodo para eliminar un nodo (apartir de su cedula) ------------------

    //Metodo para actualizar un nodo (apartir de su cedula, se actualiza el nombre, cedula y la edad)
    public void actualizarNodoArbol(int cedula, String nuevoNombre, int nuevaCedula, int nuevaEdad) {
        if (raiz == null) {
            System.out.println("\nEl árbol está vacío. No se puede actualizar.");
            return;
        } else {
            boolean actualizado = actualizarNodo(raiz, cedula, nuevoNombre, nuevaCedula, nuevaEdad);
            if (!actualizado) {
                System.out.println("\nNo se encontró la cédula especificada. No se pudo actualizar el nodo.");
            } else {
                System.out.println("\nNodo actualizado correctamente.");
            }
        }
    }

    //Metodo para buscar el nodo a actualizar y modificar su nombre, cedula y edad
    public boolean actualizarNodo(Nodo r, int cedula, String nuevoNombre, int nuevaCedula, int nuevaEdad) {
        Nodo p = r;
        Nodo anterior = null;
        boolean actualizado = false;

        while (p != null && !actualizado) {
            if (!p.isSw()) { //Nodo normal (sw=false)
                if (p.getCedula() == cedula) { //Si encontramos el nodo por cédula
                    p.setNombre(nuevoNombre); //Actualizamos el nombre
                    p.setCedula(nuevaCedula); //Actualizamos la cédula
                    p.setEdad(nuevaEdad);     //Actualizamos la edad

                    // Reorganizar el nodo si la cédula cambió
                    if (cedula != nuevaCedula) {
                        reorganizarNodo(r, p, anterior);
                    }

                    actualizado = true;
                    return actualizado;
                }
                anterior = p;
                p = p.getLiga(); //Avanza al siguiente hermano
            } else {             //Nodo interno (sw=true)
                actualizado = actualizarNodo(p.getLigaLista(), cedula, nuevoNombre, nuevaCedula, nuevaEdad); //Busca recursivamente en sus hijos
                if (!actualizado) {
                    anterior = p;
                    p = p.getLiga(); //Si no se actualizó, avanza al siguiente hermano
                }
            }
        }
        return actualizado; //Retorna si se actualizó o no
    }
    //Metodo para reorganizar un nodo en su lista de hermanos
    private void reorganizarNodo(Nodo raizBusqueda, Nodo nodoActualizar, Nodo anteriorNodo) {
        // Si el nodo no cambió de posición en la lista, no hace falta reorganizar
        if (anteriorNodo == null) {
            // Es el primer nodo de la lista (la raíz)
            // Buscar su nueva posición
            Nodo actual = nodoActualizar.getLiga();
            Nodo anteriorTemp = nodoActualizar;

            while (actual != null && actual.getCedula() < nodoActualizar.getCedula()) {
                anteriorTemp = actual;
                actual = actual.getLiga();
            }

            // Si encontró una posición diferente
            if (actual != nodoActualizar.getLiga()) {
                // Sacar el nodo de su posición actual
                nodoActualizar.setLiga(actual);
                // Insertarlo en su nueva posición
                anteriorTemp.setLiga(nodoActualizar);
            }
        } else {
            // El nodo no es el primero, buscar su nueva posición
            Nodo actual = raizBusqueda;
            Nodo anteriorPos = null;

            // Buscar la posición correcta desde el inicio
            while (actual != null && actual.getCedula() < nodoActualizar.getCedula()) {
                anteriorPos = actual;
                actual = actual.getLiga();
            }

            // Si la nueva posición es diferente a la actual
            if (actual != nodoActualizar && actual != nodoActualizar.getLiga()) {
                // Sacar el nodo de su posición actual
                anteriorNodo.setLiga(nodoActualizar.getLiga());

                // Insertarlo en su nueva posición
                if (anteriorPos == null) {
                    nodoActualizar.setLiga(raizBusqueda);
                    // Actualizar la raíz si es necesario (solo si es la raíz global)
                    if (raizBusqueda == raiz) {
                        raiz = nodoActualizar;
                    }
                } else {
                    nodoActualizar.setLiga(actual);
                    anteriorPos.setLiga(nodoActualizar);
                }
            }
        }
    }

    //Metodo para mostrar el padre de una persona (apartir de su cedula)
    public Nodo mostrarPadre(Nodo r, int cedula, Nodo padreActual){
        Nodo p = r;
        Nodo padre = padreActual; // Hereda el padre que venia del nivel anterior

        while(p != null){

            if(!p.isSw()){ //Nodo normal (sw=false)

                //Caso 1: La persona es la raiz (no tiene padre)
                if(p == raiz && p.getCedula() == cedula){
                    return null; //Retorna null para indicar que no tiene padre
                } else {
                    //Caso 2: La persona es un padre y no es la persona buscada
                    if(p == r && p.getCedula() != cedula){
                        padre = p; //Actualiza el padre actual
                    } else {
                        //Caso 3: Encontramos la persona buscada y retornamos su padre
                        if(p.getCedula() == cedula){
                            return padre; //Retorna el padre encontrado
                        }
                    }
                }

            } else { // Es un nodo interno (sw=true)
                //Busca recursivamente en sus hijos
                Nodo encontradoPadre = mostrarPadre(p.getLigaLista(), cedula, padre);
                if(encontradoPadre != null) {
                    padre = encontradoPadre; //Actualiza el padre encontrado en la recursión
                    return padre; //Retorna el padre encontrado
                }
            }
            p = p.getLiga(); //Avanza al siguiente hermano
        }

        return null; //Retorna null si no se encontró la persona buscada

    }

    //Metodo para mostrar los hijos de una persona (apartir de su cedula)
    public void mostrarHijos(Nodo r, int cedula){
        Nodo p = r;
        while(p!=null){
            if (!p.isSw()){ //Nodo normal? (sw=false)

                //Caso 1: La persona es cabeza de su lista de hermanos (es el padre y p==r)
                //Miramos si tiene hijos porque es cabeza de lista
                if(p.getCedula() == cedula && p == r){
                    System.out.println("\nLos hijos de la persona con cédula " + cedula + " son:");
                    mostrar(p.getLiga()); //Muestra sus hijos (que son los hermanos de su lista)
                } else {
                    //Caso 2: El dato es la raiz
                    //Miramos si tiene hijos porque es la raiz
                    if (p.getCedula() == cedula && p == raiz){
                        System.out.println("\nLos hijos de la persona con cédula " + cedula + " son:");
                        mostrar(p.getLiga()); //Muestra sus hijos (que son los hermanos de su lista)
                    } else {
                        //Caso 3: El dato es un nodo normal que no es cabeza de lista ni la raiz
                        //No tiene hijos porque no es cabeza de lista ni la raiz, por lo que no se muestra nada
                        if(p.getCedula() == cedula){
                            System.out.println("\nLa persona con cédula " + cedula + " no tiene hijos registrados en el árbol.");
                            break; //Sale del ciclo porque ya encontró la persona buscada, aunque no tenga hijos
                        }
                    }

                }

            } else {
                //Es un nodo interno (sw=true), busca recursivamente en sus hijos
                mostrarHijos(p.getLigaLista(), cedula);
            }
            p = p.getLiga(); //Avanza al siguiente hermano
        }
    }

    //Metodo para mostrar los hermanos de una persona (apartir de su cedula)
    public void mostrarHermanos(Nodo r, int nvlCedula, int nvlActual, int cedula, Nodo padreDato){
        Nodo p = r;
        int nvl = nvlActual; //Hereda el nivel actual que venia del nivel anterior
        boolean tieneHermanos = false; //Bandera para verificar si se encontraron hermanos

        while(p != null){

            if (!p.isSw()){ //Nodo normal? (sw=false)

                //Si estamos en el mismo nivel y no es la persona buscada
                if(nvl == nvlCedula && p.getCedula() != cedula && mostrarPadre(raiz, p.getCedula(), raiz) == padreDato){
                    System.out.println("\nNombre: " + p.getNombre()
                            + "\nCedula: " + p.getCedula()
                            + "\nEdad: " + p.getEdad());
                    tieneHermanos = true; //Marca que se encontró al menos un hermano
                }

            } else { //Es un nodo interno (sw=true), busca recursivamente en sus hijos aumentando el nivel
                mostrarHermanos(p.getLigaLista(), nvlCedula, nvl, cedula, padreDato);
            }

            //Solo aumenta el nivel en cabeza de lista
            if(p == r && p == raiz){ //Si es la raiz, aumenta el nivel
                nvl++; //Aumenta el nivel al bajar a la lista de hermanos
            }

            p = p.getLiga(); //Avanza al siguiente hermano

        }

        //Si terminó el recorrido y no encontró hermanos, muestra el mensaje
        if(r == raiz && !tieneHermanos){
            System.out.println("\nLa persona con cédula " + cedula + " no tiene hermanos.");
        }
    }
    //Metodo para mostrar el nivel de una persona (apartir de su cedula)
    public int mostrarNivel(Nodo r, int cedula, int nvlActual){
        Nodo p = r;
        int nvl = nvlActual; //Hereda el nvel actual que venia del nivel anterior
        int indiceNivel;

        while (p != null){

            if(!p.isSw()){ //Nodo normal? (sw=false)

                //Caso 1: la persona es la raiz
                if(p.getCedula() == cedula && p == raiz){
                    return nvl; //Retorna el nivel actual
                } else {
                    //Caso 2: Encontro la persona buscada
                    if (p.getCedula() == cedula) {
                        return nvl; //Retorna el nivel actual
                    }
                }

            } else { //Nodo interno? (sw=true)
                indiceNivel = mostrarNivel(p.getLigaLista(), cedula, nvl); //Busca recursivamente en sus hijos
                if (indiceNivel != 0){
                    nvl = indiceNivel; //Actualiza el nivel encontrado en la recursión
                    return nvl; //Retorna el nivel encontrado
                }
            }

            //Solo aumenta el nivel en cabeza de lista
            if((p == r && p == raiz) && p.getCedula() != cedula){ //Si es la raiz, aumenta el nivel
                nvl++; //Aumenta el nivel al bajar a la lista de hermanos
            }

            p = p.getLiga(); //Avanza al siguiente hermano
        }

        return 0; //Retorna 0 si no se encontró la persona buscada
    }

    //Metodo para mostrar los ancestros de una persona (apartir de su cedula)
    public void mostrarAncestros(Nodo r, int cedula){

        if (r == raiz){
            Nodo persona = buscarPersona(raiz, cedula); //Busca el nodo de la persona por su cédula

            if (persona == null){
                System.out.println("\nLa persona con cédula " + cedula + " no se encuentra en el árbol.");
                return;
            }
            if (persona == raiz){
                System.out.println("\nLa persona con cédula " + cedula + " es la raíz del árbol y no tiene ancestros.");
                return;
            }
        }

        //Busca recursivamente el padre de la persona y lo muestra, luego busca el padre del padre y así sucesivamente hasta llegar a la raíz
        Nodo padre = mostrarPadre(r, cedula, r);

        if (padre == null){
            return; //Si el padre es null, ya llegamos a la raíz y se detiene la recursión
        }

        //Primero sube recursivamente hasta la raiz para mostrar los ancestros en orden desde el más lejano hasta el más cercano
        mostrarAncestros(r, padre.getCedula());

        //Luego lo imprime al volver (orden raiz : padre directo)
        System.out.println("\nNombre: " + padre.getNombre()
                + "\nCedula: " + padre.getCedula()
                + "\nEdad: " + padre.getEdad());
    }

    //Metodo para mostrar los descendientes de una persona (apartir de su cedula)
    public void mostrarDescendientes(Nodo r, int cedula){

        //Verificacion inicial
        if (r == raiz){
            Nodo persona = buscarPersona(raiz, cedula); //Busca el nodo de la persona por su cédula

            if (persona == null){
                System.out.println("\nLa persona con cédula " + cedula + " no se encuentra en el árbol.");
                return;
            }
        }

        Nodo p = r;

        while(p != null){

            if(!p.isSw()){ //Nodo normal? (sw=false)

                if(p.getCedula() == cedula){ //Encontro la persona?

                    if(p == r || p == raiz){
                        //Tiene hijos y los muestra
                        mostrar(p.getLiga());
                    } else {
                        //No es cabeza de lista ni la raiz
                        System.out.println("\nLa persona con cédula " + cedula + " no tiene descendientes registrados en el árbol.");
                    }
                    return;
                }

            } else {
                //Es un nodo interno (sw=true), busca recursivamente en sus hijos
                mostrarDescendientes(p.getLigaLista(), cedula);
            }
            p = p.getLiga(); //Avanza al siguiente hermano
        }
    }

    //Metodo para mostrar nodo con mayor numero de hijos

    //Metodo para buscar un nodo por su cedula
    public Nodo buscarPersona(Nodo r, int cedula){
        Nodo p = r; //p incia en el nodo raiz
        Nodo personaEncontrada = null;

        while(p != null && personaEncontrada == null){ //mientras haya nodos y no hayamos encontrado

            if(!p.isSw()){ //Es un nodo normal? (sw=false)
                if(p.getCedula() == cedula){
                    personaEncontrada = p; //Guardamos el nodo encontrado
                    return personaEncontrada; //Retornamos el nodo encontrado
                }
            } else { //Es un nodo interno? (sw=true)
                personaEncontrada = buscarPersona(p.getLigaLista(), cedula); //Buscar recursivamente en sus hijos
            }
            p = p.getLiga(); //Avanza al siguiente hermano
        }
        return personaEncontrada; //Retorna el nodo encontrado o null si no se encontró
    }
}
