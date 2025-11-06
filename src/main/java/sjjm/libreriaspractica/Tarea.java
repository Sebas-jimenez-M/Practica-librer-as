
package sjjm.libreriaspractica;

/**
 *
 * @author sebai
 */
public class Tarea {
    public int id;
    public String name;
    public String descripcion;
    public boolean  complete;

    public Tarea(int id, String name, String descripcion, boolean complete) {
        this.id = id;
        this.name = name;
        this.descripcion = descripcion;
        this.complete = complete;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }

    @Override
    public String toString() {
        return "Tarea{" + "id=" + id + ", name=" + name + ", descripcion=" + descripcion + ", complete=" + complete + '}';
    }
    
    
}
