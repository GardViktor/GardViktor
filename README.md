<img width="100%" src="https://capsule-render.vercel.app/api?type=soft&height=160&color=0:e5289e,100:f05138&text=Edgard%20Victor&fontColor=ffffff&fontSize=52&fontAlignY=42&desc=Backend%20Java%20Developer%20%C2%B7%20Spring%20Boot%20%C2%B7%20AI-powered%20APIs&descAlignY=68&descSize=18" alt="Edgard Victor — Backend Java Developer"/>

<div align="center">

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=flat-square&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/edgardvictorcf)
[![Email](https://img.shields.io/badge/Email-e5289e?style=flat-square&logo=gmail&logoColor=white)](mailto:edgardvictorlol@gmail.com)
[![Discord](https://img.shields.io/badge/Discord-5865F2?style=flat-square&logo=discord&logoColor=white)](https://discord.com/users/1312783706007670844)
![Location](https://img.shields.io/badge/Brazil-Remote%20friendly-f05138?style=flat-square)

</div>

> [!TIP]
> **Open to Backend Java Developer (Junior) roles.** Remote or hybrid, in Brazil or abroad.

## 👋 About me

I build **backend systems with Java and Spring Boot**, and I came to code from the business side:

**Finance** (3 yrs · accounts payable & tax audits) → **IT Support** (multinational · infrastructure, systems, tickets) → **Backend Development**

That path is my edge. I understand the **business rules** a system has to enforce, because I used to apply them by hand, and I understand the **infrastructure** that keeps it running, because I used to support it.

## 🚀 Featured projects

| Project | What it is | Built with |
|---|---|---|
| 🃏 **[op-tcg-ai](https://github.com/GardViktor/op-tcg-ai)** | API that imports One Piece TCG cards from a public API, stores them and uses **Google Gemini** to analyze the card database. | Java 26 · Spring Boot 4 · WebClient · JPA · Flyway · OpenAPI |
| 📚 **[parafrase-me](https://github.com/GardViktor/parafrase-me)** | Study-notes manager: notes linked to the books they came from and to practice exercises, with cascade rules and a server-side UI. | Java 26 · Spring Boot 4 · JPA · Flyway · Thymeleaf · OpenAPI |
| 📸 **[polaroid-app](https://github.com/GardViktor/polaroid-app)** | Android app that tracks Instax Mini film prices across stores (HTML and JSON-LD scrapers, unit-tested) and calculates cost and profit per photo. | Kotlin · Jetpack Compose · Room · MVVM |

<details>
<summary><b>🧩 How op-tcg-ai is built</b></summary>
<br/>

```mermaid
flowchart LR
    C[Client / Swagger UI] --> API[Spring Boot REST API]
    API --> S[Service layer]
    S -->|WebClient| EXT[(OPTCG public API)]
    S -->|WebClient| AI[Google Gemini]
    S --> R[JPA repositories]
    R --> DB[(Database + Flyway migrations)]
```

Layered architecture (Controller → Service → Repository) with DTOs and mappers, reactive HTTP clients for external APIs, versioned schema migrations and feature branches merged through pull requests.

</details>

## 🛠️ Tech stack

<p>
  <img src="https://skillicons.dev/icons?i=java,spring,kotlin,androidstudio,docker,git,github,githubactions,idea&theme=dark" alt="Java, Spring, Kotlin, Android Studio, Docker, Git, GitHub, GitHub Actions, IntelliJ IDEA"/>
</p>

- **Backend:** Java 26, Spring Boot 4 (Web MVC, WebFlux/WebClient, Data JPA), Hibernate, Lombok
- **Data:** SQL, H2, Flyway migrations
- **APIs:** REST, OpenAPI/Swagger, external API integration, LLM integration (Gemini)
- **Workflow:** Git, feature branches and pull requests, Conventional Commits, GitHub Actions, Docker

## ⚡ Recent activity

<!-- RECENT:START -->
| Repository | Description | Language | Last push |
|---|---|---|---|
| [op-tcg-ai](https://github.com/GardViktor/op-tcg-ai) | API em Spring Boot que importa cartas de One Piece TCG de uma API pública e usa o Google Gemini para analisar o banco de cartas. | Java | 3 days ago |
| [parafrase-me](https://github.com/GardViktor/parafrase-me) | API em Spring Boot para organizar anotações de estudo, vinculadas aos livros de origem e a exercícios práticos. | Java | 3 days ago |
| [polaroid-app](https://github.com/GardViktor/polaroid-app) | App Android que centraliza promoções de filmes Instax Mini 12 e calcula custo e lucro na venda de fotos | Kotlin | 3 days ago |
| [luisa-araujo-portfolio](https://github.com/GardViktor/luisa-araujo-portfolio) | Portfolio de fotografia Luisa Araujo — flash, molduras instantâneas, câmera 3D e contato via WhatsApp | JavaScript | 3 days ago |
<!-- RECENT:END -->

<sub>Updated daily by a <a href=".github/scripts/UpdateReadme.java">Java script</a> running on <a href=".github/workflows/update-readme.yml">GitHub Actions</a>.</sub>

<details>
<summary><b>🇧🇷 Resumo em português</b></summary>
<br/>

Desenvolvedor **Backend Java** com Spring Boot, vindo de uma trajetória fora do comum: 3 anos em **finanças** (contas a pagar e auditoria fiscal), depois **Analista de Suporte de TI** numa multinacional, e agora desenvolvimento de software. Entendo tanto a regra de negócio que o sistema precisa cumprir quanto a infraestrutura que o mantém no ar.

Projetos em destaque: integração de APIs com IA (Gemini) no **op-tcg-ai**, organização de estudos no **parafrase-me** e um app Android em Kotlin no **polaroid-app**.

**Busco vaga de Desenvolvedor Backend Java Júnior**, remoto ou híbrido. Fale comigo pelo [LinkedIn](https://www.linkedin.com/in/edgardvictorcf) ou por [e-mail](mailto:edgardvictorlol@gmail.com).

</details>

<img width="100%" src="https://capsule-render.vercel.app/api?type=soft&height=40&color=0:f05138,100:e5289e&section=footer" alt=""/>
