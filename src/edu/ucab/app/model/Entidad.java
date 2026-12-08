package edu.ucab.app.model;

package edu.ucab.app.model;

public abstract class Entidad {
    private final String id;

    protected Entidad(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
