# 📍 Projeto ViaCEP - Consulta de Endereços

## 📋 Descrição

Este projeto foi desenvolvido durante o curso de Formação Java da Alura. É uma aplicação Java que permite consultar endereços através da API pública do ViaCEP, fornecendo uma interface de linha de comando para buscar informações de endereços por CEP e gerar arquivos JSON com os dados obtidos.

O projeto demonstra conceitos fundamentais de Java como HTTP Client, processamento JSON, tratamento de exceções, manipulação de arquivos e uso de Records (recurso do Java 14+).

## 🚀 Funcionalidades

- **Consulta de CEP**: Busca informações de endereço através da API ViaCEP
- **Interface de Usuário**: Menu interativo via linha de comando
- **Geração de Arquivos**: Cria arquivos JSON com os dados dos endereços consultados
- **Tratamento de Erros**: Gerenciamento robusto de exceções e validações
- **Múltiplas Opções de Execução**: Duas versões principais do programa
- **Validação de Dados**: Verifica se o CEP informado é válido
- **Formatação JSON**: Gera arquivos com formatação legível e organizada

## 🏗️ Estrutura do Projeto

```
ViaCEP/
├── src/
│   ├── ConsultaCep.java      # Classe responsável pela consulta à API
│   ├── Endereco.java         # Record que representa um endereço
│   ├── GeradorDeArquivo.java # Classe para gerar arquivos JSON
│   ├── Principal.java        # Versão principal do programa
│   └── Principal2.java       # Versão alternativa com lista de endereços
├── ViaCEP.iml                # Arquivo de configuração do IntelliJ IDEA
└── README.md                 # Documentação completa do projeto
```

## 📚 Classes e Responsabilidades

### `Endereco.java`
- **Record** que representa um endereço com os campos:
  - `cep`: Código postal (formato: 00000-000)
  - `logradouro`: Nome da rua/avenida
  - `complemento`: Informações adicionais do endereço
  - `bairro`: Nome do bairro
  - `localidade`: Nome da cidade
  - `uf`: Sigla do estado (2 caracteres)

### `ConsultaCep.java`
- Classe responsável por fazer requisições HTTP para a API ViaCEP
- Utiliza `HttpClient` (Java 11+) para comunicação com a API
- Converte a resposta JSON em objeto `Endereco` usando Gson
- Trata exceções e retorna mensagens de erro amigáveis
- URL da API: `https://viacep.com.br/ws/{cep}/json`

### `GeradorDeArquivo.java`
- Gera arquivos JSON com formatação legível e organizada
- Nomeia os arquivos usando o CEP consultado (ex: `01001-000.json`)
- Utiliza `GsonBuilder` para formatação "pretty printing"
- Implementa tratamento de exceções para operações de arquivo

### `Principal.java`
- Versão principal do programa com interface simples e intuitiva
- Consulta um CEP por vez
- Gera arquivo JSON individual para cada consulta
- Trata erros de forma elegante com mensagens informativas

### `Principal2.java`
- Versão alternativa que permite múltiplas consultas em uma sessão
- Armazena endereços em uma lista para processamento em lote
- Gera arquivo de texto com todos os endereços consultados
- Ideal para consultas de múltiplos CEPs

## 🛠️ Tecnologias Utilizadas

- **Java 11+**: Linguagem principal do projeto (utiliza HttpClient moderno)
- **HTTP Client**: Para comunicação com APIs REST (Java 11+)
- **Gson**: Biblioteca para serialização/deserialização JSON
- **Scanner**: Para entrada de dados via console
- **FileWriter**: Para criação e escrita de arquivos
- **Records**: Estruturas de dados imutáveis (Java 14+)
- **Collections**: Uso de Listas e ArrayLists para armazenamento

## 📥 Como Executar

### Pré-requisitos
- Java 11 ou superior instalado
- Dependência Gson adicionada ao projeto
- Conexão com internet para consultas à API

### Execução
1. **Compile o projeto**: `javac -cp .:gson-2.8.9.jar src/*.java`
2. **Execute a versão principal**: `java -cp .:gson-2.8.9.jar:src Principal`
3. **Ou execute a versão alternativa**: `java -cp .:gson-2.8.9.jar:src Principal2`

