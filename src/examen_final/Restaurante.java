package examen_final;
public class Restaurante {
    private Integer codigo;
    private String alimento;
    private Integer cantidad;
    private Integer precio;
    private Integer total;                  
    
    /**
     * @return the codigo
     */
    public Integer getCodigo() {
        return codigo;
    }

    public Restaurante(int codigo, String alimento, int cantidad, int precio, int total) {
        this.codigo = codigo;
        this.alimento = alimento;
        this.cantidad = cantidad;
        this.precio = precio;
        this.total = total;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    /**
     * @return the alimneto
     */
    public String getAlimento() {
        return alimento;
    }

    /**
     * @param cantidad the edad to set
     */
    public void setEdad(Integer cantidad) {
        this.cantidad =cantidad;
    }

    /**
     * @return the cantidad
     */
    public Integer getCantidad() {
        return cantidad;
    }

    /**
     * @param cantidad the nombre to set
     */
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
    
    /**
     * @return the precio
     */
    public Integer getPrecio() {
        return precio;
    }

    /**
     * @param precio the nombre to set
     */
    public void setPrecio(Integer precio) {
        this.precio = precio;
    }
    
    /**
     * @return the precio
     */
    public Integer getTotal() {
        return total;
    }

    /**
     * @param total the nombre to set
     */
    public void setTotal(Integer total) {
        this.total = total;
    }    
}
