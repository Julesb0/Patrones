interface Document {
    void process();
}

class Invoice implements Document {
    public void process() {
        System.out.println("Processing Invoice...");
    }
}

class Contract implements Document {
    public void process() {
        System.out.println("Processing Contract...");
    }
}

class FinancialReport implements Document {
    public void process() {
        System.out.println("Processing Financial Report...");
    }
}

class DigitalCertificate implements Document {
    public void process() {
        System.out.println("Processing Digital Certificate...");
    }
}

class TaxDeclaration implements Document {
    public void process() {
        System.out.println("Processing Tax Declaration...");
    }
}

abstract class DocumentCreator {
    public abstract Document createDocument();
    public void processDocument() {
        Document doc = createDocument();
        doc.process();
    }
}

class InvoiceCreator extends DocumentCreator {
    public Document createDocument() {
        return new Invoice();
    }
}

class ContractCreator extends DocumentCreator {
    public Document createDocument() {
        return new Contract();
    }
}

class FinancialReportCreator extends DocumentCreator {
    public Document createDocument() {
        return new FinancialReport();
    }
}

class CertificateCreator extends DocumentCreator {
    public Document createDocument() {
        return new DigitalCertificate();
    }
}

class TaxDeclarationCreator extends DocumentCreator {
    public Document createDocument() {
        return new TaxDeclaration();
    }
}

public class Main {
    public static void main(String[] args) {
        DocumentCreator c1 = new InvoiceCreator();
        c1.processDocument();

        DocumentCreator c2 = new ContractCreator();
        c2.processDocument();

        DocumentCreator c3 = new FinancialReportCreator();
        c3.processDocument();

        DocumentCreator c4 = new CertificateCreator();
        c4.processDocument();

        DocumentCreator c5 = new TaxDeclarationCreator();
        c5.processDocument();
    }
}
