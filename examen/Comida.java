public class Comida{

    public class comida extends itemMenu {
        private boolean esVegetariano;
        public comida (String id, String nombre, double precio ){
            super (id,nombre, precio);
            this.esVegetariano = esVegetariano;
            
        }
        @Override
        public String obtenerDetalles(){
            super.obtenerDetalles();

             if(esVegetariano == true){
                System.out.println(" Si es vegetariano");
             }else{
                System.out.println("No es vegetariano");
             return obtenerDetalles();
            
           

             
            
        }
    }
        
}
    

           

            




