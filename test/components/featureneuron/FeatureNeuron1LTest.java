package components.featureneuron;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.map.Map;

/**
 * JUnit test fixture for the constructor, kernel methods, and Standard methods
 * of {@code FeatureNeuron1L}.
 *
 * <p>
 * There is no reference implementation to compare against, so each test builds
 * the expected neuron by hand with {@code addFeature} and {@code replaceBias},
 * and checks the result with {@code equals}. Most tests also check that methods
 * which should not change a neuron leave it unchanged.
 *
 * Numeric literals in these tests are hand-computed expected values and sample
 * inputs, so I have written them directly instead of constants/a bunch of final
 * numbers.
 *
 * @author Hedya Sangam
 */
public final class FeatureNeuron1LTest {

        /**
         * Tolerance for comparing doubles.
         */
        private static final double DELTA = 1e-9;

        /**
         * Builds a neuron with the given bias and features.
         *
         * @param bias
         *                the bias of the new neuron
         * @param names
         *                the feature names (no duplicates)
         * @param weights
         *                the weight for each name, in the same order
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

        /*
         * Constructor
         * ----------------------------------------------------------
         */

        /**
         * A new neuron has no features and a bias of 0.
         */
        @Test
        public void testConstructor() {
                FeatureNeuron n = new FeatureNeuron1L();
                assertEquals(0, n.numFeatures());
                assertEquals(0.0, n.replaceBias(0.0), DELTA);
        }

        /*
         * addFeature
         * -----------------------------------------------------------
         */

        /**
         * Adding to an empty neuron.
         */
        @Test
        public void testAddFeatureToEmpty() {
                FeatureNeuron n = new FeatureNeuron1L();
                FeatureNeuron expected = makeNeuron(0.0, new String[] { "age" },
                                new double[] { 0.4 });
                n.addFeature("age", 0.4);
                assertEquals(expected, n);
                assertEquals(1, n.numFeatures());
        }

        /**
         * Adding to a neuron that already has features keeps the old ones and
         * the bias.
         */
        @Test
        public void testAddFeatureToNonEmpty() {
                FeatureNeuron n = makeNeuron(1.5,
                                new String[] { "age", "glucose" },
                                new double[] { 0.4, 1.2 });
                FeatureNeuron expected = makeNeuron(1.5,
                                new String[] { "age", "glucose", "heartRate" },
                                new double[] { 0.4, 1.2, 0.7 });
                n.addFeature("heartRate", 0.7);
                assertEquals(expected, n);
        }

        /**
         * Negative and zero weights are allowed.
         */
        @Test
        public void testAddFeatureNegativeAndZeroWeight() {
                FeatureNeuron n = new FeatureNeuron1L();
                FeatureNeuron expected = makeNeuron(0.0,
                                new String[] { "a", "b" },
                                new double[] { -3.0, 0.0 });
                n.addFeature("a", -3.0);
                n.addFeature("b", 0.0);
                assertEquals(expected, n);
        }

        /*
         * removeAnyFeature
         * -----------------------------------------------------
         */

        /**
         * Removing the only feature returns it and leaves the neuron empty,
         * with the bias unchanged.
         */
        @Test
        public void testRemoveAnyFeatureOnlyOne() {
                FeatureNeuron n = makeNeuron(2.0, new String[] { "age" },
                                new double[] { 0.4 });
                FeatureNeuron expected = makeNeuron(2.0, new String[] {},
                                new double[] {});
                Map.Pair<String, Double> p = n.removeAnyFeature();
                assertEquals("age", p.key());
                assertEquals(0.4, p.value(), DELTA);
                assertEquals(expected, n);
        }

        /**
         * Removing from a neuron with several features: the returned pair was a
         * feature, it is gone now, and putting it back gives the original.
         */
        @Test
        public void testRemoveAnyFeatureSeveral() {
                String[] names = { "age", "glucose", "heartRate" };
                double[] weights = { 0.4, 1.2, -0.7 };
                FeatureNeuron n = makeNeuron(0.5, names, weights);
                FeatureNeuron original = makeNeuron(0.5, names, weights);

                Map.Pair<String, Double> p = n.removeAnyFeature();
                assertEquals(2, n.numFeatures());
                assertFalse(n.hasFeature(p.key()));
                assertTrue(original.hasFeature(p.key()));

                n.addFeature(p.key(), p.value());
                assertEquals(original, n);
        }

        /*
         * hasFeature
         * -----------------------------------------------------------
         */

        /**
         * An empty neuron has no features.
         */
        @Test
        public void testHasFeatureEmpty() {
                FeatureNeuron n = new FeatureNeuron1L();
                FeatureNeuron expected = new FeatureNeuron1L();
                assertFalse(n.hasFeature("age"));
                assertEquals(expected, n);
        }

