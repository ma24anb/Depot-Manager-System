/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package util;

import model.Parcel;
import model.ParcelMap;
import model.Worker;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Writes the end-of-day report: collected parcels (and their fees, if
 * known), uncollected parcels, and summary counts/totals.
 *
 * Since the ParcelMap only tracks whether a parcel is collected (not the
 * fee it was collected for), the report recomputes each collected
 * parcel's fee afresh using {@link Worker#calculateFee}, via a
 * short-lived Worker instance, so the report and the live processing use
 * exactly the same, single formula.
 */
public final class ReportWriter {

    private ReportWriter() {
        // utility class: no instances
    }

    /**
     * Writes the end-of-day report to the given file, using UTF-8 encoding.
     * The report contains, in this order:
     *   - a heading line "=== END OF DAY REPORT ===";
     *   - a "COLLECTED PARCELS:" section listing each collected parcel's ID and
     *     fee (recalculated with Worker.calculateFee), or "(none)";
     *   - an "UNCOLLECTED PARCELS:" section listing each uncollected parcel's
     *     ID, weight, dimensions and days in depot, or "(none)";
     *   - a "SUMMARY:" section with the lines "Total parcels: [n]",
     *     "Collected: [n]", "Uncollected: [n]" and
     *     "Total fees collected: £[total]" (total rounded to 2 decimal places).
     *
     * @param filePath  path of the report file to write
     * @param parcelMap the parcels to report on
     * @throws IOException if the file cannot be written
     */
    public static void writeReport(String filePath, ParcelMap parcelMap) throws IOException {
        // TODO: implement this method as described in the Javadoc above.
        Worker worker = new Worker("Manar");
        int collectedCount = 0;
        double total_fee = 0.0;

       String collected = "";
       String uncollected = "";
       double fee = 0.0;

        for (Parcel parcel : parcelMap.getAllParcels()){
            if (parcel.isCollected()){
                fee = worker.calculateFee(parcel);

               collected += (parcel.getId() + " - £" + fee + "\n");

                collectedCount++;
                total_fee += fee;
            }

            if (!parcel.isCollected()){
                uncollected += (parcel.getId() + parcel.getWeight() + parcel.getVolume() + fee + "\n");

            }
        }
        if (collectedCount == 0){
            collected = "none";
        }
        if (collected.isEmpty()){
            uncollected = "none";
        }

        String report =
                "=== END OF DAY REPORT ===\n"
                        + "COLLECTED PARCELS: \n"
                + "ID----------|fee----------\n"
                        + collected + "\n"
                + "UNCOLLECTED PARCELS: \n" + uncollected + "\n"
                + "SUMMARY: \n"
                + "Total parcels: " + parcelMap.size() + "\n"
                + "Collected: " +   collectedCount + "\n"
                + "Uncollected: " + parcelMap.getUncollectedParcels().size()
                + "Total fees collected: £" + String.format("%.2f", total_fee);

        try (FileOutputStream output = new FileOutputStream(filePath)){
            output.write(report.getBytes(StandardCharsets.UTF_8));
            System.out.println("Successfully wrote to file.");
        } catch (IOException e) {
            throw new IOException("Unable to write the end of day report");
        }
    }
}
