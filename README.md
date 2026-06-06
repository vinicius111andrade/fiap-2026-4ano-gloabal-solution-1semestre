# Space Connect

Marketplace mobile para experiencias de turismo espacial, desenvolvido como prototipo funcional Android nativo em Kotlin para a Global Solution FIAP 2026.

<img width="1080" height="2424" alt="Screenshot_1780783610" src="https://github.com/user-attachments/assets/fe2d38ee-065b-417c-96aa-84cf7bdfd75c" />


## Fonte De Verdade Do Projeto

Este documento e a referencia principal do projeto. Ele define a proposta, o escopo do MVP, a arquitetura, as funcionalidades implementadas, os criterios de entrega e as instrucoes de execucao.

## Contexto

O turismo espacial ja deixou de ser ficcao cientifica. Empresas como Blue Origin, Virgin Galactic e SpaceX abriram caminho para experiencias suborbitais, orbitais e, futuramente, sobrevoos lunares e estadias comerciais em estacoes espaciais.

Apesar disso, o mercado ainda e opaco para o usuario final. Nao existe uma plataforma simples e centralizada para comparar experiencias, entender precos, verificar disponibilidade, consultar requisitos, acompanhar etapas de preparacao e simular uma reserva.

Hoje, esse processo costuma depender de contato direto com cada operadora, negociacoes privadas, intermediarios especializados e pouca padronizacao de informacoes.

## Problema

O turismo espacial sofre com falta de infraestrutura digital de descoberta, comparacao e reserva.

Principais dores:

- Clientes nao conseguem comparar facilmente pacotes, precos, duracao, requisitos e beneficios.
- Operadoras menores tem dificuldade para alcancar clientes qualificados sem depender de intermediarios caros.
- O processo de reserva e acompanhamento ainda nao possui uma jornada digital padronizada.
- Informacoes essenciais, como treinamento, seguro, exames medicos e status da preparacao, ficam fragmentadas.

## Solucao

O Space Connect e um app Android que centraliza experiencias de turismo espacial em um marketplace.

No prototipo, o usuario podera:

- Explorar pacotes de turismo espacial.
- Filtrar experiencias por tipo, preco e duracao.
- Ver detalhes de cada pacote.
- Comparar beneficios, requisitos e disponibilidade.
- Favoritar experiencias.
- Simular uma reserva.
- Acompanhar o status da jornada pre-voo.

Para as operadoras, o app tambem tera uma area simples para simular o cadastro de novas experiencias espaciais.

A proposta e criar uma infraestrutura inicial para um mercado emergente, assim como marketplaces transformaram hospedagem, transporte e viagens comerciais.

## Pitch

Assim como plataformas digitais tornaram transporte, hospedagem e viagens mais acessiveis, o Space Connect organiza o acesso ao turismo espacial.

O objetivo nao e tornar uma viagem espacial barata imediatamente, mas democratizar o acesso a informacao, comparacao e planejamento, criando uma base digital para quando esse mercado escalar.

## Publico-Alvo

- Clientes de alta renda interessados em turismo espacial.
- Empresas e executivos interessados em experiencias de fronteira tecnologica.
- Operadoras de turismo espacial.
- Agencias especializadas em viagens premium.
- Instituicoes de pesquisa, educacao e divulgacao cientifica.

## Status Do Projeto

O prototipo Android esta implementado e funcional.

Validacoes ja realizadas:

- Build debug executado com `./gradlew assembleDebug`.
- APK debug gerado em `app/build/outputs/apk/debug/app-debug.apk`.
- Instalacao e abertura validadas em emulador Android.
- Ajuste de edge-to-edge aplicado com `safeDrawingPadding()` para evitar sobreposicao com camera, notch, status bar e barra de navegacao.

## Escopo Do MVP

O MVP sera um aplicativo Android nativo, funcional, com dados mockados localmente. O foco e demonstrar a experiencia principal do produto sem depender de backend real.

### Dentro Do Escopo

