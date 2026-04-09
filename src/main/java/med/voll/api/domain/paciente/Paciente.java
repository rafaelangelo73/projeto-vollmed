package med.voll.api.domain.paciente;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.api.domain.endereco.Endereco;

@Table(name = "pacientes")
@Entity(name = "Paciente")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Paciente {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String cpf;

    private String telefone;

    @Embedded
    private Endereco endereco;

    private Boolean ativo;

    public Paciente(DadosCadastroPacientes dadospacientes) {
        this.ativo = true;
        this.nome = dadospacientes.nome();
        this.email = dadospacientes.email();
        this.telefone = dadospacientes.telefone();
        this.cpf = dadospacientes.cpf();
        this.endereco = new Endereco(dadospacientes.endereco());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }



    public void atualizarInformacoes(@Valid DadosAtualizacaoPacientes dadospacientes) {
        if(dadospacientes.nome() != null) {
            this.nome = dadospacientes.nome();
        }
        if(dadospacientes.telefone() != null) {
            this.telefone = dadospacientes.telefone();
        }
        if(dadospacientes.endereco() != null) {
            this.endereco.atualizarInformacoes(dadospacientes.endereco());
        }

    }

    public void excluir() {
        this.ativo = false;
    }
}

