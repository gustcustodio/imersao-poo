
# Projeto – Sistema de Gestão Educacional

Você foi contratado pela EduConnect, uma startup de tecnologia educacional que fornece sistemas para universidades e escolas. O desafio é desenvolver um Sistema de Gestão Educacional (SGE) orientado a objetos, que permita cadastrar alunos, professores, cursos, turmas, notas e relatórios. 

O projeto será dividido em fases, simulando o ciclo real de desenvolvimento. Programe todas as fases utilizando a linguagem Java..

---

# 📌 Fase 1 – Modelagem Inicial (Classes e Objetos)

Criação das entidades básicas do sistema:

* **Aluno**: nome, matrícula, curso
* **Professor**: nome, especialidade, registro
* **Curso**: nome, código, cargaHoraria

✔ Instanciação de objetos
✔ Validações básicas
✔ Preparação da estrutura de armazenamento

---

# 📌 Fase 2 – Estrutura Acadêmica (Associações e Relacionamentos)

Implementação da classe **Turma**, relacionando os elementos principais do sistema.

Elementos da Turma:

* código
* professor
* curso
* lista de alunos

Funcionalidades:

* adicionar/remover alunos
* exibir resumo da turma (professor, curso e quantidade de matriculados)

---

# 📌 Fase 3 – Controle de Avaliações (Encapsulamento)

Criação da entidade **Avaliacao** com segurança reforçada:

* Atributos privados: nota, descricao
* A nota só pode ser atualizada via método `atribuirNota(valor)`
* Validação obrigatória: valor entre **0 e 10**
* Associações entre avaliações e alunos em turmas

---

# 📌 Fase 4 – Diferentes Tipos de Cursos (Herança e Polimorfismo)

Implementação de hierarquia entre cursos:

* **CursoPresencial**

  * possui sala de aula
* **CursoEAD**

  * possui plataforma virtual

Sobrescrita de método:

* `detalharCurso()` apresenta informações personalizadas para cada tipo

---

# 📌 Fase 5 – Autenticação e Perfis (Interfaces e Abstração)

Regras de segurança do sistema:

* Criação da interface **Autenticacao**

  * método obrigatório: `autenticar(login, senha)`
* Implementação em:

  * Aluno
  * Professor
  * Administrador
* Criação da classe abstrata **Usuario** para centralizar atributos comuns

---

# 📌 Fase 6 – Relatórios e Estatísticas (Polimorfismo e Laços)

Cada entidade possui seu próprio relatório:

* Aluno → dados pessoais, curso, avaliações
* Professor → dados, turmas
* Curso → carga horária, modalidade

Implementação de:

* método polimórfico `gerarRelatorio()`
* menu interativo capaz de gerar relatórios em sequência

---

# 📌 Fase 7 – Arquitetura em Camadas (Boa Prática de Projeto)

Organização profissional do projeto em pacotes:

```
model/        (entidades)
service/      (regras de negócio)
repository/   (listas de armazenamento)
ui/           (menus e interação)
```

Classe `Main` integra todas as camadas e executa o sistema.

---

# 📌 Fase Final – Sistema Educacional Consolidado

Funcionalidades completas:

* Cadastro de alunos, professores e cursos
* Criação de turmas
* Associação de alunos e professores
* Registro e consulta de avaliações
* Relatórios gerais
* Validações consistentes de entrada
* Menu interativo completo
* Testes de cenários de sucesso e falha
