package vampirewargame;

public class TableroJuego {
    
    private Piezas[][] tablero;
    private boolean turnoBlancas;
    
    public TableroJuego() {
        tablero = new Piezas[6][6];
        turnoBlancas = true;
        inicializarTablero();
    }
    
    private void inicializarTablero() {
        tablero[0][0] = new HombreLobo(true);
        tablero[0][1] = new Vampiro(true);
        tablero[0][2] = new Muerte(true);
        tablero[0][3] = new Muerte(true);
        tablero[0][4] = new Vampiro(true);
        tablero[0][5] = new HombreLobo(true);
        
        tablero[5][0] = new HombreLobo(false);
        tablero[5][1] = new Vampiro(false);
        tablero[5][2] = new Muerte(false);
        tablero[5][3] = new Muerte(false);
        tablero[5][4] = new Vampiro(false);
        tablero[5][5] = new HombreLobo(false);
    }
    
    public Piezas getPieza(int fila, int columna) {
        try {
            if (fila < 0 || fila >= 6 || columna < 0 || columna >= 6) {
                return null;
            }
            return tablero[fila][columna];
        } catch (Exception e) {
            return null;
        }
    }
    
    public void setPieza(int fila, int columna, Piezas pieza) {
        try {
            if (fila >= 0 && fila < 6 && columna >= 0 && columna < 6) {
                tablero[fila][columna] = pieza;
            }
        } catch (Exception e) {
        }
    }
    
    public boolean esCasillaVacia(int fila, int columna) {
        return getPieza(fila, columna) == null;
    }
    
    public boolean esPiezaPropia(int fila, int columna) {
        Piezas pieza = getPieza(fila, columna);
        if (pieza == null) return false;
        return pieza.esBlanca() == turnoBlancas;
    }
    
    public boolean esPiezaEnemiga(int fila, int columna) {
        Piezas pieza = getPieza(fila, columna);
        if (pieza == null) return false;
        return pieza.esBlanca() != turnoBlancas;
    }
    
    public boolean esMovimientoValido(int filaOrigen, int colOrigen, int filaDestino, int colDestino) {
        Piezas pieza = getPieza(filaOrigen, colOrigen);
        
        if (pieza == null || !esPiezaPropia(filaOrigen, colOrigen)) {
            return false;
        }
        
        if (pieza instanceof Zombie) {
            return false;
        }
        
        if (esPiezaPropia(filaDestino, colDestino)) {
            return false;
        }
        
        int deltaFila = Math.abs(filaDestino - filaOrigen);
        int deltaCol = Math.abs(colDestino - colOrigen);
        int distancia = Math.max(deltaFila, deltaCol);
        
        if (pieza instanceof HombreLobo) {
            if (distancia <= 2) {
                if (!esCasillaVacia(filaDestino, colDestino)) {
                    return distancia == 1;
                }
                return caminoLibre(filaOrigen, colOrigen, filaDestino, colDestino);
            }
            return false;
        }
        
        if (distancia == 1) {
            return true;
        }
        
        return false;
    }
    
    private boolean caminoLibre(int filaOrigen, int colOrigen, int filaDestino, int colDestino) {
        int deltaFila = filaDestino - filaOrigen;
        int deltaCol = colDestino - colOrigen;
        
        int pasoFila = deltaFila == 0 ? 0 : deltaFila / Math.abs(deltaFila);
        int pasoCol = deltaCol == 0 ? 0 : deltaCol / Math.abs(deltaCol);
        
        return caminoLibreRecursivo(filaOrigen + pasoFila, colOrigen + pasoCol, filaDestino, colDestino, pasoFila, pasoCol);
    }
    
    private boolean caminoLibreRecursivo(int filaActual, int colActual, int filaDestino, int colDestino, int pasoFila, int pasoCol) {
        if (filaActual == filaDestino && colActual == colDestino) {
            return true;
        }
        
        if (!esCasillaVacia(filaActual, colActual)) {
            return false;
        }
        
        return caminoLibreRecursivo(filaActual + pasoFila, colActual + pasoCol, filaDestino, colDestino, pasoFila, pasoCol);
    }
    
    public boolean moverPieza(int filaOrigen, int colOrigen, int filaDestino, int colDestino) {
        if (!esMovimientoValido(filaOrigen, colOrigen, filaDestino, colDestino)) {
            return false;
        }
        
        Piezas pieza = getPieza(filaOrigen, colOrigen);
        setPieza(filaDestino, colDestino, pieza);
        setPieza(filaOrigen, colOrigen, null);
        
        return true;
    }
    
