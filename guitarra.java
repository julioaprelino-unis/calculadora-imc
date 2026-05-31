public class guitarra {

    String marca;
    String modelo;
    int quantidadeCordas;

    public void tocar() {
        System.out.println("A guitarra está tocando!");
    }

    public static void main(String[] args) {

        guitarra minhaGuitarra = new guitarra();

        minhaGuitarra.marca = "Fender";
        minhaGuitarra.modelo = "Stratocaster";
        minhaGuitarra.quantidadeCordas = 6;

        System.out.println("Marca: " + minhaGuitarra.marca);
        System.out.println("Modelo: " + minhaGuitarra.modelo);
        System.out.println("Cordas: " + minhaGuitarra.quantidadeCordas);

        minhaGuitarra.tocar();
    }
}