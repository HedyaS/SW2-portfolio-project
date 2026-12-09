import components.featureneuron.FeatureNeuron;
import components.featureneuron.FeatureNeuron1L;
import components.map.Map;
import components.map.Map1L;

/**
 * Use case 1: training a {@code FeatureNeuron} to estimate a patient's risk
 * from labeled health features, then asking which feature mattered most.
 *
 * <p>
 * The data is made up for demonstration only. This is not a medical tool.
 *
 * @author Hedya Sangam
 */
public final class PatientRiskDemo {

    /**
     * Column positions in each row of patient data.
     */
    private static final int BLOOD_PRESSURE = 0, BMI = 1, CHOLESTEROL = 2,
            LABEL = 3;

    /**
     * How many times to show the neuron every patient.
     */
    private static final int EPOCHS = 1000;

    /**
     * How big each training step is.
     */
    private static final double LEARNING_RATE = 0.5;

    /**
     * Made-up patients: {blood pressure, BMI, cholesterol, label}. Values are
     * scaled to be between 0 and 1; label 1 = high risk, 0 = low risk.
     */
    private static final double[][] PATIENTS = { { 0.3, 0.4, 0.9, 1 },
            { 0.5, 0.5, 0.8, 1 }, { 0.7, 0.6, 0.85, 1 }, { 0.6, 0.5, 0.2, 0 },
            { 0.2, 0.3, 0.1, 0 }, { 0.8, 0.6, 0.3, 0 } };

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private PatientRiskDemo() {
    }

    /**
     * Builds one patient's feature map from a row of data.
     *
     * @param row
     *            one row of {@code PATIENTS}
     * @return a map from feature name to value
     */
    private static Map<String, Double> makePatient(double[] row) {
        Map<String, Double> p = new Map1L<>();
        p.add("bloodPressure", row[BLOOD_PRESSURE]);
        p.add("BMI", row[BMI]);
        p.add("cholesterol", row[CHOLESTEROL]);
        return p;
    }

    /**
     * Prints the neuron's predicted risk for every patient next to the
     * patient's actual label.
     *
     * @param neuron
     *            the neuron to use
     */
    private static void printPredictions(FeatureNeuron neuron) {
        for (int i = 0; i < PATIENTS.length; i++) {
            String actual = "low";
            if (PATIENTS[i][LABEL] > 0) {
                actual = "HIGH";
            }
            System.out.printf("  Patient %d (actual %s): predicted risk %.3f%n",
                    i + 1, actual, neuron.predict(makePatient(PATIENTS[i])));
        }
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments (not used)
     */
    public static void main(String[] args) {
        // A neuron with three health features, all starting at weight 0
        FeatureNeuron neuron = new FeatureNeuron1L();
        neuron.addFeature("bloodPressure", 0.0);
        neuron.addFeature("BMI", 0.0);
        neuron.addFeature("cholesterol", 0.0);
        System.out.println("Untrained neuron: " + neuron);

        System.out.println("\nBefore training:");
        printPredictions(neuron);

        // Show every patient to the neuron many times
        for (int e = 0; e < EPOCHS; e++) {
            for (double[] row : PATIENTS) {
                neuron.train(makePatient(row), row[LABEL], LEARNING_RATE);
            }
        }

        System.out.println("\nAfter training (" + EPOCHS + " rounds):");
        printPredictions(neuron);

        // Interpretability: which feature drives the prediction?
        System.out.println("\nMost influential feature: "
                + neuron.mostInfluentialFeature());

        // A patient the neuron has never seen
        final double[] newPatient = { 0.4, 0.5, 0.75 };
        System.out.printf(
                "%nNew patient (blood pressure %.2f, BMI %.2f, cholesterol %.2f):"
                        + " predicted risk %.3f%n",
                newPatient[BLOOD_PRESSURE], newPatient[BMI],
                newPatient[CHOLESTEROL],
                neuron.predict(makePatient(newPatient)));

        System.out.println("\nNote: this data is made up for demonstration. "
                + "This is not a medical tool.");
    }

}
