    package clinicaveteninaria;
    import clinicaveteninaria.*;

    public class Main{
        public static void Main(String[]args){

            //polimorfismo

            animal animal1 = new cachorro(
                Nome: "Bolinho",
                Especie: "Mamifero",
                Idade: 3,
                Pelagem: " curto e liso",
                Pata: 4,
            );

            animal animal2 = new papagaio(
                Nome: "Pirata",
                Especie: "ave",
                Idade: 7,
                bico: "medio e afinado",
                pena: "saudavel",
                asa: "saudavel",
            );
            animal animal3 = new peixe(
                Nome: "Nemo",
                Especie: "Tilapia",
                Idade: 1,
                escama: "ctonoid",
                cor: "Azul",
                habitat: "Agua doce",
                tamanho: 20,
            );
            animal[]acervo = {animal1, animal2, animal3};
            for(animal animal:acervo){
                animal.exibirInformacoes();
                System.out.println("-----------")
            }
        }
    }