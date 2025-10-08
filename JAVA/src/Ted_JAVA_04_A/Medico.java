package Ted_JAVA_04_A;

// Classe base
public class Medico {
    protected String nome;
    protected String crm;

    public Medico(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CRM: " + crm);
    }

    public void atenderPaciente() {
        System.out.println(nome + " está atendendo um paciente...");
    }
}

// Subclasse 1
class ClinicoGeral extends Medico {
    public ClinicoGeral(String nome, String crm) {
        super(nome, crm);
    }

    public void diagnosticar() {
        System.out.println(nome + " está fazendo um diagnóstico geral.");
    }
}

// Subclasse 2
class Cirurgiao extends Medico {
    public Cirurgiao(String nome, String crm) {
        super(nome, crm);
    }

    public void realizarCirurgia() {
        System.out.println(nome + " está realizando uma cirurgia.");
    }
}
