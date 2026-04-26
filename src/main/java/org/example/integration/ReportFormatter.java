package org.example.integration;

public class ReportFormatter {

    private final String separator;

    public ReportFormatter(String separator) {
        this.separator = separator;
    }

    public String format(String... values) {
        return String.join(separator, values);
    }
}