        /**
         * Reports true for a feature that is there, and does not change this.
         */
        @Test
        public void testHasFeatureTrue() {
                FeatureNeuron n = makeNeuron(1.0,
                                new String[] { "age", "glucose" },
                                new double[] { 0.4, 1.2 });
                FeatureNeuron expected = makeNeuron(1.0,
                                new String[] { "age", "glucose" },
                                new double[] { 0.4, 1.2 });
                assertTrue(n.hasFeature("glucose"));
                assertEquals(expected, n);
        }

        /**
         * Reports false for a missing feature (names are case-sensitive).
         */
        @Test
        public void testHasFeatureFalse() {
                FeatureNeuron n = makeNeuron(1.0, new String[] { "age" },
                                new double[] { 0.4 });
                FeatureNeuron expected = makeNeuron(1.0, new String[] { "age" },
                                new double[] { 0.4 });
                assertFalse(n.hasFeature("glucose"));
                assertFalse(n.hasFeature("Age"));
                assertEquals(expected, n);
        }

        /*
         * numFeatures
         * ----------------------------------------------------------
         */

        /**
         * Zero features.
         */
        @Test
        public void testNumFeaturesZero() {
                FeatureNeuron n = new FeatureNeuron1L();
                assertEquals(0, n.numFeatures());
                assertEquals(new FeatureNeuron1L(), n);
        }

        /**
         * Several features; the neuron is unchanged.
         */
        @Test
        public void testNumFeaturesSeveral() {
                String[] names = { "a", "b", "c", "d" };
                double[] weights = { 1, 2, 3, 4 };
                FeatureNeuron n = makeNeuron(0.0, names, weights);
                FeatureNeuron expected = makeNeuron(0.0, names, weights);
                assertEquals(4, n.numFeatures());
                assertEquals(expected, n);
        }

        /*
         * replaceBias
         * ----------------------------------------------------------
         */

        /**
         * Returns the old bias and stores the new one; features are unchanged.
         */
        @Test
        public void testReplaceBias() {
                FeatureNeuron n = makeNeuron(1.5, new String[] { "age" },
                                new double[] { 0.4 });
                FeatureNeuron expected = makeNeuron(-2.0,
                                new String[] { "age" }, new double[] { 0.4 });
                double old = n.replaceBias(-2.0);
                assertEquals(1.5, old, DELTA);
                assertEquals(expected, n);
        }

        /**
         * Replacing the bias with the same value changes nothing.
         */
        @Test
        public void testReplaceBiasSameValue() {
                FeatureNeuron n = makeNeuron(3.0, new String[] {},
                                new double[] {});
                FeatureNeuron expected = makeNeuron(3.0, new String[] {},
                                new double[] {});
                assertEquals(3.0, n.replaceBias(3.0), DELTA);
                assertEquals(expected, n);
        }

        /*
         * Standard methods
         * -----------------------------------------------------
         */

        /**
         * clear resets the neuron to its initial value.
         */
        @Test
        public void testClear() {
                FeatureNeuron n = makeNeuron(2.0,
                                new String[] { "age", "glucose" },
                                new double[] { 0.4, 1.2 });
                n.clear();
                assertEquals(new FeatureNeuron1L(), n);
        }

        /**
         * newInstance gives an empty neuron of the same class, and does not
         * change this.
         */
        @Test
        public void testNewInstance() {
                FeatureNeuron n = makeNeuron(2.0, new String[] { "age" },
                                new double[] { 0.4 });
                FeatureNeuron expected = makeNeuron(2.0, new String[] { "age" },
                                new double[] { 0.4 });
                FeatureNeuron fresh = n.newInstance();
                assertEquals(new FeatureNeuron1L(), fresh);
                assertEquals(n.getClass(), fresh.getClass());
                assertEquals(expected, n);
        }

        /**
         * transferFrom moves everything into this and leaves source empty.
         */
        @Test
        public void testTransferFrom() {
                FeatureNeuron n = makeNeuron(-1.0, new String[] { "x" },
                                new double[] { 9.0 });
                FeatureNeuron source = makeNeuron(2.0,
                                new String[] { "age", "glucose" },
                                new double[] { 0.4, 1.2 });
                FeatureNeuron expected = makeNeuron(2.0,
                                new String[] { "age", "glucose" },
                                new double[] { 0.4, 1.2 });
                n.transferFrom(source);
                assertEquals(expected, n);
                assertEquals(new FeatureNeuron1L(), source);
        }

        /**
         * After transferFrom, changing source does not change this (no
         * aliasing).
         */
        @Test
        public void testTransferFromNoAliasing() {
                FeatureNeuron n = new FeatureNeuron1L();
                FeatureNeuron source = makeNeuron(0.0, new String[] { "age" },
                                new double[] { 0.4 });
                n.transferFrom(source);
                source.addFeature("glucose", 1.0);
                assertEquals(1, n.numFeatures());
                assertFalse(n.hasFeature("glucose"));
        }

}
