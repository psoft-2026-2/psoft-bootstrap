# Atividade 7 — Monitoramento de ofertas

Implementação Java do cenário de acompanhamento de produtos e notificações, usando o padrão **Observer**.

## Modelo

- `Produto` representa o item acompanhado e mantém ofertas de várias lojas.
- `Oferta` guarda preço, link, disponibilidade, promoção, código promocional e opções de entrega por região.
- `AlertaUsuario` observa o produto e registra notificações de disponibilidade e promoção para o usuário.
- `AgenteLogistica` observa mudanças de disponibilidade e calcula a opção de frete mais barata para cada região configurada; em caso de empate, prioriza o menor prazo.
- `AgenteRecomendacao` observa promoções e mantém recomendações por categoria.
- `ServicoDeBusca` compara ofertas disponíveis por preço total (produto + frete), considerando também a região e o prazo.

`marcarDisponivel`, `marcarIndisponivel`, `iniciarPromocao` e `encerrarPromocao` simulam as atualizações recebidas durante o monitoramento das lojas. O enunciado não especifica APIs de lojas nem credenciais; por isso, a integração externa de coleta de dados não faz parte deste projeto.

## Compilar e executar

Requer JDK 8 ou superior. No PowerShell, na pasta `psoft-bootstrap`:

```powershell
$arquivos = Get-ChildItem -Path "src/main/java", "src/test/java" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force -Path "out" | Out-Null
javac -encoding UTF-8 -d out $arquivos
java -cp out br.edu.psoft.atividade7.Atividade7Test
java -cp out br.edu.psoft.atividade7.BootstrapAtividade7
```

O teste é executável sem bibliotecas externas e verifica alertas, busca e ordenação de ofertas, cálculo de entregas por região e recomendações por categoria.
