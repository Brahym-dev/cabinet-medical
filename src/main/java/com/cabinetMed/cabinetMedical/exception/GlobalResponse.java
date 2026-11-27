package com.cabinetMed.cabinetMedical.exception;

import java.util.List;

public record GlobalResponse<T>(String status, T data, List<ErrorItem> errors) {
    public final static String SUCCESS = "success";
    public final static String ERROR = "error";

    public record ErrorItem(String message) {
    }

    //constructors

    //en cas d'erreur appeler ce constructeur
    public GlobalResponse(List<ErrorItem> errors) {
        this(ERROR, null, errors);
    }

    //en cas de succès (aucune erreur) appeler ce constructeur
    public GlobalResponse(T data) {
        this(SUCCESS, data, null);
    }
}
