    public class papagaio extends animal {
    
        private String Bico;
        private String Pena;
        private String asa;

        public papagaio(String Nome, String Especie, int Idade, String Bico, String Pena, String asa){
            super(Nome, Idade, Especie);
            this.Bico = Bico;
            this.Pena =Pena;
            this.asa =asa;
        }
        public void exibirInformacoes(){
            System.out.println("====Papagaio====");
            System.out.println("Nome:" + Nome);
            System.out.println("Especie:" + Especie);
            System.out.println("Idade:" + Idade);
            System.out.println("Tipo de Pelagem" + Bico);
            System.out.println("Quantidade de Pata" + Pena);
            System.out.println("Asas:" +asa);
        }
    }