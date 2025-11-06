/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package sjjm.libreriaspractica;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author sebai
 */
public class LibreriasPractica {

    private static final Logger logger = LoggerFactory.getLogger(LibreriasPractica.class);


    public static void main(String[] args) {
           logger.info("Iniciando la aplicación de Tareas");

        // 2. Crea una instancia de Gson
        Gson gson = new Gson();

        // 3. Crea tus objetos de POO
        Tarea tarea1 = new Tarea(1, "Aprender Maven", "Cuesta mucho", false);
        Tarea tarea2 = new Tarea(2, "Aprender Gson", "Cuesta mas", false);
        List<Tarea> listaDeTareas = new ArrayList<>();
        listaDeTareas.add(tarea1);
        listaDeTareas.add(tarea2);
        String jsonTareas = gson.toJson(listaDeTareas);
        String jsonParaCargar = "[{\"id\":3,\"descripcion\":\"Leer de JSON\",\"completada\":true}]";
        Type tipoListaTareas = new TypeToken<List<Tarea>>(){}.getType();
        List<Tarea> tareasCargadas = gson.fromJson(jsonParaCargar, tipoListaTareas);
        logger.info("Lista de tareas convertida a JSON:");
        System.out.println(jsonTareas);
    
        logger.info("Tareas cargadas desde JSON:");
        
        System.out.println(tareasCargadas.getFirst().toString());
        
        


    }
}
