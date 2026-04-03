package com.example.seapay_api;

import com.example.seapay_api.model.SePayTransactionEntity;
import com.example.seapay_api.service.SePayTransactionService;
import java.util.List;
import java.util.Map;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {
    private final SePayTransactionService sePayTransactionService;

    public HelloController(final SePayTransactionService sePayTransactionService) {
        this.sePayTransactionService = sePayTransactionService;
    }

    @GetMapping("/hello")
    public Map<String, String> getHelloMessage() {
        return Map.of("message", "Hello from Seapay API");
    }

    @GetMapping(value = "/html", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getHtmlPage() {
        final List<SePayTransactionEntity> transactions = sePayTransactionService.getLatestTransactions();
        final String htmlContent = buildHtmlPage(transactions);
        return ResponseEntity.ok(htmlContent);
    }

    private String buildHtmlPage(final List<SePayTransactionEntity> transactions) {
        final StringBuilder htmlBuilder = new StringBuilder();
        htmlBuilder.append("<!doctype html><html><head><meta charset=\"UTF-8\"><title>SePay Transactions</title>");
        htmlBuilder.append("<style>body{font-family:Arial,sans-serif;padding:24px;}table{border-collapse:collapse;width:100%;}");
        htmlBuilder.append("th,td{border:1px solid #ddd;padding:8px;text-align:left;vertical-align:top;}th{background:#f3f3f3;white-space:nowrap;}");
        htmlBuilder.append(".header-en{display:block;font-weight:700;}.header-zh{display:block;color:#555;font-size:12px;}</style></head><body>");
        htmlBuilder.append("<h1>SePay Webhook Transactions</h1>");
        htmlBuilder.append("<p>Total: ").append(transactions.size()).append("</p>");
        htmlBuilder.append("<table><thead><tr>");
        htmlBuilder.append("<th><span class=\"header-en\">Transaction ID</span><span class=\"header-zh\">(交易ID)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Gateway</span><span class=\"header-zh\">(银行网关)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Transaction Date</span><span class=\"header-zh\">(交易时间)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Account Number</span><span class=\"header-zh\">(账号)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Payment Code</span><span class=\"header-zh\">(支付代码)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Transfer Content</span><span class=\"header-zh\">(转账内容)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Transfer Type</span><span class=\"header-zh\">(交易类型)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Transfer Amount</span><span class=\"header-zh\">(交易金额)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Accumulated Balance</span><span class=\"header-zh\">(账户余额)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Sub Account</span><span class=\"header-zh\">(子账户)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">Reference Code</span><span class=\"header-zh\">(参考代码)</span></th>");
        htmlBuilder.append("<th><span class=\"header-en\">SMS Description</span><span class=\"header-zh\">(短信描述)</span></th>");
        htmlBuilder.append("</tr></thead><tbody>");
        for (final SePayTransactionEntity transaction : transactions) {
            htmlBuilder.append("<tr>");
            htmlBuilder.append("<td>").append(transaction.getSePayTransactionId() == null ? "" : transaction.getSePayTransactionId()).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getGateway())).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getTransactionDate())).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getAccountNumber())).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getCode())).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getContent())).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getTransferType())).append("</td>");
            htmlBuilder.append("<td>").append(transaction.getTransferAmount() == null ? "" : transaction.getTransferAmount()).append("</td>");
            htmlBuilder.append("<td>").append(transaction.getAccumulated() == null ? "" : transaction.getAccumulated()).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getSubAccount())).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getReferenceCode())).append("</td>");
            htmlBuilder.append("<td>").append(escapeHtml(transaction.getDescription())).append("</td>");
            htmlBuilder.append("</tr>");
        }
        if (transactions.isEmpty()) {
            htmlBuilder.append("<tr><td colspan=\"12\">No transaction received yet.</td></tr>");
        }
        htmlBuilder.append("</tbody></table></body></html>");
        return htmlBuilder.toString();
    }

    private String escapeHtml(final String inputText) {
        if (inputText == null) {
            return "";
        }
        return inputText
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }
}