- Aplicativo Android em Kotlin.
- Interface em Jetpack Compose.
- Navegacao entre telas.
- Catalogo de experiencias espaciais.
- Filtros e busca.
- Tela de detalhes do pacote.
- Fluxo de reserva simulada.
- Area de perfil do usuario.
- Listagem de reservas realizadas.
- Cadastro simulado de pacote por operadora.
- Favoritos.
- Avaliacoes simuladas.
- Animacoes e microinteracoes para reforcar a proposta futurista.
- README com instrucoes de execucao.

### Fora Do Escopo Do MVP

- Pagamento real.
- Login real com autenticacao.
- Backend em producao.
- Integracao real com operadoras.
- Disponibilidade real de assentos.
- Contratos juridicos.
- Analise medica real.
- Emissao real de seguros.

Esses itens ficam como evolucao futura.

## Funcionalidades

### Home

Tela inicial com destaque para experiencias espaciais disponiveis.

Conteudos implementados:

- Banner principal com chamada para explorar experiencias.
- Secao de experiencias em destaque.
- Atalhos para favoritos, reservas e perfil.
- Animacao visual com tema espacial.

### Catalogo De Experiencias

Lista de pacotes cadastrados na plataforma.

Cada card deve exibir:

- Nome da experiencia.
- Operadora.
- Tipo de experiencia.
- Preco estimado.
- Duracao.
- Avaliacao.
- Indicador de disponibilidade.

Filtros implementados:

- Tipo de experiencia.
- Faixa de preco.
- Busca por experiencia, operadora ou tipo.

Tipos de experiencia:

- Voo suborbital.
- Voo orbital.
- Estadia em estacao espacial.
- Sobrevoo lunar.
- Treinamento astronauta.

### Detalhes Da Experiencia

Tela com informacoes completas do pacote.

Dados exibidos:

- Nome.
- Operadora.
- Descricao.
- Preco estimado.
- Duracao.
- Altitude ou orbita prevista.
- Datas disponiveis.
- O que esta incluso.
- Requisitos fisicos e documentais.
- Etapas da preparacao.
- Botao para iniciar reserva.

### Reserva Simulada

Fluxo guiado para simular a contratacao da experiencia.

Etapas:

- Selecionar data disponivel.
- Preencher dados basicos do passageiro.
- Confirmar solicitacao.

Ao final, o app gera uma reserva com status inicial.

Status possiveis:

- Solicitacao recebida.
- Analise medica pendente.
- Treinamento aguardando agendamento.
- Documentacao em revisao.
- Viagem confirmada.

### Perfil E Reservas

Area do usuario para acompanhar sua jornada.

Funcionalidades:

- Dados basicos do usuario.
- Reservas realizadas.
- Status atual de cada reserva.
- Experiencias favoritadas.

### Area Da Operadora

Tela simples para simular o cadastro de uma experiencia espacial.

Campos:

- Nome do pacote.
- Nome da operadora.
- Tipo de experiencia.
- Descricao.
- Preco.
- Duracao.

Essa funcionalidade demonstra que a plataforma atende os dois lados do marketplace: cliente e fornecedor.

## Experiencia Visual E Animacoes

O Space Connect deve ter uma experiencia visual sofisticada, moderna e alinhada com o tema espacial, sem comprometer usabilidade.

O objetivo das animacoes e chamar atencao no pitch, reforcar a narrativa do produto e demonstrar dominio tecnico do Jetpack Compose.

### Principios De UI

- Visual futurista, mas limpo.
- Hierarquia clara de informacao.
- Cards objetivos para comparacao rapida.
- Uso de contraste para destacar preco, disponibilidade e status.
- Interacoes fluidas e responsivas.
- Nada de animacoes gratuitas que atrapalhem leitura ou navegacao.

### Animacoes Implementadas

- Fundo sutil com estrelas em movimento usando Canvas ou componentes Compose.
- Card principal com efeito de entrada em fade e slide.
- Transicoes animadas entre telas com Navigation Compose.
- Filtros com AnimatedVisibility.
- Mudanca de status da reserva com animacao de progresso.
- Confirmacao de reserva com animacao de sucesso.
- Motion sutil em imagens ou icones de foguete/satelite.
- Edge-to-edge com area segura via `safeDrawingPadding()`.

### Recursos Do Compose Usados

