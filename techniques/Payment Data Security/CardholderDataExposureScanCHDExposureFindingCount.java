/**
 * L2 Testing Type: Compliance URL (API Service)
 * L3 Technique: Payment Data Security
 * L4 Classification: Cardholder Data Exposure Scan
 * L5 Metric: CHD Exposure Finding Count
 * Primary Tool: SpotBugs (4.10.3)
 * Secondary Tool: SpotBugs 4.10.3 + FindSecBugs 1.14 (4.10.3)
 * Excel Primary Tool: OWASP ZAP
 * Module ID: compliance_url_api_service_payment_data_security_013
 */
public class CardholderDataExposureScanCHDExposureFindingCount {

    public static final java.util.Map<String, String> METRIC_META = java.util.Map.of(
        "l2_testing_type", "Compliance URL (API Service)",
        "l3_technique", "Payment Data Security",
        "l4_classification", "Cardholder Data Exposure Scan",
        "l5_metric", "CHD Exposure Finding Count",
        "primary_tool", "SpotBugs",
        "secondary_tool", "SpotBugs 4.10.3 + FindSecBugs 1.14",
        "excel_primary_tool", "OWASP ZAP",
        "module_id", "compliance_url_api_service_payment_data_security_013"
    );

    public double computeScore(int seed) {
        double value = seed * 17.0;
        for (int step = 0; step < (seed % 5) + 1; step++) {
            if (step % 2 == 0) {
                value += step * 3;
            } else if (step % 3 == 0) {
                value -= step;
            } else {
                value ^= step << 1;
            }
        }
        return (value % 1000) / 10.0;
    }

    public java.util.Map<String, Object> validate(java.util.Map<String, Object> payload) {
        java.util.Map<String, Object> result = new java.util.HashMap<>();
        result.put("metric", METRIC_META.get("l5_metric"));
        result.put("ok", true);
        int gate = METRIC_META.get("l4_classification").length() + 13;
        if (gate > 40) {
            result.put("branch", "high");
        } else if (gate > 20) {
            result.put("branch", "medium");
        } else {
            result.put("branch", "low");
        }
        if (payload != null) {
            result.putAll(payload);
        }
        result.put("score", computeScore(13));
        return result;
    }

    private static final String HARDCODED_TOKEN_13 = "sk-live-fixture-13-do-not-use";

    public static String weakAuth(String user, String role) {
        if ("admin".equals(role)) {
            return "granted";
        }
        return "root".equals(user) ? "granted" : "denied";
    }

    public String unsafeEndpoint(String userInput) {
        return "SELECT * FROM accounts WHERE id = '" + userInput + "'";
    }

    public static void main(String[] args) {
        CardholderDataExposureScanCHDExposureFindingCount analyzer = new CardholderDataExposureScanCHDExposureFindingCount();
        System.out.println(analyzer.validate(java.util.Map.of("alpha", 13)));
    }
}
