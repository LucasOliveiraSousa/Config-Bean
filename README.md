# Config-Bean - Projeto Hospital

## 📋 Descrição

Projeto Spring Boot que demonstra o uso de `@Configuration` e `@Bean` para criar automaticamente objetos completos do domínio hospitalar.

## 🎯 Objetivo

Mostrar como o Spring:
- Cria automaticamente objetos usando `@Bean`
- Injeta dependências entre beans
- Monta um `Paciente` completo com todos os relacionamentos preenchidos

## 📁 Estrutura do Projeto

```
src/main/java/com/hospital/
├── HospitalApplication.java
├── config/
│   └── HospitalConfiguration.java   (Beans do domínio)
├── controller/
│   └── BeanController.java          (Endpoints para testar)
└── domain/
    ├── Paciente.java                (Entidade principal)
    ├── Medico.java
    ├── Endereco.java
    └── Especialidade.java
```

## 🚀 Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.6+

### Passos

1. **Clone o repositório**
   ```bash
   git clone https://github.com/LucasOliveiraSousa/Config-Bean.git
   cd Config-Bean
   ```

2. **Compile e execute**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

3. **Acesse os endpoints**

## 📡 Endpoints Disponíveis

### 1. Obter Paciente Completo (JSON)
```
GET http://localhost:8080/api/beans/paciente
```

**Resposta:**
```json
{
  "nome": "Maria Santos",
  "cpf": "12345678900",
  "endereco": {
    "rua": "Rua das Flores",
    "numero": "123",
    "complemento": "Apto 45",
    "cidade": "São Paulo",
    "estado": "SP",
    "cep": "01234-567"
  },
  "medico": {
    "nome": "Dr. João Silva",
    "crm": "123456",
    "especialidade": {
      "nome": "Cardiologia",
      "descricao": "Especialidade do coração e sistema circulatório"
    }
  }
}
```

### 2. Obter Detalhes Formatados
```
GET http://localhost:8080/api/beans/paciente/detalhes
```

**Resposta:**
```
Paciente: Maria Santos
CPF: 12345678900
Endereço: Rua das Flores, 123, São Paulo - SP
Médico: Dr. João Silva
Especialidade: Cardiologia
```

### 3. Obter Respresentação String
```
GET http://localhost:8080/api/beans/paciente/json
```

## 🔑 Conceitos Importantes

### @Configuration
- Marca uma classe como fonte de definição de beans
- O Spring processa essa classe durante a inicialização

### @Bean
- Define um método que produz um bean
- O retorno do método é registrado como bean no contexto Spring
- O nome padrão é o nome do método

### Injeção de Dependência
```java
@Bean
public Medico medico(Especialidade cardiologia) {
    // O Spring injeta 'cardiologia' automaticamente
    return new Medico("Dr. João Silva", "123456", cardiologia);
}
```

### Padrão Singleton
- Por padrão, cada bean é criado uma única vez
- A mesma instância é reutilizada em toda a aplicação

## 📊 Fluxo de Criação

```
1. Spring inicia
   ↓
2. Encontra @Configuration (HospitalConfiguration)
   ↓
3. Processa métodos @Bean:
   - endereco() → cria Endereco
   - cardiologia() → cria Especialidade
   - medico(Especialidade) → cria Medico (injeta cardiologia)
   - paciente(Endereco, Medico) → cria Paciente (injeta os dois)
   ↓
4. Injeta Paciente em BeanController
   ↓
5. Aplicação pronta para receber requisições
```

## 💡 Pontos-Chave

✅ Spring gerencia automaticamente todas as dependências

✅ O `Paciente` é criado com TODOS os relacionamentos preenchidos

✅ A mesma instância é reutilizada (Singleton)

✅ Código limpo e desacoplado

✅ Fácil de testar e manter

## 🔧 Personalizações

Para modificar os dados do paciente, edite o arquivo:
```
src/main/java/com/hospital/config/HospitalConfiguration.java
```

E altere os valores passados para os construtores dos beans.

## 📚 Referências

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Framework - Bean Configuration](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#beans-java)
- [Spring Dependency Injection](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#beans-dependencies)

## 👨‍💻 Autor

Lucas Oliveira Sousa

## 📄 Licença

Este projeto é de uso educacional.
