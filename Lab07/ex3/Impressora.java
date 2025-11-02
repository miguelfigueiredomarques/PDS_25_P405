import java.io.*;
import java.util.*;

// Classe Document
class Document {
    private String content;
    public Document(String content) {
        this.content = content;
    }
    public String getContent() {
        return content;
    }
}

// Interface das impressoras avançadas
interface AdvancedPrinterInterface {
    int print(Document doc);
    List<Integer> print(List<Document> docs);
    void showQueuedJobs();
    boolean cancelJob(int jobId);
    void cancelAll();
}

// Impressora simples
class BasicPrinter {
    public boolean print(String[] content) {
        for (String line : content) {
            System.out.println(line);
        }
        return true;
    }
    public void refill() {
        System.out.println("Refilling paper and ink...");
    }
}

// Impressora avançada
class AdvancedPrinter implements AdvancedPrinterInterface {
    private Map<Integer, Document> queue = new LinkedHashMap<>();
    private int nextJobId = 0;

    @Override
    public int print(Document doc) {
        int jobId = nextJobId++;
        queue.put(jobId, doc);
        System.out.println("Spooling 1 documents.");
        System.out.println("Finished Job " + jobId + ": \"" + doc.getContent() + "\"");
        queue.remove(jobId);
        return jobId;
    }

    @Override
    public List<Integer> print(List<Document> docs) {
        System.out.println("Spooling " + docs.size() + " documents.");
        List<Integer> ids = new ArrayList<>();
        for (Document doc : docs) {
            ids.add(print(doc));
        }
        return ids;
    }

    @Override
    public void showQueuedJobs() {
        if (queue.isEmpty()) {
            System.out.println("No spooled jobs");
            return;
        }
        System.out.println("Spooled jobs:");
        for (Map.Entry<Integer, Document> entry : queue.entrySet()) {
            System.out.println(" * Job " + entry.getKey() + ": \"" + entry.getValue().getContent() + "\"");
        }
    }

    @Override
    public boolean cancelJob(int jobId) {
        Document doc = queue.remove(jobId);
        if (doc != null) {
            System.out.println("Cancelled Job " + jobId + ": \"" + doc.getContent() + "\"");
            return true;
        }
        return false;
    }

    @Override
    public void cancelAll() {
        queue.clear();
        System.out.println("Cancelled all jobs.");
    }
}

// Adapter para BasicPrinter
class BasicPrinterAdapter implements AdvancedPrinterInterface {
    private BasicPrinter basicPrinter;
    private Map<Integer, Document> queue = new LinkedHashMap<>();
    private int nextJobId = 0;

    public BasicPrinterAdapter(BasicPrinter printer) {
        this.basicPrinter = printer;
    }

    @Override
    public int print(Document doc) {
        int jobId = nextJobId++;
        queue.put(jobId, doc);
        System.out.println("Spooling 1 documents.");
        boolean success = basicPrinter.print(new String[]{doc.getContent()});
        if (!success) {
            System.out.println("Job rejected by spool: service shutting down?");
        } else {
            System.out.println("Finished Job " + jobId + ": \"" + doc.getContent() + "\"");
        }
        queue.remove(jobId);
        return jobId;
    }

    @Override
    public List<Integer> print(List<Document> docs) {
        System.out.println("Spooling " + docs.size() + " documents.");
        List<Integer> ids = new ArrayList<>();
        for (Document doc : docs) {
            ids.add(print(doc));
        }
        return ids;
    }

    @Override
    public void showQueuedJobs() {
        if (queue.isEmpty()) {
            System.out.println("No spooled jobs");
            return;
        }
        System.out.println("Spooled jobs:");
        for (Map.Entry<Integer, Document> entry : queue.entrySet()) {
            System.out.println(" * Job " + entry.getKey() + ": \"" + entry.getValue().getContent() + "\"");
        }
    }

    @Override
    public boolean cancelJob(int jobId) {
        Document doc = queue.remove(jobId);
        if (doc != null) {
            System.out.println("Cancelled Job " + jobId + ": \"" + doc.getContent() + "\"");
            return true;
        }
        return false;
    }

    @Override
    public void cancelAll() {
        queue.clear();
        System.out.println("Cancelled all jobs.");
    }
}

// Classe Main
public class Impressora {
    public static void main(String[] args) {
        try {
            // Criar o ficheiro printer.txt
            File file = new File("printer.txt");
            PrintStream fileOut = new PrintStream(new FileOutputStream(file));
            
            // Redirecionar System.out para o ficheiro
            System.setOut(fileOut);

            // Criar impressoras
            AdvancedPrinter advPrinter = new AdvancedPrinter();
            BasicPrinter basicPrinter = new BasicPrinter();
            BasicPrinterAdapter adaptedPrinter = new BasicPrinterAdapter(basicPrinter);

            // Criar documentos
            Document d1 = new Document("This is a great text...");
            Document d2 = new Document("Natural language gen...");
            Document d3 = new Document("You which to know ho...");

            // Simulação do output do enunciado
            advPrinter.print(d1);
            advPrinter.print(Arrays.asList(d2, d3));
            advPrinter.showQueuedJobs();

            adaptedPrinter.print(d1);
            adaptedPrinter.print(Arrays.asList(d2, d3));
            adaptedPrinter.cancelJob(6);
            adaptedPrinter.showQueuedJobs();
            adaptedPrinter.print(Arrays.asList(d1, d2, d3)); // job rejeitado
            adaptedPrinter.showQueuedJobs();

            // Fechar o ficheiro
            fileOut.close();

            // Mostrar no terminal onde o ficheiro foi criado
            System.err.println("Ficheiro printer.txt criado em: " + file.getAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