    public String atacarNormal(int filaAtacante, int colAtacante, int filaObjetivo, int colObjetivo) {
        Piezas atacante = getPieza(filaAtacante, colAtacante);
        Piezas objetivo = getPieza(filaObjetivo, colObjetivo);
        
        if (atacante == null || objetivo == null) {
            return "Error: pieza no encontrada";
        }
        
        if (!esPiezaPropia(filaAtacante, colAtacante) || !esPiezaEnemiga(filaObjetivo, colObjetivo)) {
            return "Error: no puedes atacar esa pieza";
        }
        
        int deltaFila = Math.abs(filaObjetivo - filaAtacante);
        int deltaCol = Math.abs(colObjetivo - colAtacante);
        int distancia = Math.max(deltaFila, deltaCol);
        
        if (distancia != 1) {
            return "Error: solo puedes atacar piezas adyacentes";
        }
        
        atacante.atacar(objetivo);
        
        String resultado = "Ataque realizado! ";
        if (!objetivo.estaViva()) {
            setPieza(filaObjetivo, colObjetivo, null);
            resultado += "Pieza enemiga destruida!";
        } else {
            resultado += "Al enemigo le quedan " + objetivo.getEscudo() + " de escudo y " + objetivo.getVida() + " de vida";
        }
        
        return resultado;
    }
    
    public boolean verificarFinJuego() {
        int blancas = contarPiezasVivasRecursivo(0, 0, true);
        int negras = contarPiezasVivasRecursivo(0, 0, false);
        
        return blancas == 0 || negras == 0;
    }
    
    private int contarPiezasVivasRecursivo(int fila, int col, boolean esBlanca) {
        if (fila >= 6) {
            return 0;
        }
        
        int siguienteCol = col + 1;
        int siguienteFila = fila;
        if (siguienteCol >= 6) {
            siguienteCol = 0;
            siguienteFila = fila + 1;
        }
        
        Piezas pieza = getPieza(fila, col);
        int contador = 0;
        
        if (pieza != null && pieza.estaViva() && pieza.esBlanca() == esBlanca) {
            contador = 1;
        }
        
        return contador + contarPiezasVivasRecursivo(siguienteFila, siguienteCol, esBlanca);
    }
    
    public String getGanador() {
        int blancas = contarPiezasVivasRecursivo(0, 0, true);
        int negras = contarPiezasVivasRecursivo(0, 0, false);
        
        if (blancas == 0) 
            return "Negras";
        if (negras == 0) 
            return "Blancas";
        return null;
    }
    
    public void cambiarTurno() {
        turnoBlancas = !turnoBlancas;
    }
    
    public final boolean isTurnoBlancas() {
        return turnoBlancas;
    }
    
    public Piezas[][] getTablero() {
        return tablero;
    }
    
    public String vampiroChuparSangre(int filaVampiro, int colVampiro, int filaObjetivo, int colObjetivo) {
        Piezas vampiro = getPieza(filaVampiro, colVampiro);
        Piezas objetivo = getPieza(filaObjetivo, colObjetivo);
        
        if (!(vampiro instanceof Vampiro)) {
            return "Error: solo el vampiro puede chupar sangre";
        }
        
        if (objetivo == null || !esPiezaEnemiga(filaObjetivo, colObjetivo)) {
            return "Error: objetivo invalido";
        }
        
        int deltaFila = Math.abs(filaObjetivo - filaVampiro);
        int deltaCol = Math.abs(colObjetivo - colVampiro);
        int distancia = Math.max(deltaFila, deltaCol);
        
        if (distancia != 1) {
            return "Error: el objetivo debe estar adyacente";
        }
        
        vampiro.ataqueEspecial(objetivo);
        
        String resultado = "Vampiro chupo sangre! Recupero 1 vida. ";
        if (!objetivo.estaViva()) {
            setPieza(filaObjetivo, colObjetivo, null);
            resultado += "Pieza enemiga destruida!";
        } else {
            resultado += "Al enemigo le quedan " + objetivo.getEscudo() + " de escudo y " + objetivo.getVida() + " de vida";
        }
        
        return resultado;
    }
    
