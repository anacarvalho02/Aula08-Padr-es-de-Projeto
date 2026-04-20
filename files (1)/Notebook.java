
public final class Notebook {

    private final String processador;
    private final int memoriaRamGb;
    private final String armazenamento;
    private final String placaVideo;
    private final String sistemaOperacional;

    private Notebook(Builder builder) {
        this.processador         = builder.processador;
        this.memoriaRamGb        = builder.memoriaRamGb;
        this.armazenamento       = builder.armazenamento;
        this.placaVideo          = builder.placaVideo;
        this.sistemaOperacional  = builder.sistemaOperacional;
    }

    public String getProcessador()        { return processador; }
    public int    getMemoriaRamGb()       { return memoriaRamGb; }
    public String getArmazenamento()      { return armazenamento; }
    public String getPlacaVideo()         { return placaVideo; }
    public String getSistemaOperacional() { return sistemaOperacional; }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "Notebook{" +
                "processador='"        + processador        + '\'' +
                ", memoriaRamGb="      + memoriaRamGb       +
                ", armazenamento='"    + armazenamento      + '\'' +
                ", placaVideo='"       + placaVideo         + '\'' +
                ", sistemaOperacional='" + sistemaOperacional + '\'' +
                '}';
    }

    public static final class Builder {

        private String processador;
        private int    memoriaRamGb;
        private String armazenamento;
        private String placaVideo = "Gráficos integrados";
        private String sistemaOperacional;

        private Builder() {  }

        public Builder comProcessador(String processador) {
            this.processador = processador;
            return this;
        }

        public Builder comMemoriaRamGb(int memoriaRamGb) {
            this.memoriaRamGb = memoriaRamGb;
            return this;
        }

        public Builder comArmazenamento(String armazenamento) {
            this.armazenamento = armazenamento;
            return this;
        }

        public Builder comPlacaVideo(String placaVideo) {
            this.placaVideo = placaVideo;
            return this;
        }

        public Builder comSistemaOperacional(String sistemaOperacional) {
            this.sistemaOperacional = sistemaOperacional;
            return this;
        }


        public Notebook build() {
            validar();
            return new Notebook(this);
        }

        private void validar() {
            if (processador == null || processador.isBlank()) {
                throw new IllegalStateException("Processador é obrigatório.");
            }
            if (memoriaRamGb <= 0) {
                throw new IllegalStateException(
                        "Memória RAM deve ser maior que zero (valor informado: "
                                + memoriaRamGb + ").");
            }

            if ((memoriaRamGb & (memoriaRamGb - 1)) != 0) {
                throw new IllegalStateException(
                        "Memória RAM deve ser potência de 2 (ex.: 4, 8, 16, 32).");
            }
            if (armazenamento == null || armazenamento.isBlank()) {
                throw new IllegalStateException("Armazenamento é obrigatório.");
            }
            if (sistemaOperacional == null || sistemaOperacional.isBlank()) {
                throw new IllegalStateException("Sistema Operacional é obrigatório.");
            }

        }
    }
}
