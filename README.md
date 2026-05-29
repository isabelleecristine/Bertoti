1- Sobre o primeiro trecho do livro "Software Engineering at Google, Oreilly":
Embora os termos "programação" e "engenharia de software" sejam frequentemente tratados como sinônimos, eles carregam significados distintos. Programação está mais ligada ao ato de escrever código em si, enquanto engenharia de software sugere uma abordagem mais estruturada e fundamentada teoricamente para construir sistemas reais. De forma parecida com o que ocorre em engenharias tradicionais, o engenheiro de software aplica conhecimento para criar algo concreto, mesmo que esse produto seja digital e intangível.

A grande diferença é que áreas como engenharia civil ou aeronáutica sempre exigiram métodos rigorosos, pois falhas podem ter consequências graves. O desenvolvimento de software historicamente não teve esse mesmo nível de exigência. Contudo, com o software cada vez mais presente no cotidiano das pessoas, cresce a necessidade de adotar práticas mais disciplinadas e confiáveis, aproximando a área de uma engenharia de verdade.



2- Sobre o segundo trecho do livro "Software Engineering at Google, Oreilly":
O texto propõe que engenharia de software vai muito além de apenas programar. Ela envolve todos os processos, ferramentas e decisões necessários para manter um sistema funcionando ao longo do tempo. A definição central é que engenharia de software é essencialmente "programação integrada ao tempo", ou seja, desenvolver código pensando em sua longevidade e capacidade de evolução. O texto ainda aponta três preocupações fundamentais: o código inevitavelmente mudará, o sistema e a organização tendem a crescer, e toda decisão técnica deve considerar o equilíbrio entre custos e benefícios.



3- Requisitos não funcionais:

1. Performance
Diz respeito ao desempenho geral do sistema, como velocidade de resposta e eficiência no uso de recursos. Exemplos práticos incluem o tempo de carregamento de uma tela ou a rapidez com que uma ação do usuário é processada.

2. Extensibility (Extensibilidade)
Refere-se à facilidade com que um sistema pode ser expandido ou modificado. Quanto mais simples for adicionar novas funcionalidades sem quebrar o que já existe, maior a extensibilidade do sistema.

3. Deployability (Implantabilidade)
Diz respeito à facilidade e eficiência com que o sistema pode ser publicado e disponibilizado em produção, envolvendo automação, rapidez e confiabilidade nesse processo.

4. Security (Segurança)
Trata do nível de proteção que o sistema oferece aos seus usuários e dados. Um sistema bancário, por exemplo, precisa garantir que informações sensíveis estejam protegidas contra acessos não autorizados e ataques externos.

5. Usability (Usabilidade)
Refere-se à qualidade da experiência oferecida ao usuário. Um sistema com boa usabilidade é intuitivo, fácil de aprender e agradável de usar, reduzindo erros e frustrações.



4- Exemplos de tradeoffs:

1. Velocidade de entrega vs. Qualidade do código
Escrever código rapidamente para cumprir um prazo pode resolver o problema imediato, mas tende a gerar dificuldades futuras de manutenção. Investir mais tempo em uma solução bem estruturada custa mais agora, mas economiza esforço no longo prazo.

2. Solução simples vs. Solução reutilizável
Uma solução direta resolve o problema atual com menos esforço, mas pode precisar ser refeita em outros contextos. Uma solução mais genérica exige mais trabalho inicial, porém pode ser aproveitada em situações futuras sem grandes adaptações.

3. Performance vs. Legibilidade
Otimizações de desempenho frequentemente tornam o código mais complexo e difícil de entender. Uma solução mais simples pode ser menos eficiente, mas é mais fácil de manter e depurar pela equipe.



5- É possível testar tudo?
```C#
int blech (int j) {
  j = j - 1 //Deveria ser j = j + 1
  j = j/30000;
  return j;
}
```
Amostragem: -32768 até 32767

1. Quantas entradas mostram o erro?
4

2. Quais são?
30000, 30001, -30000, -30001
