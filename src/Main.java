import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws IOException {
        GestorePrenotazioni g = new GestorePrenotazioni();
        Laboratorio inf1 = new Laboratorio("INF1", "Lab Informatica 1", 24, TipoLab.INFORMATICA);
        Laboratorio ele1 = new Laboratorio("ELE1", "Lab Elettronica", 15, TipoLab.ELETTRONICA);
        g.aggiungiLaboratorio(inf1);
        g.aggiungiLaboratorio(ele1);

        Classe c4a = new Classe("4AI", 22), c3b = new Classe("3BI", 27);
        LocalDate lun = LocalDate.of(2027, 1, 11);

        prova(g, inf1, lun, 2, "Rossi", c4a);              // valida
        prova(g, inf1, lun, 1, "Bianchi", c4a);            // valida
        prova(g, inf1, lun, 2, "Verdi", c4a);              // conflitto di orario
        prova(g, inf1, lun.plusDays(1), 3, "Neri", c3b);   // postazioni insufficienti
        prova(g, ele1, lun, 2, "Neri", c3b);               // valida: per elettronica non c'è il vincolo
        prova(g, inf1, lun, 9, "Gialli", c4a);             // ora non valida

        System.out.println("\nINF1, " + lun + ":");
        g.elenco("INF1", lun).forEach(System.out::println);

        System.out.println("\nOccupazione settimanale:");
        g.occupazione(lun).forEach((k, v) -> System.out.printf("%s: %.1f%%%n", k, v));

        g.salva("prenotazioni.csv");
        g.carica("prenotazioni.csv");
        System.out.println("\nRicaricate: " + g.elenco("INF1", lun).size() + " prenotazioni in INF1");
    }

    static void prova(GestorePrenotazioni g, Laboratorio l, LocalDate d, int ora, String doc, Classe c) {
        try {
            g.aggiungi(new Prenotazione(l, d, ora, doc, c));
            System.out.println("OK: " + l.getCodice() + " " + d + " ora " + ora);
        } catch (PrenotazioneException e) {
            System.out.println("ERRORE: " + e.getMessage());
        }
    }
}

enum TipoLab { INFORMATICA, ELETTRONICA, CHIMICA }

class PrenotazioneException extends Exception {
    public PrenotazioneException(String msg) { super(msg); }
}

class Laboratorio {
    private final String codice, nome;
    private final int postazioni;
    private final TipoLab tipo;

    public Laboratorio(String codice, String nome, int postazioni, TipoLab tipo) {
        if (postazioni <= 0) throw new IllegalArgumentException("Postazioni non valide");
        this.codice = codice; this.nome = nome;
        this.postazioni = postazioni; this.tipo = tipo;
    }
    public String getCodice() { return codice; }
    public String getNome() { return nome; }
    public int getPostazioni() { return postazioni; }
    public TipoLab getTipo() { return tipo; }
    @Override public String toString() { return codice + " - " + nome + " (" + tipo + ")"; }
}

class Classe {
    private final String sigla;
    private final int numAlunni;
    public Classe(String sigla, int numAlunni) { this.sigla = sigla; this.numAlunni = numAlunni; }
    public String getSigla() { return sigla; }
    public int getNumAlunni() { return numAlunni; }
}

class Prenotazione {
    private final Laboratorio lab;
    private final LocalDate data;
    private final int ora;
    private final String docente;
    private final Classe classe;

    public Prenotazione(Laboratorio lab, LocalDate data, int ora, String docente, Classe classe)
            throws PrenotazioneException {
        if (ora < 1 || ora > 8) throw new PrenotazioneException("Ora non valida: " + ora);
        DayOfWeek g = data.getDayOfWeek();
        if (g == DayOfWeek.SUNDAY) throw new PrenotazioneException("La domenica la scuola è chiusa");
        this.lab = lab; this.data = data; this.ora = ora;
        this.docente = docente; this.classe = classe;
    }
    public boolean confligge(Prenotazione altra) {
        return lab.getCodice().equals(altra.lab.getCodice())
            && data.equals(altra.data) && ora == altra.ora;
    }
    public Laboratorio getLab() { return lab; }
    public LocalDate getData() { return data; }
    public int getOra() { return ora; }
    public String getDocente() { return docente; }
    public Classe getClasse() { return classe; }

    public String toCsv() {
        return String.join(";", lab.getCodice(), data.toString(), String.valueOf(ora),
                docente, classe.getSigla(), String.valueOf(classe.getNumAlunni()));
    }
    @Override public String toString() {
        return data + " ora " + ora + " - " + lab.getNome() + " - " + classe.getSigla() + " (" + docente + ")";
    }
}

class GestorePrenotazioni {
    private final Map<String, Laboratorio> laboratori = new HashMap<>();
    private final List<Prenotazione> prenotazioni = new ArrayList<>();
    private static final int ORE_SETTIMANA = 6 * 8; // da lunedì a sabato, 8 ore al giorno

    public void aggiungiLaboratorio(Laboratorio l) { laboratori.put(l.getCodice(), l); }

    // a) aggiunta con controllo dei vincoli
    public void aggiungi(Prenotazione p) throws PrenotazioneException {
        for (Prenotazione q : prenotazioni)
            if (q.confligge(p))
                throw new PrenotazioneException("Laboratorio già occupato: " + q);
        if (p.getLab().getTipo() == TipoLab.INFORMATICA
                && p.getClasse().getNumAlunni() > p.getLab().getPostazioni())
            throw new PrenotazioneException("Postazioni insufficienti per la classe "
                    + p.getClasse().getSigla());
        prenotazioni.add(p);
    }

    // b) prenotazioni di un laboratorio in una data, in ordine di ora
    public List<Prenotazione> elenco(String codiceLab, LocalDate data) {
        return prenotazioni.stream()
                .filter(p -> p.getLab().getCodice().equals(codiceLab) && p.getData().equals(data))
                .sorted(Comparator.comparingInt(Prenotazione::getOra))
                .collect(Collectors.toList());
    }

    // c) tasso di occupazione nella settimana che contiene il lunedì indicato
    public Map<String, Double> occupazione(LocalDate lunedi) {
        LocalDate sabato = lunedi.plusDays(5);
        Map<String, Double> ris = new TreeMap<>();
        for (String cod : laboratori.keySet()) {
            long n = prenotazioni.stream()
                    .filter(p -> p.getLab().getCodice().equals(cod)
                            && !p.getData().isBefore(lunedi) && !p.getData().isAfter(sabato))
                    .count();
            ris.put(cod, 100.0 * n / ORE_SETTIMANA);
        }
        return ris;
    }

    // d) persistenza su CSV
    public void salva(String file) throws IOException {
        List<String> righe = prenotazioni.stream().map(Prenotazione::toCsv).collect(Collectors.toList());
        Files.write(Paths.get(file), righe);
    }

    public void carica(String file) throws IOException {
        prenotazioni.clear();
        for (String riga : Files.readAllLines(Paths.get(file))) {
            String[] c = riga.split(";");
            try {
                Laboratorio l = laboratori.get(c[0]);
                if (l == null) throw new PrenotazioneException("Lab sconosciuto: " + c[0]);
                aggiungi(new Prenotazione(l, LocalDate.parse(c[1]), Integer.parseInt(c[2]),
                        c[3], new Classe(c[4], Integer.parseInt(c[5]))));
            } catch (PrenotazioneException | RuntimeException e) {
                System.err.println("Riga scartata: " + riga + " -> " + e.getMessage());
            }
        }
    }
}
