package components.featureneuron;

import components.map.Map;
import components.map.Map1L;

/**
 * Layered implementations of the secondary methods of {@code FeatureNeuron},
 * plus the common methods {@code equals}, {@code hashCode}, and
 * {@code toString}.
 *
 * @author Hedya Sangam
 */
public abstract class FeatureNeuronSecondary implements FeatureNeuron {

    /*
     * Private helper -------------------------------------------------------
     */

    /**
     * Reports the bias of {@code n} without changing it.
     *
     * @param n
     *            the neuron to read the bias of
     * @return the bias of n
     * @ensures bias = n.bias and n = #n
     */
    private static double bias(FeatureNeuron n) {
        double b = n.replaceBias(0.0);
        n.replaceBias(b);
        return b;
    }

    /*
     * Secondary methods
     */

    /**
     * Computes the bias plus each weight times its matching value, using only
     * kernel methods. Subclasses may override this for efficiency, as long as
     * they follow the contract in {@code FeatureNeuron}.
     *
     * @param features
     *            maps each feature name to its value for one example
     * @return the weighted sum
     */
    @Override
    public double weightedSum(Map<String, Double> features) {
        assert features != null : "Violation of: features is not null";
        // the sum starts with the bias
        double b = bias(this);
        double sum = b;
        // empty neuron (same type as this) to hold features while looping
        FeatureNeuron temp = this.newInstance();
        // loop condition checks removeAnyFeature's precondition
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            // check Map.Pair value's precondition before calling it
            assert features.hasKey(f.key()) : "Violation of: features has "
                    + "every feature name of this";
            sum = sum + f.value() * features.value(f.key());
            // names in this are unique, so f.key() is never already in
            // temp; the assert checks addFeature's precondition
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of temp";
            temp.addFeature(f.key(), f.value());
        }
        // temp's bias is 0, so give it real bias and then restore this
        temp.replaceBias(b);
        this.transferFrom(temp);
        return sum;
    }

    /**
     * Computes the sigmoid of the weighted sum, a value between 0 and 1.
     * Subclasses may override this for efficiency, as long as they follow the
     * contract in {@code FeatureNeuron}.
     *
     * @param features
     *            maps each feature name to its value for one example
     * @return the neuron's prediction, between 0 and 1
     */
    @Override
    public double predict(Map<String, Double> features) {
        assert features != null : "Violation of: features is not null";
        // the sigmoid turns any number into between 0 and 1
        double z = this.weightedSum(features);
        return 1.0 / (1.0 + Math.exp(-z));
    }

    /**
     * Performs one training step using only kernel methods: every weight and
     * the bias are nudged so the prediction moves toward {@code label}.
     * Subclasses may override this for efficiency, as long as they follow the
     * contract in {@code FeatureNeuron}.
     *
     * @param features
     *            maps each feature name to its value for one example
     * @param label
     *            the correct answer (1 = positive, 0 = negative)
     * @param learningRate
     *            how big each nudge is
     */
    @Override
    public void train(Map<String, Double> features, double label,
            double learningRate) {
        assert features != null : "Violation of: features is not null";
        assert learningRate > 0 : "Violation of: learningRate > 0";

        // compute the error first, using the neuron before any changes
        double error = label - this.predict(features);
        double b = bias(this);

        FeatureNeuron temp = this.newInstance();
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            assert features.hasKey(f.key()) : "Violation of: features has "
                    + "every feature name of this";
            // features with bigger values get a bigger change
            double newWeight = f.value()
                    + learningRate * error * features.value(f.key());
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of temp";
            temp.addFeature(f.key(), newWeight);
        }
        // the bias is like a weight input whose input is always 1
        temp.replaceBias(b + learningRate * error);
        this.transferFrom(temp);
    }

    /**
     * Finds the feature with the largest weight in size (ignoring the sign)
     * using only kernel methods. Subclasses may override this for efficiency,
     * as long as they follow the contract in {@code FeatureNeuron}.
     *
     * @return the name of the most influential feature
     */
    @Override
    public String mostInfluentialFeature() {
        assert this.numFeatures() > 0 : "Violation of: numFeatures() > 0";
        String bestName = "";
        // -1 so the first feature is always bigger
        double bestSize = -1.0;
        double b = bias(this);
        FeatureNeuron temp = this.newInstance();
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            // compare by size, ignoring sign (big negative matter too)
            if (Math.abs(f.value()) > bestSize) {
                bestSize = Math.abs(f.value());
                bestName = f.key();
            }
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of temp";
            temp.addFeature(f.key(), f.value());
        }
        temp.replaceBias(b);
        this.transferFrom(temp);
        return bestName;
    }

    /*
     * Common methods (from Object) -----------------------------------------
     */

    /**
     * Reports this neuron as a String like
     * {@code {bias=0.5, features={age=0.2, glucose=1.3}}}. Features may appear
     * in any order. Uses only kernel methods. Subclasses may override this for
     * efficiency.
     *
     * @return the String form of this neuron
     */
    @Override
    public String toString() {
        // builds something like : {bias=0.5, features={age = 0.2}}
        double b = bias(this);
        StringBuilder sb = new StringBuilder("{bias=" + b + ", features={");

        FeatureNeuron temp = this.newInstance();
        boolean first = true;
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            // put a comma between features
            if (!first) {
                sb.append(", ");
            }
            sb.append(f.key()).append("=").append(f.value());
            first = false;
            assert !temp.hasFeature(f.key()) : "Violation of: name is not "
                    + "already a feature of temp";
            temp.addFeature(f.key(), f.value());
        }
        temp.replaceBias(b);
        this.transferFrom(temp);
        sb.append("}}");
        return sb.toString();
    }

    /**
     * Reports whether {@code obj} is a {@code FeatureNeuron} with the same
     * features, weights, and bias as this. Uses only kernel methods, and
     * restores both neurons. Subclasses may override this for efficiency.
     *
     * @param obj
     *            the object to compare with this
     * @return true if obj equals this, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        // the returned answer is only true if it passes every check
        boolean result = false;
        if (obj == this) {
            // same object- definitely equal
            result = true;
        } else if (obj instanceof FeatureNeuron) {
            // instanceof is false for null, so null stays not equal
            FeatureNeuron other = (FeatureNeuron) obj;

            // only compare features if the quick checks pass same
            // number of features AND same bias
            if (this.numFeatures() == other.numFeatures()
                    && Double.compare(bias(this), bias(other)) == 0) {
                // Copy other's features into a MAP, restoring other
                Map<String, Double> otherWeights = new Map1L<>();
                double otherBias = bias(other);
                FeatureNeuron otherTemp = other.newInstance();
                while (other.numFeatures() > 0) {
                    Map.Pair<String, Double> f = other.removeAnyFeature();
                    otherWeights.add(f.key(), f.value());
                    otherTemp.addFeature(f.key(), f.value());
                }
                otherTemp.replaceBias(otherBias);
                other.transferFrom(otherTemp);
                // check every feature of this, restoring this
                result = true;
                double b = bias(this);
                FeatureNeuron temp = this.newInstance();
                while (this.numFeatures() > 0) {
                    Map.Pair<String, Double> f = this.removeAnyFeature();
                    if (!otherWeights.hasKey(f.key())
                            || Double.compare(f.value(),
                                    otherWeights.value(f.key())) != 0) {
                        result = false;
                    }
                    temp.addFeature(f.key(), f.value());
                }
                temp.replaceBias(b);
                this.transferFrom(temp);
            }
        }
        return result;
    }

    /**
     * Reports a hash code for this neuron, built using only kernel methods.
     * Equal neurons always get equal hash codes, no matter what order their
     * features were added in. Subclasses may override this for efficiency.
     *
     * @return the hash code for this neuron
     */
    @Override
    public int hashCode() {
        // equal neurons must give equal hash codes. Adding up a value per
        // feature does not depend on the order features come out in.
        int hash = Double.hashCode(bias(this));
        double b = bias(this);
        FeatureNeuron temp = this.newInstance();
        while (this.numFeatures() > 0) {
            Map.Pair<String, Double> f = this.removeAnyFeature();
            hash += f.key().hashCode() ^ Double.hashCode(f.value());
            temp.addFeature(f.key(), f.value());
        }
        temp.replaceBias(b);
        this.transferFrom(temp);
        return hash;
    }

}