- `AnimatedVisibility`
- `AnimatedContent`
- `animate*AsState`
- `rememberInfiniteTransition`
- `LazyColumn` e `LazyRow`
- `Canvas` para elementos espaciais simples
- `MaterialTheme` com Material Design 3
- `Navigation Compose`
- `safeDrawingPadding`

### Momentos De Impacto Para O Pitch

- Tela inicial com atmosfera espacial animada.
- Abertura do detalhe da experiencia com transicao visual marcante.
- Fluxo de reserva com progressao clara.
- Tela final de confirmacao com status da jornada.
- Area de reservas mostrando que o usuario acompanha todo o processo, nao apenas compra um pacote.

## Arquitetura

O app seguira arquitetura MVVM com separacao clara entre UI, estado, dominio e dados.

```text
app/
  src/main/java/.../spaceconnect/
    MainActivity.kt
    SpaceConnectState.kt
    SpaceConnectViewModel.kt
    core/
      navigation/
      theme/
      components/
    data/
      mock/
      repository/
    domain/
      model/
    feature/
      home/
      catalog/
      detail/
      booking/
      profile/
      operator/
```

### Camadas

#### UI

Responsavel por telas e componentes Compose.

Exemplos:

- `HomeScreen`
- `CatalogScreen`
- `ExperienceDetailScreen`
- `BookingScreen`
- `ProfileScreen`
- `OperatorCreateExperienceScreen`

#### ViewModel

Responsavel por expor estado para a UI e processar eventos da tela.

No MVP, foi adotado um `SpaceConnectViewModel` compartilhado para manter o estado global em memoria e simplificar o fluxo de demonstracao.

Responsabilidades:

- Manter lista de experiencias.
- Manter reservas criadas.
- Manter favoritos.
- Aplicar filtros e busca.
- Criar reserva simulada.
- Criar experiencia simulada pela operadora.

#### Domain

Responsavel pelos modelos principais do app.

Modelos:

- `SpaceExperience`
- `ExperienceType`
- `Booking`
- `BookingStatus`
- `UserProfile`

#### Data

Responsavel por fornecer dados ao app.

No MVP, os dados podem ser mockados localmente. A interface de repositorio deve preparar o app para uma futura troca por API real ou banco local.

Implementacao:

- `SpaceRepository`
- `MockExperienceDataSource`

## Fluxo De Navegacao

```text
Home
  -> Catalog
    -> Experience Detail
      -> Booking
        -> Booking Confirmation
  -> Profile
    -> Experience Detail
  -> Operator Area
    -> Experience Detail
```

## Modelos De Dados

### SpaceExperience

```kotlin
data class SpaceExperience(
    val id: String,
    val title: String,
    val operatorName: String,
    val type: ExperienceType,
    val description: String,
    val price: Double,
    val durationDays: Int,
    val altitudeKm: Int?,
    val includedItems: List<String>,
    val requirements: List<String>,
    val availableDates: List<String>,
    val rating: Double,
    val isFeatured: Boolean,
    val accentColor: Long
)
```

### ExperienceType

```kotlin
enum class ExperienceType {
    SUBORBITAL,
    ORBITAL,
    SPACE_STATION,
    LUNAR_FLYBY,
    ASTRONAUT_TRAINING
}
```

### Booking

```kotlin
data class Booking(
    val id: String,
    val experienceId: String,
    val passengerName: String,
    val selectedDate: String,
    val status: BookingStatus,
    val createdAt: String
)
```

### BookingStatus

```kotlin
enum class BookingStatus {
    REQUEST_RECEIVED,
    MEDICAL_ANALYSIS_PENDING,
    TRAINING_PENDING,
    DOCUMENTATION_REVIEW,
    TRIP_CONFIRMED
}
```

## Stack Tecnica

- Kotlin
- Android nativo
- Jetpack Compose
- Material Design 3
- Navigation Compose
- ViewModel
- StateFlow
- Coroutines
- Dados mockados locais
- Gradle

Implementado no prototipo:

- `MainActivity` com Compose puro.
- `SpaceConnectViewModel` com estado compartilhado em `StateFlow`.
- `SpaceRepository` em memoria com dados mockados.
- Navegacao com `Navigation Compose`.
- Tema escuro futurista com Material Design 3.
- Fundo espacial animado com `Canvas` e `rememberInfiniteTransition`.
- Animacoes com `AnimatedVisibility`, `AnimatedContent`, `animateFloatAsState` e transicoes de tela.

