package uniandes.dpoo.estructuras.logica;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Esta clase tiene un conjunto de métodos para practicar operaciones sobre mapas.
 *
 * Todos los métodos deben operar sobre el atributo mapaCadenas que se declara como un Map.
 * 
 * En este mapa, las llaves serán cadenas y los valores serán también cadenas. La relación entre los dos será que cada llave será igual a la cadena del valor, pero invertida.
 * 
 * El objetivo de usar el tipo Map es que sólo puedan usarse métodos de esa interfaz y no métodos adicionales provistos por la implementación concreta (HashMap).
 * 
 * No pueden agregarse nuevos atributos.
 */
public class SandboxMapas
{
    /**
     * Un mapa de cadenas para realizar varias de las siguientes operaciones.
     * 
     * Las llaves del mapa son cadenas, así como los valores.
     * 
     * Las llaves corresponden a invertir la cadena que aparece asociada a cada llave.
     */
    private Map<String, String> mapaCadenas;

    /**
     * Crea una nueva instancia de la clase con las dos listas inicializadas pero vacías
     */
    public SandboxMapas( )
    {
        mapaCadenas = new HashMap<String, String>( );
    }

    /**
     * Retorna una lista con las cadenas del mapa (los valores) ordenadas lexicográficamente
     * @return Una lista ordenada con las cadenas que conforman los valores del mapa
     */
    public List<String> getValoresComoLista( )
    {
    	Collection<String> collectionValues = mapaCadenas.values();
    	List<String> listaValores = new ArrayList<>(collectionValues);
    	listaValores.sort(null);
        return listaValores;
    }

    /**
     * Retorna una lista con las llaves del mapa ordenadas lexicográficamente de mayor a menor
     * @return Una lista ordenada con las cadenas que conforman las llaves del mapa
     */
    public List<String> getLlavesComoListaInvertida( )
    {
    	Collection<String> collectionKeys = mapaCadenas.keySet();
    	List<String> listaLlaves = new ArrayList<>(collectionKeys);
    	listaLlaves.sort(null);
        return listaLlaves;
    }

    /**
     * Retorna la cadena que sea lexicográficamente menor dentro de las llaves del mapa .
     * 
     * Si el mapa está vacío, debe retornar null.
     * @return
     */
    public String getPrimera( )
    {
    	Collection<String> collectionKeys = mapaCadenas.keySet();
    	List<String> listaLlaves = new ArrayList<>(collectionKeys);
    	listaLlaves.sort(null);
    	String primera = listaLlaves.getFirst();
        return primera;
    }

    /**
     * Retorna la cadena que sea lexicográficamente mayor dentro de los valores del mapa
     * 
     * Si el conjunto está vacío, debe retornar null.
     * @return
     */
    public String getUltima( )
    {
    	Collection<String> collectionValues = mapaCadenas.values();
    	List<String> listaValores = new ArrayList<>(collectionValues);
    	listaValores.sort(null);
    	String ultima = listaValores.getLast();
        return ultima;
    }

    /**
     * Retorna una colección con las llaves del mapa, convertidas a mayúsculas.
     * 
     * El orden de las llaves retornadas no importa.
     * @return Una lista de cadenas donde todas las cadenas están en mayúsculas
     */
    public Collection<String> getLlaves( )
    {
    	List<String> mayusculas = new ArrayList<String>();
    	Collection<String> collectionKeys = mapaCadenas.keySet();
    	Object[] listKeys = collectionKeys.toArray();
    	for(Object cadena : listKeys) 
    	{
    		cadena.toString().toUpperCase();
    		mayusculas.addLast((String) cadena);
    	}
        return mayusculas;
    }

    /**
     * Retorna la cantidad de *valores* diferentes en el mapa
     * @return
     */
    public int getCantidadCadenasDiferentes( )
    {
    	Collection<String> collectionValues = mapaCadenas.values();
    	Object[] valores = collectionValues.toArray();
    	List<String> diferentes = new ArrayList<String>();
    	int cantidad = 0;
    	for(int i = 0; i < valores.length; i++) 
    	{
    		if(diferentes.contains(valores[i]) == false) 
    		{
    			diferentes.addLast((String) valores[i]);
    		}
    	}
    	cantidad = diferentes.size();
    	return cantidad;
    }

