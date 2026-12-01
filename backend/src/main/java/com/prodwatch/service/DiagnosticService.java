package com.prodwatch.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DiagnosticService {
    private final JdbcTemplate jdbc;
    private final IncidentService incidents;
    private final Map<String,String> descriptions=Map.of(
        "failed-payments","Count synthetic payment records marked FAILED.",
        "duplicate-transactions","Find transaction references appearing more than once.",
        "payment-status-summary","Aggregate synthetic payment records by status."
    );
    public DiagnosticService(JdbcTemplate jdbc, IncidentService incidents){this.jdbc=jdbc;this.incidents=incidents;}
    public List<Map<String,String>> catalogue(){
        return descriptions.entrySet().stream().map(e->Map.of("key",e.getKey(),"description",e.getValue())).toList();
    }
    public Map<String,Object> run(String key){
        List<Map<String,Object>> rows;
        switch(key){
            case "failed-payments" -> rows=jdbc.queryForList(
                "SELECT transaction_ref, customer_ref, amount, status, created_at FROM sample_payment WHERE status = ? ORDER BY created_at DESC LIMIT 100","FAILED");
            case "duplicate-transactions" -> rows=jdbc.queryForList(
                "SELECT transaction_ref, COUNT(*) AS occurrences FROM sample_payment GROUP BY transaction_ref HAVING COUNT(*) > 1 ORDER BY occurrences DESC");
            case "payment-status-summary" -> rows=jdbc.queryForList(
                "SELECT status, COUNT(*) AS total, COALESCE(SUM(amount),0) AS amount_total FROM sample_payment GROUP BY status ORDER BY total DESC");
            default -> throw new NoSuchElementException("Unknown diagnostic key: "+key);
        }
        return Map.of("key",key,"description",descriptions.get(key),"rowCount",rows.size(),"rows",rows,
            "safety","Predefined read-only diagnostic; arbitrary SQL is not accepted.");
    }
}
