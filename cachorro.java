public class cachorro extends animal{
    private String Pelagem;
    private int Pata;


    public cachorro(String Nome,String Especie,int Idade,String Pelagem,int Pata){
        super(Nome, Idade, Especie);
        this.Pelagem = Pelagem;
        this.Pata = Pata;
    }

    @Override
    public void exibirInformacoes(){
        System.out.println("====CACHORRO====");
        System.out.println("Nome:" + Nome);
        System.out.println("Especie:" + Especie);
        System.out.println("Idade:" + Idade);
        System.out.println("Tipo de Pelagem" + Pelagem);
        System.out.println("Quantidade de Pata" + Pata);
    }
}