Possiveis extensoes:

- Room para persistencia local.
- Hilt para injecao de dependencias.
- Coil para carregamento de imagens.
- Lottie para animacoes pontuais, se fizer sentido.

## Dados Mockados

O MVP deve conter pelo menos 8 experiencias cadastradas para demonstrar comparacao e filtros.

Exemplos:

- Blue Horizon Suborbital
- Virgin Galactic Edge Experience
- Orbital Week Expedition
- ISS Commercial Stay
- Lunar Flyby Preview
- Astronaut Training Camp
- Zero-G Premium Experience
- Research Companion Orbit

Cada experiencia deve ter preco, tipo, duracao, requisitos, inclusos, avaliacao e disponibilidade.

## Criterios De Aceite

O prototipo e considerado funcional porque permite:

- Abrir o app e visualizar a Home.
- Navegar para o catalogo.
- Filtrar experiencias.
- Abrir detalhes de uma experiencia.
- Iniciar e concluir uma reserva simulada.
- Ver a reserva criada na area do usuario.
- Favoritar uma experiencia.
- Simular cadastro de nova experiencia por uma operadora.
- Executar o app a partir das instrucoes do README.

## Relevancia Para O Desafio

O Space Connect atende ao enunciado porque:

- Atua diretamente no ecossistema espacial.
- Explora um novo modelo de negocio da economia espacial.
- Resolve um problema real de transparencia e acesso a informacao.
- Propoe uma solucao tecnologica pratica.
- Entrega um prototipo funcional.
- Pode evoluir para integracoes com dados, pagamentos, seguros, treinamento e operadoras reais.

## Impacto Esperado

Impactos para consumidores:

- Mais transparencia.
- Comparacao simples.
- Melhor entendimento dos requisitos.
- Jornada de reserva mais clara.

Impactos para operadoras:

- Novo canal de aquisicao.
- Maior visibilidade.
- Padronizacao de oferta.
- Reducao de dependencia de intermediarios.

Impactos para o mercado:

- Criacao de uma camada digital para turismo espacial.
- Apoio ao crescimento da economia espacial.
- Base para futuros servicos complementares, como seguros, treinamento, financiamento e avaliacao medica.

## Roadmap Futuro

- Backend real.
- Login e autenticacao.
- Pagamento real.
- Integracao com operadoras.
- Disponibilidade em tempo real.
- Assinatura digital de contratos.
- Verificacao medica digital.
- Seguro integrado.
- Recomendacoes com inteligencia artificial.
- Simulacao 3D da trajetoria da viagem.
- Mapa orbital ou visualizacao interativa.
- Painel administrativo web para operadoras.
- Suporte multilingue.

## Como Executar

Pre-requisitos:

- Android Studio ou Android SDK instalado.
- JDK 17.
- Emulador Android ou dispositivo fisico com modo desenvolvedor ativo.

Observacao: o arquivo `local.properties` e gerado localmente para apontar o caminho do Android SDK. Ele esta no `.gitignore` e nao deve ser enviado para o GitHub.

Build via terminal:

```bash
git clone <url-do-repositorio>
cd <nome-do-repositorio>
./gradlew assembleDebug
```

Instalar em um dispositivo conectado:

```bash
./gradlew installDebug
```

O APK debug tambem fica disponivel em:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Tambem e possivel abrir o projeto no Android Studio e executar o modulo `app` no emulador ou dispositivo fisico.

## Entregaveis

- Codigo-fonte do aplicativo Android.
- README com descricao, arquitetura, tecnologias e instrucoes.
- Prototipo funcional.
- Repositorio GitHub publico ou privado compartilhado com o tutor.
- Video-pitch apresentando problema, solucao, demonstracao e impacto.

## Integrantes

- Ana Julia de Oliveira Claudino - RM 97771
- Giulianna Conceicao Variano - RM 552472
- Henrique Franco da Paz - RM 95705
- Rodrigo Jose Galvao Calado - RM 98270
- Vinicius de Melo Andrade - RM 550959

## Licenca

Projeto academico desenvolvido para a FIAP Global Solution 2026.
