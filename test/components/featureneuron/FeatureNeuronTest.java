package components.featureneuron;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.map.Map;
import components.map.Map1L;

/**
 * JUnit test fixture for the secondary methods ({@code weightedSum},
 * {@code predict}, {@code train}, {@code mostInfluentialFeature}) and the
 * common methods ({@code toString}, {@code equals}, {@code hashCode}) of
 * {@code FeatureNeuron}, tested through {@code FeatureNeuron1L}.
 *
 *
 * Numeric literals in these tests are hand-computed expected values and sample
 * inputs, so I have written them directly instead of constants/a bunch of final
 * numbers.
 *
 * @author Hedya Sangam
 */

public final class FeatureNeuronTest {

    /**
     * Tolerance for comparing doubles.
     */
    private static final double DELTA = 1e-9;

    /**
     * Builds a neuron with the given bias and features.
     *
     * @param bias
     *            the bias of the new neuron
     * @param names
     *            the feature names (no duplicates)
     * @param weights
     *            the weight for each name, in the same order
     * @return the new neuron
     * @requires names.length = weights.length and names has no duplicates
     */
    private static FeatureNeuron makeNeuron(double bias, String[] names,
            double[] weights) {
        FeatureNeuron n = new FeatureNeuron1L();
        for (int i = 0; i < names.length; i++) {
            n.addFeature(names[i], weights[i]);
        }
        n.replaceBias(bias);
        return n;
    }

    /**
     * Builds one example's feature values.
     *
     * @param names
     *            the feature names (no duplicates)
     * @param values
     *            the value for each name, in the same order
     * @return a map from each name to its value
     * @requires names.length = values.length and names has no duplicates
     */
    private static Map<String, Double> makeFeatures(String[] names,
            double[] values) {
        Map<String, Double> m = new Map1L<>();
        for (int i = 0; i < names.length; i++) {
            m.add(names[i], values[i]);
        }
        return m;
    }

    /*
     * weightedSum ----------------------------------------------------------
     */

    /**
     * With no features, the weighted sum is just the bias.
     */
    @Test
    public void testWeightedSumNoFeatures() {
        FeatureNeuron n = makeNeuron(2.0, new String[] {}, new double[] {});
        FeatureNeuron expected = makeNeuron(2.0, new String[] {},
                new double[] {});
        Map<String, Double> x = makeFeatures(new String[] {}, new double[] {});
        assertEquals(2.0, n.weightedSum(x), DELTA);
        assertEquals(expected, n);
    }

    /**
     * One feature: bias + weight * value.
     */
    @Test
    public void testWeightedSumOneFeature() {
        FeatureNeuron n = makeNeuron(0.5, new String[] { "age" },
                new double[] { 2.0 });
        FeatureNeuron expected = makeNeuron(0.5, new String[] { "age" },
                new double[] { 2.0 });
        Map<String, Double> x = makeFeatures(new String[] { "age" },
                new double[] { 3.0 });
        // 0.5 + 2.0 * 3.0 = 6.5
        assertEquals(6.5, n.weightedSum(x), DELTA);
        assertEquals(expected, n);
    }

    /**
     * Several features with a negative weight; neither the neuron nor the
     * feature values change.
     */
    @Test
    public void testWeightedSumSeveralFeatures() {
        String[] names = { "a", "b" };
        FeatureNeuron n = makeNeuron(1.0, names, new double[] { 2.0, -3.0 });
        FeatureNeuron expected = makeNeuron(1.0, names,
                new double[] { 2.0, -3.0 });
        Map<String, Double> x = makeFeatures(names, new double[] { 0.5, 1.0 });
        Map<String, Double> xExpected = makeFeatures(names,
                new double[] { 0.5, 1.0 });
        // 1.0 + 2.0 * 0.5 + (-3.0) * 1.0 = -1.0
        assertEquals(-1.0, n.weightedSum(x), DELTA);
        assertEquals(expected, n);
        assertEquals(xExpected.size(), x.size());
        assertEquals(xExpected.value("a"), x.value("a"));
        assertEquals(xExpected.value("b"), x.value("b"));
    }

