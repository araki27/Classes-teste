public class Controlador {

    public static final int novaPartida = 1;
    public static final int carregarPartida = 2;
    public static final int consultarRanking = 3;
    public static final int sair = 4;

    private Partida partidaAtual;
    private String erro;

    public Partida getPartidaAtual() {
        return partidaAtual;
    }

    public String getErro() {
        return erro; //vai ser conforme o que rolar no momento, serve pra mostrar o que deu errado pro jogador
    }

    public boolean menuInicial(int escolha, String nome, int classe) { //funcionamento dele, notar que em exibiçãole é só systemoutprint
        this.erro = null; //como podem dar varios erros durante o jogo, inicia ele em null para limpar se tiver tido outro
        try {
            switch (escolha) {
                case novaPartida:
                    this.partidaAtual = new Partida(nome, classe);
                    return true;
                case carregarPartida:
                    return true;
                case consultarRanking:
                    return true;
                case sair:
                    return true;
                default:
                    throw new JogoException("escolha invalida: " + escolha);
            }
        } catch (JogoException e) { //exceção de erro propria moldada ao jogo
            this.erro = e.getMessage();
            return false;
        } catch (Exception e) { //excecao do java em geral
            this.erro = "erro em menu: " + e.getMessage();
            return false;
        }
    }

    public String atacar() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            return partidaAtual.atacar();
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }

    public String defender() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            return partidaAtual.defender();
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }

    public String usarHabilidade() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            return partidaAtual.usarHabilidade();
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }

    public String usarPocao() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            if (partidaAtual.isAguardandoEncontro()) {
                return partidaAtual.pocaoEntreEncontros();
            } else {
                return partidaAtual.usarPocao();
            }
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }

    public String proximoEncontro() {
        this.erro = null;
        if (partidaAtual == null) {
            this.erro = "Sem partida rolando";
            return null;
        }
        try {
            return partidaAtual.proximoEncontro();
        } catch (JogoException e) {
            this.erro = e.getMessage();
            return null;
        }
    }
} //apresentador em suma