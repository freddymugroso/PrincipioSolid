package solid.isp;


interface ILaborable {
    void trabajar();
}

interface IDescansable {
   
    void tomarDescanso();
}

interface IPagable {
   
    void recibirPago(double montoPago);
}

interface IGestionable {
  
    void gestionarEquipo(int cantidadEmpleados);
}
