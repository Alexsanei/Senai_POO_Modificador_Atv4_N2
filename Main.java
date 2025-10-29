public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Livro de Eli", 520);
        Livro livro2 = new Livro("Construtores", 169);

        livro1.exibirInfo();
        livro1.setAutor("Mohamed");
        System.out.println("Autor: " + livro1.getAutor());

        System.out.println();
        
        livro2.setAutor("ALex");
        livro2.exibirInfo();
        System.out.println("Autor: " + livro2.getAutor());
    }
}