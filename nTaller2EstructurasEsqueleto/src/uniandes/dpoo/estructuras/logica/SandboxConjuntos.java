package uniandes.dpoo.estructuras.logica;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.Arrays;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre conjuntos implementados usando un árbol (TreeSet).
 *
 * Todos los métodos deben operar sobre el atributo arbolCadenas que se declara como un NavigableSet.
 * 
 * El objetivo de usar el tipo NavigableSet es que sólo puedan usarse métodos de esa interfaz y no métodos adicionales provistos por la implementación concreta (TreeSet).
 * 
 * A diferencia de un Set, en un NavigableSet existe una noción de orden que en este caso corresponde al órden lexicográfico.
 * 
 * No pueden agregarse nuevos atributos.
 */
public class SandboxConjuntos
{
    /**
     * Un conjunto (set) de cadenas para realizar varias de las siguientes operaciones.
     * 
     * Por defecto, los elementos del conjunto están ordenados lexicográficamente.
     */
    private NavigableSet<String> arbolCadenas;

    /**
     * Crea una nueva instancia de la clase con las dos listas inicializadas pero vacías
     */
    public SandboxConjuntos( )
    {
        arbolCadenas = new TreeSet<String>( );
    }

    /**
     * Retorna una lista con las cadenas del conjunto ordenadas lexicográficamente
     * @return Una lista con las cadenas ordenadas
     */
    public List<String> getCadenasComoLista( )
    {
    	List<String> lista = new ArrayList<String>(arbolCadenas);
        return lista;
    }

    /**
     * Retorna una lista con las cadenas del conjunto, ordenadas lexicográficamente de mayor a menor.
     * @return Una lista con las cadenas ordenadas de mayor a menor
     */
    public List<String> getCadenasComoListaInvertida( )
    {
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	List<String> nuevaLista = new ArrayList<String>();
    	for(int i = lista.size() - 1; i >= 0; i--) 
    	{
    		nuevaLista.addLast(lista.get(i));
    	}
        return nuevaLista;
    }

    /**
     * Retorna la cadena que sea lexicográficamente menor en el conjunto de cadenas.
     * 
     * Si el conjunto está vacío, debe retornar null.
     * @return La primera cadena del conjunto, o null si está vacío.
     */
    public String getPrimera( )
    {
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	if(lista.size() == 0) 
    	{
    		return null;
    	}
    	else 
    	{
    		String primera = lista.getFirst();
    		return primera;
    	}
        
    }

    /**
     * Retorna la cadena que sea lexicográficamente mayor en el conjunto de cadenas
     * 
     * Si el conjunto está vacío, debe retornar null.
     * @return La última cadena del conjunto, o null si está vacío.
     */
    public String getUltima( )
    {
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	if(lista.size() == 0) 
    	{
    		return null;
    	}
    	else 
    	{
    		String ultima = lista.getLast();
    		return ultima;
    	}
    }

    /**
     * Retorna una colección con las cadenas que hacen parte del conjunto de cadenas y son mayores o iguales a la cadena que se recibe por parámetro
     * @param cadena
     * @return Una colección de cadenas mayores a la cadena dada. Si la cadena hace parte del conjunto, debe hacer parte de la colección retornada.
     */
    public Collection<String> getSiguientes( String cadena )
    {
    	Collection<String> newCollection = new ArrayList<String>();
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	cadena.toLowerCase();
    	for(int i = 0; i < lista.size(); i++) 
    	{
    		lista.get(i).toLowerCase();
    		if(cadena.compareTo(lista.get(i)) >= 0) 
    		{
    			newCollection.add(lista.get(i));
    		}
    	}
        return newCollection;
    }

    /**
     * Retorna la cantidad de valores en el conjunto de cadenas
     * @return
     */
    public int getCantidadCadenas( )
    {
        return arbolCadenas.size();
    }

    /**
     * Agrega un nuevo valor al conjunto de cadenas.
     * 
     * Este método podría o no aumentar el tamaño del conjunto, dependiendo de si el número está repetido o no.
     * 
     * @param cadena La cadena que se va a agregar.
     */
    public void agregarCadena( String cadena )
    {
    	if(arbolCadenas.contains(cadena) == false) 
    	{
    		arbolCadenas.add(cadena);
    	}
    }

    /**
     * Elimina una cadena del conjunto de cadenas
     * @param cadena La cadena que se va eliminar
     */
    public void eliminarCadena( String cadena )
    {
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	lista.remove(cadena);
    }

    /**
     * Elimina una cadena del conjunto de cadenas, independientemente de las mayúsculas o minúsculas
     * @param cadena La cadena que se va eliminar, sin tener en cuenta las mayúsculas o minúsculas
     */
    public void eliminarCadenaSinMayusculasOMinusculas( String cadena )
    {
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	cadena.toLowerCase();
    	for(int i = 0; i < lista.size(); i++) 
    	{
    		lista.get(i).toLowerCase();
    	}
    	lista.remove(cadena);
    }

    /**
     * Elimina la primera cadena del conjunto
     */
    public void eliminarPrimera( )
    {
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	lista.removeFirst();
    }

    /**
     * Reinicia el conjunto de cadenas con las representaciones como Strings de los objetos contenidos en la lista del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Una lista de objetos
     */
    public void reiniciarConjuntoCadenas( List<Object> objetos )
    {
    	for(int i = 0; i < objetos.size(); i++) 
    	{
    		objetos.get(i).toString();
    	}
    }

    /**
     * Modifica el conjunto de cadenas para que todas las cadenas estén en mayúsculas.
     * 
     * Note que esta operación podría modificar el órden de los elementos dentro del conjunto.
     */
    public void volverMayusculas( )
    {
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	for(int i = 0; i < lista.size(); i++) 
    	{
    		lista.get(i).toUpperCase();
    	}
    }

    /**
     * Construye un árbol de cadenas donde todas las cadenas están organizadas de MAYOR a MENOR.
     */
    public TreeSet<String> invertirCadenas( )
    {
    	TreeSet<String> invertido = new TreeSet<String>(arbolCadenas.descendingSet());
        return invertido;
    }

    /**
     * Verifica si todos los elementos en el arreglo de cadenas del parámetro hacen parte del conjunto de cadenas
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si todos los elementos del arreglo están dentro del conjunto
     */
    public boolean compararElementos( String[] otroArreglo )
    {
    	boolean iguales = true;
    	List<String> lista = new ArrayList<String>(arbolCadenas);
    	Arrays.sort(otroArreglo);
    	for(int i = 0; i < otroArreglo.length && iguales == true; i++) 
    	{
    		if(lista.contains(otroArreglo[i]) == false) 
    		{
    			iguales = false;
    		}
    	}
        return iguales;
    }

}
