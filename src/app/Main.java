
package app;

import model.Direccion;
import model.Empleado;


public class Main {
    
      public static void main(String[] args) {
          
    Direccion dir1 = new Direccion(
            "El Molino 123",
            "Llanquihue");
          
          
    Direccion dir2 = new Direccion(
            "Antiquina 456",
            "Puerto Varas");

    Direccion dir3 = new Direccion(
            "Avenida Buzeta 789",
            "Frutillar");
          
        Empleado emp1 = new Empleado(
        "Rodrigo Araneda",
        "11.111.111-1",
        dir1,
        "Jefe de mantencion");
          
        Empleado emp2 = new Empleado(
        "Paz Rodriguez",
        "22.222.222-2",
        dir2,
        "Encargada Finanzas");
       
              
        Empleado emp3 = new Empleado(
        "Shelby Iturra",
        "33.333.333-3",
        dir3,
        "Guia Turistico");
              
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);

    }
      
    
}
