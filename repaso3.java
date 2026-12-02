public class repaso3 {
    public static void main(String[] args) {
        String tipo_carro = "Honda Civic";
        int precio_base = 600000;
        double descuento;

        // Blazer-Trail     = 8%
        // Cavalier         = 5%
        // Chevy            = 6%
        // Opel-Astra       = 9%
        // Cualquier Otro   = 4%

        if (tipo_carro.equals("Blazer-Trail")) {
            descuento = 0.08;
        } else if (tipo_carro.equals("Cavalier")) {
            descuento = 0.05;
        } else if (tipo_carro.equals("Chevy")) {
            descuento = 0.06;
        } else if (tipo_carro.equals("Opel-Astra")) {
            descuento = 0.09;
        } else {
            descuento = 0.04;
        }
        
        double total_descuento = precio_base * descuento;
        double precio_final = precio_base - total_descuento;

        System.out.println(precio_final);
    }
}

