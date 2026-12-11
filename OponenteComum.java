public class OponenteComum extends Inimigo {

    public OponenteComum() throws JogoException {
        super("Oponente Comum", 90, 30, 5); //a superclasse (pai/mãe) é Inimigo que é filhote de Personagem. (nome, vidaMax, atqBase, defesaBase), caracteristicas de iniciação
    }

    public OponenteComum( //define como criar o obj
            String nome, //caracteristicas do obj
            int vidaMax,
            int vidaAtual,
            int ataqueBase,
            int defesaBase,
            boolean defendendo
    ) throws JogoException {
        super(nome, vidaMax, vidaAtual, ataqueBase, defesaBase, defendendo); //chama o construtor da mãe para encher os moldes com essas informações
    }

    @Override
    public String getDescricaoClasse() {
        return "Inimigo Medio (Encontro 2)";
    }

    @Override
    public String agirAutomatico(Personagem alvo, int turnoAtual) throws JogoException { //puxa do molde de inimigo
        if (alvo == null) {
            throw new JogoException("O alvo do ataque não pode ser null.");
        }
        if (isDerrotado()) {
            return getNome() + " foi derrotado.";
        }
        if (turnoAtual % 2 == 0) {
            prepararDefesa();
            return getNome() + " espera o proximo golpe,";
        } else {
            int danoBruto = calcularDanoAtaqueBasico(alvo);
            int danoCausado = alvo.receberDano(danoBruto);
            return getNome() + " atacou e causou " + danoCausado + " de dano em " + alvo.getNome();
        }
    }
}