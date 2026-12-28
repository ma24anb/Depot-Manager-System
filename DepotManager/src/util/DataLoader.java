/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package util;

import model.InvalidParcelDataException;
import model.Customer;
import model.Parcel;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


/**
 * Reads Parcel and Customer data from plain-text, comma-separated files.
 *
 * Expected parcel file format, one parcel per line:
 *   id,weight,length,width,height,daysInDepot
 *   e.g. C101,10,2,5,2,2
 *
 * Expected customer file format, one customer per line:
 *   sequenceNumber,name,parcelId
 *   e.g. 1,John Brown,C101
 *
 * Blank lines and lines starting with '#' are ignored in both files.
 */
public final class DataLoader {

    private DataLoader() {
        // utility class: no instances
    }

    /**
     * Reads parcels from a text file in the format described above. Leading
     * and trailing spaces around each line and each field are ignored.
     *
     * @param filePath path of the parcel data file
     * @return the parcels, in file order
     * @throws IOException                if the file cannot be read
     * @throws InvalidParcelDataException if a line does not have exactly six
     *                                    fields, or holds invalid parcel data
     */
    public static List<Parcel> loadParcels(String filePath) throws IOException, InvalidParcelDataException {
        // TODO: implement this method as described in the Javadoc above.

        ArrayList<Parcel> parcels = new ArrayList<Parcel>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){

            String line;
            while ((line = br.readLine()) != null) {

                String[] fields = line.split(",", -1);

                line = line.trim();

                // continue if the line is empty or starts with #
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                // trim Individula fields

                // fields must be 6
                if (fields.length != 6) {
                    throw new InvalidParcelDataException("Invalid number of fields");
                }


                // field 0:id, 1:weight,2:length,3:width,4:height,5:daysInDepot
                // validating field content
                try {

                    String id = fields[0];
                    double weight = Double.parseDouble(fields[1]);
                    double length = Double.parseDouble(fields[2]);
                    double width = Double.parseDouble(fields[3]);
                    double height = Double.parseDouble(fields[4]);
                    int daysInDepot = Integer.parseInt(fields[5]);

                    Parcel parcel = new Parcel(id, weight, length, width, height, daysInDepot);

                    parcels.add(parcel);
                } catch (NumberFormatException e) {
                    throw new InvalidParcelDataException("Invalid numeric parcel data ");
                }

            }
        } catch (IOException e) {
            throw new IOException("File cannot be read.");
        }

        return parcels; // placeholder so that the class compiles: replace it
    }

    /**
     * Reads customers from a text file in the format described above. Leading
     * and trailing spaces around each line and each field are ignored.
     *
     * @param filePath path of the customer data file
     * @return the customers, in file order
     * @throws IOException if the file cannot be read or a line does not have
     *                     three fields
     */
    public static List<Customer> loadCustomers(String filePath) throws IOException {
        // TODO: implement this method as described in the Javadoc above.

        ArrayList<Customer> customers = new ArrayList<Customer>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();


                // continue if the line is empty or starts with #
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] fields = line.split(",", -1);

                // fields must be 3
                if (fields.length != 3) {
                    throw new IOException("Invalid number of fields for a customer.");
                }


                // field 0:sequenceNumber,1:name,2:parcelId

                int sequenceNumber = Integer.parseInt(fields[0]);
                String name = fields[1];
                String parcelId = fields[2];

                Customer customer = new Customer(sequenceNumber,name,parcelId);
                customers.add(customer);


            }
        } catch (IOException e) {
            throw new IOException("File cannot be read.");
        }


        return customers;
    }
}
