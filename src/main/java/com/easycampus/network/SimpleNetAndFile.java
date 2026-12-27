package com.easycampus.network;

import com.easycampus.model.Event;
import java.io.BufferedWriter;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Handles TCP socket health check and CSV file export.
 */
public class SimpleNetAndFile {
    private static boolean serverStarted = false;

    public static synchronized void startPingServer() {
        if (serverStarted) return;
        serverStarted = true;
        Thread t = new Thread(() -> {
            try (ServerSocket ss = new ServerSocket(9096)) {
                while (true) {
                    try (Socket s = ss.accept()) {
                        s.getOutputStream().write("OK\n".getBytes());
                    }
                }
            } catch (IOException ignored) {}
        }, "TCP-Ping-Server");
        t.setDaemon(true);
        t.start();
    }

    public static String checkSocketHealth() {
        startPingServer();
        try (Socket s = new Socket("127.0.0.1", 9096)) {
            int b = s.getInputStream().read();
            return (b != -1) ? "TCP Socket Port 9096: ONLINE" : "TCP Socket: NO RESPONSE";
        } catch (IOException e) {
            return "TCP Socket Error: " + e.getMessage();
        }
    }

    public static String exportCsv(List<Event> events) throws IOException {
        Path dir = Paths.get("data");
        Files.createDirectories(dir);
        Path file = dir.resolve("events.csv");

        StringBuilder sb = new StringBuilder("ID,Title,Category,Venue,Seats\n");
        for (Event e : events) {
            sb.append(e.getId()).append(",")
              .append(e.getTitle()).append(",")
              .append(e.getCategory()).append(",")
              .append(e.getVenue()).append(",")
              .append(e.getSeats()).append("\n");
        }

        try (BufferedWriter bw = Files.newBufferedWriter(file)) {
            bw.write(sb.toString());
        }
        return sb.toString();
    }
}
