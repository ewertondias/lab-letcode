package model;

import java.util.UUID;

public record Client(UUID id, String name, Document document) {

    public static Client pf(String name, String documentNumber) {
        Document document = new Document(DocumentTypeEnum.CPF, documentNumber);

        return new Client(UUID.randomUUID(), name, document);
    }

    public static Client pj(String name, String documentNumber) {
        Document document = new Document(DocumentTypeEnum.CNPJ, documentNumber);

        return new Client(UUID.randomUUID(), name, document);
    }

}