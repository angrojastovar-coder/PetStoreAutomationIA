package org.example.data;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * File with every account used by the tests: datos/cuentas_generadas.csv.
 * Each run adds rows at the end and never deletes the previous ones.
 */
public class AccountLog {

    public static final Path FILE = Path.of("datos", "cuentas_generadas.csv");

    private static final String[] HEADER =
            {"Fecha", "Caso", "User ID", "Contraseña", "Email", "Cuenta creada", "Resultado de la prueba"};
    private static final int USER_ID = 2;
    private static final int EMAIL = 4;
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    // Lets Excel show accents correctly
    private static final String UTF8_MARK = "\uFEFF";

    /** Creates the file if needed and fails before the test starts if it cannot be written. */
    public void prepare() {
        try {
            Files.createDirectories(FILE.getParent());
            if (Files.notExists(FILE) || Files.size(FILE) == 0) {
                Files.writeString(FILE, UTF8_MARK, StandardCharsets.UTF_8);
                append(HEADER);
            }
            Files.newOutputStream(FILE, StandardOpenOption.APPEND).close();
        } catch (IOException e) {
            throw new UncheckedIOException("No se puede escribir en " + FILE.toAbsolutePath()
                    + ". Si está abierto en Excel, ciérralo y vuelve a ejecutar.", e);
        }
    }

    /** User ID and email are compared without case, as the store must do (D-08). */
    public boolean contains(Account account) {
        try (CSVReader reader = new CSVReader(Files.newBufferedReader(FILE, StandardCharsets.UTF_8))) {
            List<String[]> rows = reader.readAll();
            return rows.stream().anyMatch(row -> row.length > EMAIL
                    && (row[USER_ID].equalsIgnoreCase(account.userId())
                    || row[EMAIL].equalsIgnoreCase(account.email())));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (CsvException e) {
            throw new IllegalStateException("No se puede leer " + FILE.toAbsolutePath(), e);
        }
    }

    public void add(String testCase, Account account, String created, String result) {
        try {
            append(LocalDateTime.now().format(DATE), testCase,
                    account.userId(), account.password(), account.email(), created, result);
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo guardar la cuenta " + account
                    + " en " + FILE.toAbsolutePath(), e);
        }
    }

    private static void append(String... row) throws IOException {
        try (CSVWriter writer = new CSVWriter(
                Files.newBufferedWriter(FILE, StandardCharsets.UTF_8, StandardOpenOption.APPEND))) {
            writer.writeNext(row);
        }
    }
}
