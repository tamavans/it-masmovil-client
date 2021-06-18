package es.gossan.it.masmovil.client.model;

public enum AccountDocumentType {

    CIF("1"), NIF("2"), NIE("3"), PASAPORTE("5");

    private String code;

    private AccountDocumentType(String code) {
        this.code = code;
    }

    public String value() {
        return code;
    }
}