### Exemplo de Execução
```bash
# Compilar
javac -cp .:gson-2.8.9.jar src/*.java

# Executar versão principal
java -cp .:gson-2.8.9.jar:src Principal

# Executar versão alternativa
java -cp .:gson-2.8.9.jar:src Principal2
```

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

### Manual (Recomendado para este projeto)
1. Baixe o arquivo JAR do Gson: [gson-2.10.1.jar](https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar)
2. Coloque o arquivo na raiz do projeto
3. Use o comando de compilação com classpath incluindo o JAR

## 📖 Como Usar

1. **Execute o programa** usando um dos comandos de execução
2. **Digite um CEP** (apenas números ou com hífen, ex: 01001000 ou 01001-000)
3. **Visualize as informações** do endereço no console
4. **Arquivo JSON** será gerado automaticamente com o nome do CEP
5. **Verifique a pasta** do projeto para encontrar o arquivo gerado

### Formato de CEP Aceito
- **Apenas números**: 01001000
- **Com hífen**: 01001-000
- **Com espaços**: 01001 000 (será tratado automaticamente)

## 🎯 Aprendizados do Curso

Este projeto demonstra conceitos importantes de Java:
- **HTTP Client**: Comunicação com APIs REST usando HttpClient moderno
- **JSON Processing**: Manipulação de dados JSON com biblioteca Gson
- **Exception Handling**: Tratamento robusto de exceções e validações
- **File I/O**: Leitura e escrita de arquivos com FileWriter
- **Records**: Estruturas de dados imutáveis (Java 14+)
- **Collections**: Uso de Listas e ArrayLists para armazenamento
- **Scanner**: Entrada de dados via console com validação
- **String Manipulation**: Formatação e tratamento de strings
- **API Integration**: Integração com APIs externas
- **Error Messages**: Criação de mensagens de erro amigáveis

## 🚧 Problemas Identificados

### Erros de Compilação Atuais
- **Dependência Gson não configurada**: Imports não resolvidos
- **Classpath incorreto**: Falta configuração adequada para execução
- **Versão do Java**: Necessário Java 11+ para HttpClient

### Problemas de Design Identificados
- **Duplicação de código**: Entre `Principal.java` e `Principal2.java`
- **Mistura de responsabilidades**: Algumas classes fazem muitas coisas
- **Falta de validação**: Entrada do usuário não é validada adequadamente
- **Tratamento de recursos**: FileWriter não usa try-with-resources
- **Hardcoded values**: URLs e mensagens hardcoded nas classes

### Problemas de Arquitetura
- **Acoplamento alto**: Classes muito dependentes umas das outras
- **Falta de interfaces**: Não há abstração para diferentes tipos de consulta
- **Ausência de testes**: Projeto não possui testes unitários
- **Configuração**: Valores de configuração espalhados pelo código

## 🔮 Melhorias Futuras

### 1. **Refatoração e Arquitetura**
- **Padrão MVC**: Separar Model, View e Controller
- **Interface de Consulta**: Criar interface para diferentes tipos de consulta
- **Injeção de Dependência**: Implementar DI para melhor testabilidade
- **Testes Unitários**: Adicionar JUnit e testes de integração
- **Padrão Strategy**: Para diferentes formatos de saída
- **Factory Pattern**: Para criação de diferentes tipos de consulta

### 2. **Funcionalidades**
- **Validação de CEP**: Verificar formato e validade antes da requisição
- **Histórico de Consultas**: Persistir consultas em banco de dados (H2/SQLite)
- **Cache Local**: Armazenar consultas recentes para evitar requisições repetidas
- **Múltiplos Formatos**: Suporte para XML, CSV, TXT além de JSON
- **Interface Web**: Criar interface gráfica com Swing ou JavaFX
- **API REST**: Expor funcionalidades como serviço web (Spring Boot)
- **Consulta em Lote**: Processar múltiplos CEPs de uma vez
- **Exportação**: Suporte para diferentes formatos de saída

### 3. **Experiência do Usuário**
- **Interface Gráfica**: Substituir console por GUI moderna e intuitiva
- **Barra de Progresso**: Para consultas em lote e operações longas
- **Filtros e Busca**: Buscar por cidade, bairro, UF, etc.
- **Histórico Visual**: Mostrar consultas anteriores de forma organizada
- **Temas**: Suporte para modo claro/escuro
- **Atalhos de Teclado**: Para operações frequentes

