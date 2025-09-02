# 📍 Projeto ViaCEP - Consulta de Endereços

## 📋 Descrição

Este projeto foi desenvolvido durante o curso de Formação Java da Alura. É uma aplicação Java que permite consultar endereços através da API pública do ViaCEP, fornecendo uma interface de linha de comando para buscar informações de endereços por CEP e gerar arquivos JSON com os dados obtidos.

## 🚀 Funcionalidades

- **Consulta de CEP**: Busca informações de endereço através da API ViaCEP
- **Interface de Usuário**: Menu interativo via linha de comando
- **Geração de Arquivos**: Cria arquivos JSON com os dados dos endereços consultados
- **Tratamento de Erros**: Gerenciamento robusto de exceções e validações
- **Múltiplas Opções de Execução**: Duas versões principais do programa

## 🏗️ Estrutura do Projeto

```
ViaCEP/
├── src/
│   ├── ConsultaCep.java      # Classe responsável pela consulta à API
│   ├── Endereco.java         # Record que representa um endereço
│   ├── GeradorDeArquivo.java # Classe para gerar arquivos JSON
│   ├── Principal.java        # Versão principal do programa
│   └── Principal2.java       # Versão alternativa com lista de endereços
└── ViaCEP.iml                # Arquivo de configuração do IntelliJ IDEA
```

## 📚 Classes e Responsabilidades

### `Endereco.java`
- **Record** que representa um endereço com os campos:
  - `cep`: Código postal
  - `logradouro`: Nome da rua/avenida
  - `complemento`: Informações adicionais
  - `bairro`: Nome do bairro
  - `localidade`: Nome da cidade
  - `uf`: Sigla do estado

### `ConsultaCep.java`
- Classe responsável por fazer requisições HTTP para a API ViaCEP
- Utiliza `HttpClient` para comunicação com a API
- Converte a resposta JSON em objeto `Endereco` usando Gson
- Trata exceções e retorna mensagens de erro amigáveis

### `GeradorDeArquivo.java`
- Gera arquivos JSON com formatação legível
- Nomeia os arquivos usando o CEP consultado
- Utiliza `GsonBuilder` para formatação "pretty printing"

### `Principal.java`
- Versão principal do programa com interface simples
- Consulta um CEP por vez
- Gera arquivo JSON individual para cada consulta

### `Principal2.java`
- Versão alternativa que permite múltiplas consultas
- Armazena endereços em uma lista
- Gera arquivo de texto com todos os endereços consultados

## 🛠️ Tecnologias Utilizadas

- **Java 11+**: Linguagem principal do projeto
- **HTTP Client**: Para comunicação com APIs REST
- **Gson**: Biblioteca para serialização/deserialização JSON
- **Scanner**: Para entrada de dados via console
- **FileWriter**: Para criação e escrita de arquivos

## 📥 Como Executar

### Pré-requisitos
- Java 11 ou superior instalado
- Dependência Gson adicionada ao projeto

### Execução
1. Compile o projeto: `javac -cp .:gson-2.8.9.jar src/*.java`
2. Execute a versão principal: `java -cp .:gson-2.8.9.jar:src Principal`
3. Ou execute a versão alternativa: `java -cp .:gson-2.8.9.jar:src Principal2`

## 🔧 Configuração das Dependências

Para resolver os erros de importação do Gson, adicione a dependência ao seu projeto:

### Maven (pom.xml)
```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

### Gradle (build.gradle)
```gradle
implementation 'com.google.code.gson:gson:2.10.1'
```

### Manual
Baixe o arquivo JAR do Gson e adicione ao classpath durante a execução.

## 📖 Como Usar

1. **Executar o programa**
2. **Digite um CEP** (apenas números ou com hífen)
3. **Visualize as informações** do endereço no console
4. **Arquivo JSON** será gerado automaticamente com o nome do CEP

## 🎯 Aprendizados do Curso

Este projeto demonstra conceitos importantes de Java:
- **HTTP Client**: Comunicação com APIs REST
- **JSON Processing**: Manipulação de dados JSON
- **Exception Handling**: Tratamento robusto de erros
- **File I/O**: Leitura e escrita de arquivos
- **Records**: Estruturas de dados imutáveis (Java 14+)
- **Collections**: Uso de Listas e ArrayLists
- **Scanner**: Entrada de dados via console

## 🚧 Problemas Identificados

### Erros de Compilação
- Dependência Gson não configurada
- Imports não resolvidos

### Problemas de Design
- Duplicação de código entre `Principal.java` e `Principal2.java`
- Mistura de responsabilidades em algumas classes
- Falta de validação de entrada do usuário

## 🔮 Melhorias Futuras

### 1. **Refatoração e Arquitetura**
- Implementar padrão MVC para separar responsabilidades
- Criar interface para diferentes tipos de consulta
- Implementar injeção de dependência
- Adicionar testes unitários com JUnit

### 2. **Funcionalidades**
- **Validação de CEP**: Verificar formato antes de fazer requisição
- **Histórico de Consultas**: Persistir consultas em banco de dados
- **Cache**: Armazenar consultas recentes para evitar requisições repetidas
- **Múltiplos Formatos**: Suporte para XML, CSV além de JSON
- **Interface Web**: Criar interface gráfica com Swing ou JavaFX
- **API REST**: Expor funcionalidades como serviço web

### 3. **Experiência do Usuário**
- **Interface Gráfica**: Substituir console por GUI moderna
- **Barra de Progresso**: Para consultas em lote
- **Filtros e Busca**: Buscar por cidade, bairro, etc.
- **Exportação**: Suporte para diferentes formatos de saída

### 4. **Robustez e Segurança**
- **Rate Limiting**: Limitar número de requisições por minuto
- **Logging**: Sistema de logs para auditoria
- **Configuração**: Arquivo de configuração externo
- **Tratamento de Erros**: Mensagens de erro mais específicas
- **Validação**: Verificar formato e validade dos CEPs

### 5. **Performance e Escalabilidade**
- **Async/Await**: Consultas assíncronas para múltiplos CEPs
- **Connection Pooling**: Reutilizar conexões HTTP
- **Batch Processing**: Processar múltiplos CEPs de uma vez
- **Métricas**: Monitoramento de performance

### 6. **Integração e Extensibilidade**
- **Plugins**: Sistema de plugins para diferentes APIs
- **Webhooks**: Notificações quando novos endereços são consultados
- **API Keys**: Suporte para APIs que requerem autenticação
- **Múltiplas Fontes**: Integração com outras APIs de CEP

## 📝 Exemplo de Uso

```
Digite um número de CEP para consulta:
01001000

Endereço encontrado:
Endereco[cep=01001-000, logradouro=Praça da Sé, complemento=lado ímpar, bairro=Sé, localidade=São Paulo, uf=SP]

Arquivo 01001-000.json criado com sucesso!
```

## 🤝 Contribuição

Este é um projeto educacional desenvolvido durante o curso da Alura. Contribuições são bem-vindas para fins de aprendizado e melhoria do código.

## 📄 Licença

Este projeto é de uso educacional, desenvolvido durante o curso de Formação Java da Alura.

## 👨‍💻 Autor

Desenvolvido durante o curso de **Formação Java** da **Alura**.

---

*Projeto desenvolvido com 💚 e ☕ durante o aprendizado de Java*