    /*
     * predict --------------------------------------------------------------
     */

    /**
     * All weights 0 and bias 0 gives a prediction of exactly 0.5.
     */
    @Test
    public void testPredictAllZero() {
        String[] names = { "age", "glucose" };
        FeatureNeuron n = makeNeuron(0.0, names, new double[] { 0.0, 0.0 });
        FeatureNeuron expected = makeNeuron(0.0, names,
                new double[] { 0.0, 0.0 });
        Map<String, Double> x = makeFeatures(names, new double[] { 0.8, 0.3 });
        assertEquals(0.5, n.predict(x), DELTA);
        assertEquals(expected, n);
    }

    /**
     * Matches the sigmoid formula for a negative weighted sum.
     */
    @Test
    public void testPredictFormula() {
        String[] names = { "a", "b" };
        FeatureNeuron n = makeNeuron(1.0, names, new double[] { 2.0, -3.0 });
        Map<String, Double> x = makeFeatures(names, new double[] { 0.5, 1.0 });
        // weighted sum is -1.0, so sigmoid is 1 / (1 + e^1)
        double expectedValue = 1.0 / (1.0 + Math.exp(1.0));
        assertEquals(expectedValue, n.predict(x), DELTA);
    }

    /**
     * A very large weighted sum gives a prediction close to (but still between)
     * 0 and 1.
     */
    @Test
    public void testPredictStaysBetweenZeroAndOne() {
        String[] names = { "glucose" };
        FeatureNeuron big = makeNeuron(0.0, names, new double[] { 50.0 });
        FeatureNeuron small = makeNeuron(0.0, names, new double[] { -50.0 });
        Map<String, Double> x = makeFeatures(names, new double[] { 1.0 });
        double high = big.predict(x);
        double low = small.predict(x);
        assertTrue(high > 0.99 && high <= 1.0);
        assertTrue(low < 0.01 && low >= 0.0);
    }

    /*
     * train ----------------------------------------------------------------
     */

    /**
     * One step toward label 1, checked by hand: prediction 0.5, error 0.5, each
     * weight changes by 0.5 * 0.5 * value, the bias by 0.5 * 0.5.
     */
    @Test
    public void testTrainOneStepTowardOne() {
        String[] names = { "a", "b" };
        FeatureNeuron n = makeNeuron(0.0, names, new double[] { 0.0, 0.0 });
        FeatureNeuron expected = makeNeuron(0.25, names,
                new double[] { 0.25, 0.5 });
        Map<String, Double> x = makeFeatures(names, new double[] { 1.0, 2.0 });
        n.train(x, 1.0, 0.5);
        assertEquals(expected, n);
    }

    /**
     * One step toward label 0 moves everything the other way.
     */
    @Test
    public void testTrainOneStepTowardZero() {
        String[] names = { "a", "b" };
        FeatureNeuron n = makeNeuron(0.0, names, new double[] { 0.0, 0.0 });
        FeatureNeuron expected = makeNeuron(-0.25, names,
                new double[] { -0.25, -0.5 });
        Map<String, Double> x = makeFeatures(names, new double[] { 1.0, 2.0 });
        n.train(x, 0.0, 0.5);
        assertEquals(expected, n);
    }

    /**
     * If the prediction already equals the label, nothing changes.
     */
    @Test
    public void testTrainNoError() {
        String[] names = { "a" };
        FeatureNeuron n = makeNeuron(0.0, names, new double[] { 0.0 });
        FeatureNeuron expected = makeNeuron(0.0, names, new double[] { 0.0 });
        Map<String, Double> x = makeFeatures(names, new double[] { 1.0 });
        // prediction is 0.5, so the error for label 0.5 is 0
        n.train(x, 0.5, 0.5);
        assertEquals(expected, n);
    }

