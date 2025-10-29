public class Livro {
    public String titulo; // o título do livro.
    private String autor; // o nome do autor do livro, acessível apenas dentro da própria classe Livro.
    protected int paginas; // o número de páginas do livro, acessível por classes do mesmo pacote e subclasses.

        public Livro (String titulo,int paginas){
            this.titulo = titulo;
            this.paginas = paginas;
        }
        public void exibirInfo(){
                System.out.println("Título do livro: " + titulo + "\nQuantidade de páginas: " + paginas);        
        }
        public String getAutor() {
            return autor;
        }
        public void setAutor(String autor) {
            this.autor = autor;
        }
}