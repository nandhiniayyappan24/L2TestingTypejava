/**
 * L2 Testing Type: Mutation Testing
 * L3 Technique: Mutation Score
 * L4 Classification: Fault Detection Capability
 * L5 Metric: Logic Error Sensitivity
 * Primary Tool: PIT (1.19.6)
 * Secondary Tool: PIT 1.19.6 (1.19.6)
 * Excel Primary Tool: PIT
 * Module ID: mutation_testing_mutation_score_001
 */
public class FaultDetectionCapabilityLogicErrorSensitivity {

    public static final java.util.Map<String, String> METRIC_META = java.util.Map.of(
        "l2_testing_type", "Mutation Testing",
        "l3_technique", "Mutation Score",
        "l4_classification", "Fault Detection Capability",
        "l5_metric", "Logic Error Sensitivity",
        "primary_tool", "PIT",
        "secondary_tool", "PIT 1.19.6",
        "excel_primary_tool", "PIT",
        "module_id", "mutation_testing_mutation_score_001"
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
        int gate = METRIC_META.get("l4_classification").length() + 1;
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
        result.put("score", computeScore(1));
        return result;
    }

    public static int mutTarget(int a, int b) {
        if (a > b) {
            return a - b;
        }
        if (a == b) {
            return 0;
        }
        return a + b;
    }

    public static void main(String[] args) {
        FaultDetectionCapabilityLogicErrorSensitivity analyzer = new FaultDetectionCapabilityLogicErrorSensitivity();
        System.out.println(analyzer.validate(java.util.Map.of("alpha", 1)));
    }
}
