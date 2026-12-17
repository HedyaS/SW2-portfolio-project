import components.featureneuron.FeatureNeuron;
import components.featureneuron.FeatureNeuron1L;
import components.map.Map;
import components.map.Map1L;

/**
 * Use case 2: a two-input logic gate (like AND or OR) that LEARNS its behavior
 * from a truth table, using a {@code FeatureNeuron} as its representation.
 *
 * <p>
 * Unlike {@code PatientRiskDemo}, the client of this class never sees the
 * neuron. {@code FeatureNeuron} is a building block hidden inside another
 * component, the same way {@code NaturalNumber} can be hidden inside a
 * {@code WholeNumber}. The demo also shows a known limit of a single neuron: it
 * can learn AND, OR, and NAND, but not XOR.
 *
 * @author Hedya Sangam
 */
public final class LogicGate {

    /**
     * How many passes over the truth table to train for.
     */
    private static final int EPOCHS = 5000;

    /**
     * How big each training step is.
     */
    private static final double LEARNING_RATE = 1.0;

    /**
     * Outputs at or above this prediction count as {@code true}.
     */
    private static final double THRESHOLD = 0.5;

    /**
     * The neuron that decides the gate's output.
     */
    private final FeatureNeuron neuron;

    /**
     * The name of this gate (e.g., "AND").
     */
    private final String name;

    /**
     * Creates a gate named {@code name} and trains it on the given truth table.
     *
     * @param name
     *            the name of the gate
     * @param ff
     *            the desired output for inputs (false, false)
     * @param ft
     *            the desired output for inputs (false, true)
     * @param tf
     *            the desired output for inputs (true, false)
     * @param tt
     *            the desired output for inputs (true, true)
     */
    public LogicGate(String name, boolean ff, boolean ft, boolean tf,
            boolean tt) {
        this.name = name;
        this.neuron = new FeatureNeuron1L();
        this.neuron.addFeature("a", 0.0);
        this.neuron.addFeature("b", 0.0);

        boolean[][] inputs = { { false, false }, { false, true },
                { true, false }, { true, true } };
        boolean[] outputs = { ff, ft, tf, tt };
        for (int e = 0; e < EPOCHS; e++) {
            for (int i = 0; i < inputs.length; i++) {
                this.neuron.train(toFeatures(inputs[i][0], inputs[i][1]),
                        toNumber(outputs[i]), LEARNING_RATE);
            }
        }
    }

    /**
     * Converts a boolean to 1.0 (true) or 0.0 (false).
     *
     * @param b
     *            the boolean
     * @return 1.0 if b, otherwise 0.0
     */
    private static double toNumber(boolean b) {
        double result = 0.0;
        if (b) {
            result = 1.0;
        }
        return result;
    }

    /**
     * Builds the neuron's input for a pair of booleans.
     *
     * @param a
     *            the first input
     * @param b
     *            the second input
     * @return a map {"a" -> a as a number, "b" -> b as a number}
     */
    private static Map<String, Double> toFeatures(boolean a, boolean b) {
        Map<String, Double> m = new Map1L<>();
        m.add("a", toNumber(a));
        m.add("b", toNumber(b));
        return m;
    }

    /**
     * Reports this gate's output for inputs {@code a} and {@code b}.
     *
     * @param a
     *            the first input
     * @param b
     *            the second input
     * @return the gate's output
     */
    public boolean evaluate(boolean a, boolean b) {
        return this.neuron.predict(toFeatures(a, b)) >= THRESHOLD;
    }

    /**
     * Reports whether this gate gives the expected output for every row of the
     * given truth table.
     *
     * @param ff
     *            expected output for (false, false)
     * @param ft
     *            expected output for (false, true)
     * @param tf
     *            expected output for (true, false)
     * @param tt
     *            expected output for (true, true)
     * @return true if all four rows match
     */
    public boolean matches(boolean ff, boolean ft, boolean tf, boolean tt) {
        return this.evaluate(false, false) == ff
                && this.evaluate(false, true) == ft
                && this.evaluate(true, false) == tf
                && this.evaluate(true, true) == tt;
    }

    /**
     * Prints this gate's truth table.
     */
    public void printTruthTable() {
        System.out.println(this.name + " gate (learned):");
        boolean[] values = { false, true };
        for (boolean a : values) {
            for (boolean b : values) {
                System.out.printf("  %-5b %-5b -> %b%n", a, b,
                        this.evaluate(a, b));
            }
        }
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments (not used)
     */
    public static void main(String[] args) {
        LogicGate and = new LogicGate("AND", false, false, false, true);
        LogicGate or = new LogicGate("OR", false, true, true, true);
        LogicGate nand = new LogicGate("NAND", true, true, true, false);
        and.printTruthTable();
        or.printTruthTable();
        nand.printTruthTable();

        // XOR is true when exactly one input is true. No single neuron can
        // draw one straight line that separates those cases, so it fails.
        LogicGate xor = new LogicGate("XOR", false, true, true, false);
        xor.printTruthTable();
        System.out.println("XOR learned correctly? "
                + xor.matches(false, true, true, false));
        System.out.println("(A single neuron can't learn XOR; real neural "
                + "networks solve this by stacking neurons in layers.)");
    }

}
