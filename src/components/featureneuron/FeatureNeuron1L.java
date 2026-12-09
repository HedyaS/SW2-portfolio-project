package components.featureneuron;

import components.map.Map;
import components.map.Map1L;

/**
 * {@code FeatureNeuron} represented as a {@code Map} from feature names to
 * weights, plus a {@code double} bias.
 *
 * * @convention <pre>
 * $this.weights is not null, and
 * no key or value in $this.weights is null
 * ($this.bias may be any double)
 * </pre>
 *
 * @correspondence <pre>
 * this.features = the set of (name, weight) pairs in $this.weights, and
 * this.bias = $this.bias
 * </pre>
 *
 * @author Hedya Sangam
 */
public class FeatureNeuron1L extends FeatureNeuronSecondary {

    /*
     * Private members ------
     */

    /**
     * Maps each feature name to its weight.
     */
    private Map<String, Double> weights;

    /**
     * The bias: a weight whose input is always 1.
     */
    private double bias;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        // An empty neuron: no features and a bias of 0
        this.weights = new Map1L<>();
        this.bias = 0.0;
    }

    /*
     * Constructors ---------------------------------------------------------
     */

    /**
     * No-argument constructor.
     */
    public FeatureNeuron1L() {
        this.createNewRep();
    }

    /*
     * Standard methods ----------
     */

    @Override
    public final FeatureNeuron newInstance() {
        // Make a new, empty object of the same class as this
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(FeatureNeuron source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof FeatureNeuron1L : ""
                + "Violation of: source is of dynamic type FeatureNeuron1L";

        /*
         * This cast cannot fail since the assert above would have stopped
         * execution in that case.
         */
        FeatureNeuron1L localSource = (FeatureNeuron1L) source;
        this.weights = localSource.weights;
        this.bias = localSource.bias;
        // Give source a fresh rep so the two neurons don't share one Map
        localSource.createNewRep();
    }

    /*
     * Kernel methods --------
     */

    @Override
    public final void addFeature(String name, double w) {
        assert name != null : "Violation of: name is not null";
        assert !this.weights.hasKey(name) : ""
                + "Violation of: name is not already a feature of this";
        this.weights.add(name, w);
    }

    @Override
    public final Map.Pair<String, Double> removeAnyFeature() {
        assert this.weights.size() > 0 : "Violation of: numFeatures() > 0";

        return this.weights.removeAny();
    }

    @Override
    public final boolean hasFeature(String name) {
        assert name != null : "Violation of: name is not null";
        return this.weights.hasKey(name);
    }

    @Override
    public final int numFeatures() {
        return this.weights.size();
    }

    @Override
    public final double replaceBias(double b) {
        // Save the old bias before overwriting it
        double oldBias = this.bias;
        this.bias = b;
        return oldBias;
    }

}