    /**
     * A feature with value 0 does not change its weight, but the bias still
     * changes.
     */
    @Test
    public void testTrainZeroValueFeature() {
        String[] names = { "a", "b" };
        FeatureNeuron n = makeNeuron(0.0, names, new double[] { 1.0, 0.0 });
        Map<String, Double> x = makeFeatures(names, new double[] { 0.0, 1.0 });
        n.train(x, 1.0, 0.5);
        Map.Pair<String, Double> first = n.removeAnyFeature();
        Map.Pair<String, Double> second = n.removeAnyFeature();
        double weightA = first.key().equals("a") ? first.value()
                : second.value();
        assertEquals(1.0, weightA, DELTA);
        assertTrue(n.replaceBias(0.0) > 0.0);
    }

    /**
     * Training many times on two examples makes the predictions match the
     * labels.
     */
    @Test
    public void testTrainManyStepsLearns() {
        String[] names = { "glucose" };
        FeatureNeuron n = makeNeuron(0.0, names, new double[] { 0.0 });
        Map<String, Double> high = makeFeatures(names, new double[] { 0.9 });
        Map<String, Double> low = makeFeatures(names, new double[] { 0.1 });
        final int steps = 2000;
        for (int i = 0; i < steps; i++) {
            n.train(high, 1.0, 0.5);
            n.train(low, 0.0, 0.5);
        }
        assertTrue(n.predict(high) > 0.9);
        assertTrue(n.predict(low) < 0.1);
    }

    /*
     * mostInfluentialFeature -----------------------------------------------
     */

    /**
     * With one feature, that feature is the answer.
     */
    @Test
    public void testMostInfluentialOneFeature() {
        FeatureNeuron n = makeNeuron(5.0, new String[] { "age" },
                new double[] { 0.1 });
        FeatureNeuron expected = makeNeuron(5.0, new String[] { "age" },
                new double[] { 0.1 });
        assertEquals("age", n.mostInfluentialFeature());
        assertEquals(expected, n);
    }

    /**
     * The largest positive weight wins; the neuron is unchanged.
     */
    @Test
    public void testMostInfluentialPositive() {
        String[] names = { "age", "glucose", "heartRate" };
        double[] weights = { 0.4, 1.2, 0.7 };
        FeatureNeuron n = makeNeuron(0.0, names, weights);
        FeatureNeuron expected = makeNeuron(0.0, names, weights);
        assertEquals("glucose", n.mostInfluentialFeature());
        assertEquals(expected, n);
    }

    /**
     * A large negative weight counts too (size, not sign).
     */
    @Test
    public void testMostInfluentialNegative() {
        String[] names = { "a", "b", "c" };
        double[] weights = { 0.5, -2.0, 1.0 };
        FeatureNeuron n = makeNeuron(0.0, names, weights);
        assertEquals("b", n.mostInfluentialFeature());
    }

    /*
     * toString -------------------------------------------------------------
     */

    /**
     * An empty neuron.
     */
    @Test
    public void testToStringEmpty() {
        FeatureNeuron n = new FeatureNeuron1L();
        assertEquals("{bias=0.0, features={}}", n.toString());
        assertEquals(new FeatureNeuron1L(), n);
    }

    /**
     * One feature.
     */
    @Test
    public void testToStringOneFeature() {
        FeatureNeuron n = makeNeuron(1.5, new String[] { "age" },
                new double[] { 0.4 });
        assertEquals("{bias=1.5, features={age=0.4}}", n.toString());
    }

    /**
     * Several features (they may print in any order, so check each part).
     */
    @Test
    public void testToStringSeveralFeatures() {
        String[] names = { "age", "glucose" };
        double[] weights = { 0.4, 1.2 };
        FeatureNeuron n = makeNeuron(0.0, names, weights);
        FeatureNeuron expected = makeNeuron(0.0, names, weights);
        String s = n.toString();
        assertTrue(s.startsWith("{bias=0.0, features={"));
        assertTrue(s.endsWith("}}"));
        assertTrue(s.contains("age=0.4"));
        assertTrue(s.contains("glucose=1.2"));
        assertTrue(s.contains(", "));
        assertEquals(expected, n);
    }

    /*
     * equals ---------------------------------------------------------------
     */

