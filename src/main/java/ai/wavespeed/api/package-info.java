/**
 * WaveSpeed API client module.
 *
 * <p>Provides a simple interface to run WaveSpeed AI models.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * import ai.wavespeed.Wavespeed;
 *
 * Map<String, Object> output = Wavespeed.run(
 *     "wavespeed-ai/z-image/turbo",
 *     Map.of("prompt", "A beautiful sunset over mountains")
 * );
 *
 * // Each output is a String (a file URL, or plain text) or a Map (structured result)
 * List<?> outputs = (List<?>) output.get("outputs");
 * for (Object item : outputs) {
 *     if (item instanceof String) {
 *         System.out.println(item);
 *     } else {
 *         System.out.println("Structured output: " + item);
 *     }
 * }
 *
 * // Optional structured information about the outputs (absent for most models)
 * Object details = output.get("details");
 *
 * // Upload a file
 * String url = Wavespeed.upload("/path/to/image.png");
 * System.out.println(url);
 * }</pre>
 */
package ai.wavespeed.api;
