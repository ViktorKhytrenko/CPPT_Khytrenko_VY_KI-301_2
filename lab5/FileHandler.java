package Lab5;

import java.io.*;

public class FileHandler {

    public void writeText(String filename, double x, double y) throws IOException {
        String path = "Lab5/" + filename;
        File file = new File(path);
        file.getParentFile().mkdirs();
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println("Expression: y = ctg(8x) / x");
            writer.println("x = " + x);
            writer.println("y = " + y);
        }
    }

    public void readText(String filename) throws IOException {
        String path = "Lab5/" + filename;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            System.out.println("\nReading from text file:");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    public void writeBinary(String filename, double x, double y) throws IOException {
        String path = "Lab5/" + filename;
        File file = new File(path);
        file.getParentFile().mkdirs();
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(file))) {
            out.writeDouble(x);
            out.writeDouble(y);
        }
    }

    public void readBinary(String filename) throws IOException {
        String path = "Lab5/" + filename;
        try (DataInputStream in = new DataInputStream(new FileInputStream(path))) {
            double x = in.readDouble();
            double y = in.readDouble();
            System.out.println("\nReading from binary file:");
            System.out.println("x = " + x);
            System.out.println("y = " + y);
        }
    }
}
