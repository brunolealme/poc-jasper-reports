package com.sample.demo_reports.vo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CourseCertificate implements ReportTemplate {
    private final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String nome;
    private String curso;
    private String instituicao;
    private String documentoRG;
    private String documentoCPF;
    private LocalDate dataInicio;
    private LocalDate dataTermino;
    private LocalDate dataEmissao;

    public CourseCertificate() {
    }

    public CourseCertificate(String nome,
                             String curso,
                             String instituicao,
                             String documentoRG,
                             String documentoCPF,
                             LocalDate dataInicio,
                             LocalDate dataTermino) {
        this.nome = nome;
        this.curso = curso;
        this.instituicao = instituicao;
        this.documentoRG = documentoRG;
        this.documentoCPF = documentoCPF;
        this.dataInicio = dataInicio;
        this.dataTermino = dataTermino;
        this.dataEmissao = LocalDate.now();
    }

    @Override
    public String retrieveTemplateName() {
        return "certificado.jasper";
    }

    @Override
    public String retrieveKeyField() {
        return documentoCPF;
    }

    public DateTimeFormatter getDateFormat() {
        return dateFormat;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public String getDocumentoRG() {
        return documentoRG;
    }

    public String getDocumentoCPF() {
        return documentoCPF;
    }

    public String getDataInicio() {
        return dataInicio.format(dateFormat);
    }

    public String getDataTermino() {
        return dataTermino.format(dateFormat);
    }

    public String getDataEmissao() {
        return dataEmissao.format(dateFormat);
    }

}