    public String muerteLanzarLanza(int filaMuerte, int colMuerte, int filaObjetivo, int colObjetivo) {
        Piezas muerte = getPieza(filaMuerte, colMuerte);
        Piezas objetivo = getPieza(filaObjetivo, colObjetivo);
        
        if (!(muerte instanceof Muerte)) {
            return "Error: solo la muerte puede lanzar lanza";
        }
        
        if (objetivo == null || !esPiezaEnemiga(filaObjetivo, colObjetivo)) {
            return "Error: objetivo invalido";
        }
        
        int deltaFila = Math.abs(filaObjetivo - filaMuerte);
        int deltaCol = Math.abs(colObjetivo - colMuerte);
        int distancia = Math.max(deltaFila, deltaCol);
        
        if (distancia != 2) {
            return "Error: el objetivo debe estar a 2 casillas";
        }
        
        if (!caminoLibre(filaMuerte, colMuerte, filaObjetivo, colObjetivo)) {
            return "Error: hay obstruccion en el camino";
        }
        
        muerte.ataqueEspecial(objetivo);
        
        String resultado = "Muerte lanzo su lanza! Ignora escudo. ";
        if (!objetivo.estaViva()) {
            setPieza(filaObjetivo, colObjetivo, null);
            resultado += "Pieza enemiga destruida!";
        } else {
            resultado += "Al enemigo le quedan " + objetivo.getVida() + " de vida";
        }
        
        return resultado;
    }
    
    public String muerteConjurarZombie(int filaMuerte, int colMuerte, int filaDestino, int colDestino) {
        Piezas muerte = getPieza(filaMuerte, colMuerte);
        
        if (!(muerte instanceof Muerte)) {
            return "Error: solo la muerte puede conjurar zombies";
        }
        
        if (!esCasillaVacia(filaDestino, colDestino)) {
            return "Error: la casilla debe estar vacia";
        }
        
        Zombie zombie = ((Muerte) muerte).conjurarZombie();
        setPieza(filaDestino, colDestino, zombie);
        
        return "Zombie conjurado exitosamente!";
    }
    
    public String muerteAtaqueZombie(int filaMuerte, int colMuerte, int filaZombie, int colZombie, int filaObjetivo, int colObjetivo) {
        Piezas muerte = getPieza(filaMuerte, colMuerte);
        Piezas zombie = getPieza(filaZombie, colZombie);
        Piezas objetivo = getPieza(filaObjetivo, colObjetivo);
        
        if (!(muerte instanceof Muerte)) {
            return "Error: necesitas una muerte para ordenar al zombie";
        }
        
        if (!(zombie instanceof Zombie)) {
            return "Error: no hay zombie en esa posicion";
        }
        
        if (!esPiezaPropia(filaZombie, colZombie)) {
            return "Error: el zombie no es tuyo";
        }
        
        if (objetivo == null || !esPiezaEnemiga(filaObjetivo, colObjetivo)) {
            return "Error: objetivo invalido";
        }
        
        int deltaFila = Math.abs(filaObjetivo - filaZombie);
        int deltaCol = Math.abs(colObjetivo - colZombie);
        int distancia = Math.max(deltaFila, deltaCol);
        
        if (distancia != 1) {
            return "Error: el objetivo debe estar adyacente al zombie";
        }
        
        ((Muerte) muerte).ordenarZombieAtacar((Zombie) zombie, objetivo);
        
        String resultado = "Zombie ataco! ";
        if (!objetivo.estaViva()) {
            setPieza(filaObjetivo, colObjetivo, null);
            resultado += "Pieza enemiga destruida!";
        } else {
            resultado += "Al enemigo le quedan " + objetivo.getEscudo() + " de escudo y " + objetivo.getVida() + " de vida";
        }
        
        return resultado;
    }
    
    public int contarPiezasPerdidas(boolean esBlanca) {
        int total = 6;
        int vivas = contarPiezasNoZombieRecursivo(0, 0, esBlanca);
        return total - vivas;
    }
    
    private int contarPiezasNoZombieRecursivo(int fila, int col, boolean esBlanca) {
        if (fila >= 6) {
            return 0;
        }
        
        int siguienteCol = col + 1;
        int siguienteFila = fila;
        if (siguienteCol >= 6) {
            siguienteCol = 0;
            siguienteFila = fila + 1;
        }
        
        Piezas pieza = getPieza(fila, col);
        int contador = 0;
        
        if (pieza != null && pieza.esBlanca() == esBlanca && pieza.estaViva() && !(pieza instanceof Zombie)) {
            contador = 1;
        }
        
        return contador + contarPiezasNoZombieRecursivo(siguienteFila, siguienteCol, esBlanca);
    }
}
