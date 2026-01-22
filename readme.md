Documentação da API de Relatórios

### 1. Gerar Certificado de Curso
Inicia o processo de geração do PDF do certificado para um aluno específico. 
#### URL:
/reports/generate/course-certificate 
#### Método:
POST
#### Corpo da Requisição (JSON):

|Campo|Tipo|Formato	Descrição|
|--------|-------|-------|
|nome|String|Nome completo do aluno| 
|curso|String|Nome do curso concluído| 
|instituicao|String|Nome da instituição de ensino|
|documentoRG|String	Apenas números	RG do aluno|
|documentoCPF|String|Apenas números	CPF do aluno (chave única)|
|dataInicio|LocalDate|yyyy-MM-dd	Data de início do curso|
|dataTermino|LocalDate|yyyy-MM-dd	Data de conclusão do curso|

#### Exemplo de Chamada:

``` 
curl --location 'localhost:8080/reports/generate/course-certificate' \
--header 'Content-Type: application/json' \
--data '{
"nome": "Jose Joao Da Silva Jesus",
"curso": "Direito",
"instituicao": "Universidade",
"documentoRG": "789456123120",
"documentoCPF": "74058963352",
"dataInicio": "2015-07-12",
"dataTermino": "2022-02-15"
}'
```

### 2. Download de Certificado
Recupera o arquivo PDF gerado e inicia o download no navegador.
#### URL:
/reports/download/{cpf}
#### Método:
GET
#### Parâmetros de Path:
   cpf: O CPF do aluno (sem pontos ou traços é a chave para recuperar o certificado gerado.

#### Exemplo de Chamada:
```
curl --location 'localhost:8080/reports/download/74058963352' \
--output 74058963352.pdf
```

#### postman_collection facilita o import da coleção para realizar testes

#### TODO:
- Corrigir geracao de pagina extra .pdf
- Adicionar novos recursos para gerar outros modelos de relatorio