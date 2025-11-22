# Lista_de_Tarefas_06

Projeto Full-Stack utilizando Spring Boot (Backend) e Vue.js (Frontend).

## 📝 Descrição do Erro de CORS

**Erro Encontrado:**
Ao tentar conectar o Frontend (Vue.js) com o Backend (Spring Boot), o navegador bloqueou a requisição com a mensagem:
`Access to XMLHttpRequest at 'http://localhost:8088/tarefas' from origin 'http://localhost:5173' has been blocked by CORS policy.`

**Causa:**
Por segurança, os navegadores bloqueiam requisições feitas entre origens diferentes (portas diferentes). O Frontend roda na porta `5173` e o Backend na `8088`. Sem permissão explícita, o acesso é negado.

## 🛠️ Solução Aplicada

Foi criada uma classe de configuração global no Spring Boot para permitir o tráfego.

**Arquivo:** `src/main/java/br/com/tarefas/api/config/WebConfig.java`

**Código da Correção:**

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
            .allowedOrigins("http://localhost:5173") // Permite o Frontend
            .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
            .allowedHeaders("*")
            .allowCredentials(true);
    }
}
```
