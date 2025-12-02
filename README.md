# Implementação do Padrão de Projeto:  Prototype

O Padrão Prototype (Protótipo) é um padrão de projeto criacional que tem como objetivo especificar os tipos de objetos a serem criados usando uma instância prototípica e criar novos objetos copiando este protótipo.

Este padrão é ideal para cenários onde a criação de um objeto é custosa ou complexa, e a cópia de um objeto existente (o protótipo) é mais eficiente. Ele permite a criação de novos objetos sem a necessidade de conhecer a classe concreta do objeto que está sendo copiado.

## Cenário Aplicado: Clonagem de Veículos
Para esta implementação, foi escolhido o cenário de Clonagem de Veículos, onde um objeto complexo (Veiculo) é copiado a partir de um protótipo. A clonagem é implementada para garantir que o objeto referenciado (Motor) seja copiado profundamente (deep copy), enquanto os atributos primitivos e String são copiados superficialmente (shallow copy).

O método clone() da classe Veiculo garante que o novo veículo clonado seja independente do original, especialmente no que diz respeito ao seu Motor.

Os componentes principais do padrão, adaptados ao cenário, são:
- **Protótipo (Veiculo):** A classe que implementa a interface Cloneable e define o método clone(). Ela representa o objeto complexo a ser copiado
- **Componente Referenciado (Motor):** Uma classe que também implementa Cloneable. No método clone() de Veiculo, uma cópia profunda deste componente é garantida para manter a independência entre o original e o clone
- **Cliente:**  O código que solicita a clonagem do objeto protótipo

### Estrutura do Projeto
O projeto foi organizado utilizando a estrutura padrão do Maven.

```
├──pom.xml
└──src/
    ├── main/java/padroescriacao/prototype/
    │   └── Motor.java             
    │   └── Veiculo.java                                                  
    └── test/java/padroescriacao/prototype/
        └── VeiculoTest.java  
```

### Diagrama
![Diagrama Prototype](diagrama_prototype.png)

### Tecnologias Utilizadas
- Java 11: Linguagem de programação principal.
- Maven 3.8+: Ferramenta de automação de build e gerenciamento de dependências.
- JUnit 5: Framework para a escrita e execução de testes unitários