    /**
     * Two empty neurons are equal.
     */
    @Test
    public void testEqualsBothEmpty() {
        assertEquals(new FeatureNeuron1L(), new FeatureNeuron1L());
    }

    /**
     * Same features added in a different order are equal, and both neurons are
     * unchanged afterward.
     */
    @Test
    public void testEqualsDifferentOrder() {
        FeatureNeuron n1 = makeNeuron(1.0, new String[] { "a", "b" },
                new double[] { 1.0, 2.0 });
        FeatureNeuron n2 = makeNeuron(1.0, new String[] { "b", "a" },
                new double[] { 2.0, 1.0 });
        assertTrue(n1.equals(n2));
        assertTrue(n2.equals(n1));
        assertEquals(2, n1.numFeatures());
        assertEquals(2, n2.numFeatures());
    }

    /**
     * A neuron equals itself.
     */
    @Test
    public void testEqualsSelf() {
        FeatureNeuron n = makeNeuron(1.0, new String[] { "a" },
                new double[] { 1.0 });
        assertTrue(n.equals(n));
    }

    /**
     * Different bias means not equal.
     */
    @Test
    public void testEqualsDifferentBias() {
        FeatureNeuron n1 = makeNeuron(1.0, new String[] { "a" },
                new double[] { 1.0 });
        FeatureNeuron n2 = makeNeuron(2.0, new String[] { "a" },
                new double[] { 1.0 });
        assertNotEquals(n1, n2);
    }

    /**
     * Same names but a different weight means not equal.
     */
    @Test
    public void testEqualsDifferentWeight() {
        FeatureNeuron n1 = makeNeuron(0.0, new String[] { "a", "b" },
                new double[] { 1.0, 2.0 });
        FeatureNeuron n2 = makeNeuron(0.0, new String[] { "a", "b" },
                new double[] { 1.0, 2.5 });
        assertNotEquals(n1, n2);
    }

    /**
     * Same number of features but different names means not equal.
     */
    @Test
    public void testEqualsDifferentNames() {
        FeatureNeuron n1 = makeNeuron(0.0, new String[] { "a" },
                new double[] { 1.0 });
        FeatureNeuron n2 = makeNeuron(0.0, new String[] { "z" },
                new double[] { 1.0 });
        assertNotEquals(n1, n2);
    }

    /**
     * Different number of features means not equal.
     */
    @Test
    public void testEqualsDifferentSize() {
        FeatureNeuron n1 = makeNeuron(0.0, new String[] { "a" },
                new double[] { 1.0 });
        FeatureNeuron n2 = makeNeuron(0.0, new String[] { "a", "b" },
                new double[] { 1.0, 2.0 });
        assertNotEquals(n1, n2);
    }

    /**
     * Not equal to null or to an object of another type.
     */
    @Test
    public void testEqualsNullAndOtherType() {
        FeatureNeuron n = new FeatureNeuron1L();
        assertFalse(n.equals(null));
        assertFalse(n.equals("not a neuron"));
    }

    /*
     * hashCode -------------------------------------------------------------
     */

    /**
     * Equal neurons have equal hash codes, even if built in a different order.
     */
    @Test
    public void testHashCodeEqualNeurons() {
        FeatureNeuron n1 = makeNeuron(1.0, new String[] { "a", "b", "c" },
                new double[] { 1.0, -2.0, 3.0 });
        FeatureNeuron n2 = makeNeuron(1.0, new String[] { "c", "a", "b" },
                new double[] { 3.0, 1.0, -2.0 });
        assertEquals(n1.hashCode(), n2.hashCode());
    }

    /**
     * hashCode does not change the neuron, and gives the same answer twice.
     */
    @Test
    public void testHashCodeRestores() {
        String[] names = { "age", "glucose" };
        double[] weights = { 0.4, 1.2 };
        FeatureNeuron n = makeNeuron(0.5, names, weights);
        FeatureNeuron expected = makeNeuron(0.5, names, weights);
        int first = n.hashCode();
        assertEquals(expected, n);
        assertEquals(first, n.hashCode());
    }

}