    /**
     * Agrega un nuevo valor al mapa de cadenas: el valor será el recibido por parámetro, y la llave será la cadena invertida
     * 
     * Este método podría o no aumentar el tamaño del mapa, dependiendo de si ya existía la cadena en el mapa
     * 
     * @param cadena La cadena que se va a agregar al mapa
     */
    public void agregarCadena( String cadena )
    {
    	char[] listCadena = cadena.toCharArray();
    	char[] listInvertida = new char[listCadena.length];
    	int j = 0;
    	for(int i = listCadena.length; i >= 0; i--) 
    	{
    		listInvertida[j] = listCadena[i];
    		j += 1;
    	}
    	String key = listInvertida.toString();
    	mapaCadenas.put(key, cadena);
    	
    }

    /**
     * Elimina una cadena del mapa, dada la llave
     * @param cadena La llave para identificar el valor que se debe eliminar
     */
    public void eliminarCadenaConLLave( String llave )
    {
    	mapaCadenas.remove(llave);
    }

    /**
     * Elimina una cadena del mapa, dado el valor
     * @param cadena El valor que se debe eliminar
     */
    public void eliminarCadenaConValor( String valor )
    {
    	Collection<String> collectionValues = mapaCadenas.values();
    	Collection<String> collectionKeys = mapaCadenas.keySet();
    	Object[] listKeys = collectionKeys.toArray();
    	Object[] listValues = collectionValues.toArray();
    	int index = 0;
    	int i = 0;
    	while(i < listValues.length && index == 0) 
    	{
    		if(listValues[i] == valor) 
    		{
    			index = i;
    		}
    	}
    	String key = (String) listKeys[i];
    	mapaCadenas.remove(key, valor);
    }

    /**
     * Reinicia el mapa de cadenas con las representaciones como Strings de los objetos contenidos en la lista del parámetro 'objetos'.
     * 
     * Use el método toString para convertir los objetos a cadenas.
     * @param valores Una lista de objetos
     */
    public void reiniciarMapaCadenas( List<Object> objetos )
    {
    	List<String> nuevaList = new ArrayList<String>();
    	for(int i = 0; i < objetos.size(); i++) 
    	{
    		nuevaList.addLast(objetos.get(i).toString());
    	}
    }

    /**
     * Modifica el mapa de cadenas reemplazando las llaves para que ahora todas estén en mayúsculas pero sigan conservando las mismas cadenas asociadas.
     */
    public void volverMayusculas( )
    {
    	List<String> mayusculas = new ArrayList<String>();
    	Collection<String> collectionKeys = mapaCadenas.keySet();
    	Object[] listKeys = collectionKeys.toArray();
    	for(Object cadena : listKeys) 
    	{
    		cadena.toString().toUpperCase();
    		mayusculas.addLast((String) cadena);
    	}
    	Collection<String> collectionValues = mapaCadenas.values();
    	Object[] listValues = collectionValues.toArray();
    	for(int i = 0; i < mayusculas.size(); i++) 
    	{
    		mapaCadenas.put(mayusculas.get(i), (String) listValues[i]);
    	}
    }

    /**
     * Verifica si todos los elementos en el arreglo de cadenas del parámetro hacen parte del mapa de cadenas (de los valores)
     * @param otroArreglo El arreglo de enteros con el que se debe comparar
     * @return True si todos los elementos del arreglo están dentro de los valores del mapa
     */
    public boolean compararValores( String[] otroArreglo )
    {
    	boolean iguales = true;
    	Collection<String> collectionValues = mapaCadenas.values();
    	Object[] listValues = collectionValues.toArray();
    	if(listValues.length != otroArreglo.length) 
    	{
    		iguales = false;
    	}
    	else 
    	{
    		Arrays.sort(listValues);
    		Arrays.sort(otroArreglo);
    		for(int i = 0; i < listValues.length && iguales == true; i++) 
        	{
        		if(listValues[i] != otroArreglo[i]) 
        		{
        			iguales = false;
        		}
        	}
    	}
        return iguales;
    }

}
