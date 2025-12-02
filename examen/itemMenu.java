public class itemMenu {
    private String id;
    private String nombre;
    private double precio;
    

    public itemMenu ( String ide, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;

        
    }
     public String getid(){
        return id;

    }
     public void setid(){
        this.id = id;

     } 
     public String getnombre(){
        return nombre;

    }
     public void setnombre(){
        this.nombre = nombre;
        
     } 
      public double getprecio(){
        return precio;

    }
     public void setprecio(){
        this.precio = precio;

     }
     public String obtenerDetalles(){
        System.out.println("el id es :"+ id, " el nombre es;" + nombre, " el precio es:" + precio);
        return obtenerDetalles();
     }

        


    

}
