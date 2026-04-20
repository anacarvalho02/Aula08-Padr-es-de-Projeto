
public class Main {

    public static void main(String[] args) {

        Notebook gamer = Notebook.builder()
                .comProcessador("Intel Core i9-13900H")
                .comMemoriaRamGb(32)
                .comArmazenamento("SSD NVMe 1TB")
                .comPlacaVideo("NVIDIA RTX 4070 8GB")
                .comSistemaOperacional("Windows 11 Pro")
                .build();

        System.out.println("Gamer    -> " + gamer);

        Notebook escritorio = Notebook.builder()
                .comProcessador("AMD Ryzen 5 7530U")
                .comMemoriaRamGb(16)
                .comArmazenamento("SSD SATA 512GB")
                .comSistemaOperacional("Ubuntu 24.04 LTS")
                .build();

        System.out.println("Escritorio -> " + escritorio);

        try {
            Notebook invalido = Notebook.builder()
                    .comProcessador("Intel Core i3-1215U")
                    .comMemoriaRamGb(6)
                    .comArmazenamento("HDD 1TB")
                    .comSistemaOperacional("Windows 11 Home")
                    .build();
            System.out.println("Inválido -> " + invalido);
        } catch (IllegalStateException e) {
            System.out.println("Falha esperada: " + e.getMessage());
        }


    }
}
