# Trabalho T2 - Aplicativo de Transportes
 
Projeto configurado em Java 17, apresentado na versão 21.
---

Integrantes: Guilherme Rech, Lucca Frozza, Daniel Zamboni

## O que foi feito no T2

- Interface gráfica em Swing com quatro abas: Corridas, Solicitar corrida, Cadastros e Consultas.
- Para escolher passageiro e motorista, o usuário digita parte do nome e seleciona na lista de resultados (JComboBox).
- A aba Corridas tem uma JTable com todos os dados das corridas. Ao clicar numa corrida aparecem o custo e a avaliação, e dá para aceitar, iniciar, finalizar, cancelar e avaliar.
- Os vetores foram trocados por List/ArrayList.
- Os dados são gravados em arquivo com serialização (ObjectOutputStream e ObjectInputStream).

## Exceções criadas

Pacote excecao. A RegraNegocioException é a classe base das exceções de negócio:

- DadosInvalidosException: campo vazio ou em formato errado (CPF, telefone, CNH, placa, distância)
- CpfDuplicadoException: CPF já cadastrado
- PlacaDuplicadaException: placa já cadastrada
- VeiculoIndisponivelException: veículo já tem motorista
- MotoristaIndisponivelException: motorista já está em outra corrida
- CategoriaIncompativelException: veículo não atende a categoria da corrida
- TransicaoInvalidaException: mudança de status que não é permitida
- AvaliacaoInvalidaException: avaliar corrida não finalizada, já avaliada ou com nota fora de 1 a 5
- ValorIndefinidoException: calcular o valor antes de ter motorista

Para os erros de arquivo: PersistenciaException, ErroGravacaoException e ErroLeituraException.

## Correções do T1

- O diagrama UML agora tem o sentido de navegação nos relacionamentos e inclui a classe Empresa.
- A Empresa é a classe que guarda as listas de passageiros, motoristas, veículos e corridas.
- As entradas agora são validadas.
- A seleção de passageiro, motorista e veículo é sempre feita por pesquisa e escolha numa lista de resultados.