### 4. **Robustez e Segurança**
- **Rate Limiting**: Limitar número de requisições por minuto
- **Logging**: Sistema de logs estruturado (SLF4J + Logback)
- **Configuração Externa**: Arquivo de configuração (properties/YAML)
- **Tratamento de Erros**: Mensagens de erro mais específicas e úteis
- **Validação Robusta**: Verificar formato, validade e existência dos CEPs
- **Retry Logic**: Tentar novamente em caso de falha temporária
- **Timeout Configurável**: Para requisições HTTP

### 5. **Performance e Escalabilidade**
- **Async/Await**: Consultas assíncronas para múltiplos CEPs
- **Connection Pooling**: Reutilizar conexões HTTP
- **Batch Processing**: Processar múltiplos CEPs de uma vez
- **Métricas**: Monitoramento de performance e uso
- **Profiling**: Identificar gargalos de performance
- **Memory Management**: Otimizar uso de memória para grandes volumes

### 6. **Integração e Extensibilidade**
- **Plugins**: Sistema de plugins para diferentes APIs de CEP
- **Webhooks**: Notificações quando novos endereços são consultados
- **API Keys**: Suporte para APIs que requerem autenticação
- **Múltiplas Fontes**: Integração com outras APIs de CEP
- **Microservices**: Dividir em serviços menores e independentes
- **Docker**: Containerização para fácil deploy

### 7. **Monitoramento e Observabilidade**
- **Health Checks**: Verificar saúde da aplicação
- **Métricas**: Prometheus + Grafana para monitoramento
- **Tracing**: Distributed tracing para requisições
- **Alertas**: Notificações para problemas detectados
- **Dashboard**: Interface para visualizar estatísticas

## 📝 Exemplo de Uso

### Execução Básica
```
Digite um número de CEP para consulta:
01001000

Endereço encontrado:
Endereco[cep=01001-000, logradouro=Praça da Sé, complemento=lado ímpar, bairro=Sé, localidade=São Paulo, uf=SP]

Arquivo 01001-000.json criado com sucesso!
```

### Arquivo JSON Gerado
```json
{
  "cep": "01001-000",
  "logradouro": "Praça da Sé",
  "complemento": "lado ímpar",
  "bairro": "Sé",
  "localidade": "São Paulo",
  "uf": "SP"
}
```

## 🚀 Roadmap de Desenvolvimento

### Fase 1: Correções e Estabilização
- [ ] Resolver dependências do Gson
- [ ] Implementar try-with-resources
- [ ] Adicionar validação básica de CEP
- [ ] Criar testes unitários básicos

### Fase 2: Melhorias de Arquitetura
- [ ] Refatorar para padrão MVC
- [ ] Implementar interfaces e abstrações
- [ ] Adicionar sistema de configuração
- [ ] Implementar logging estruturado

### Fase 3: Novas Funcionalidades
- [ ] Interface gráfica com Swing/JavaFX
- [ ] Sistema de cache local
- [ ] Consultas em lote
- [ ] Múltiplos formatos de saída

### Fase 4: Escalabilidade e Produção
- [ ] Containerização com Docker
- [ ] API REST com Spring Boot
- [ ] Banco de dados para histórico
- [ ] Monitoramento e métricas

## 🤝 Contribuição

Este é um projeto educacional desenvolvido durante o curso da Alura. Contribuições são bem-vindas para fins de aprendizado e melhoria do código.

### Como Contribuir
1. **Fork** o projeto
2. **Crie** uma branch para sua feature
3. **Implemente** as melhorias
4. **Teste** suas mudanças
5. **Submeta** um Pull Request

### Áreas para Contribuição
- **Correção de bugs** identificados
- **Implementação** de melhorias do roadmap
- **Documentação** e exemplos
- **Testes** unitários e de integração
- **Refatoração** de código existente

## 📄 Licença

Este projeto é de uso educacional, desenvolvido durante o curso de Formação Java da Alura.

## 👨‍💻 Autor

Desenvolvido durante o curso de **Formação Java** da **Alura**.

## 🙏 Agradecimentos

- **Alura** pela excelente formação em Java
- **ViaCEP** pela API pública gratuita
- **Google** pela biblioteca Gson
- **Comunidade Java** pelo conhecimento compartilhado

---

*Projeto desenvolvido com 💚 e ☕ durante o aprendizado de Java*

*Última atualização: Dezembro 2024*
