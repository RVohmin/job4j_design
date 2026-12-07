package ru.job4j.io;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.*;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.StringJoiner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnalizyTest {
    @TempDir
    Path folder;

    @Test
    public void whenFilterFrom400Or500To200Or300() throws IOException {
        File source = folder.resolve("source.txt").toFile();
        File target = folder.resolve("target.txt").toFile();
        try (FileReader fr = new FileReader("..//!server.logos");
             FileWriter fw = new FileWriter(source.getAbsolutePath());
             Scanner scan = new Scanner(fr)) {
            String line;
            while (scan.hasNextLine()) {
                line = scan.nextLine();
                fw.write(line);
                fw.write(System.lineSeparator());
            }
        }

        Analizy obj = new Analizy();
        obj.unavailable(source.getAbsolutePath(), target.getAbsolutePath());

        StringJoiner res = new StringJoiner(System.lineSeparator());
        try (BufferedReader in = new BufferedReader(new FileReader(target.getAbsolutePath()))) {
            in.lines().forEach(res::add);
        }
        String expected = "10:58:01-10:59:01" + System.lineSeparator()
                + "11:01:02-11:02:02" + System.lineSeparator()
                + "12:00:01-13:01:01" + System.lineSeparator()
                + "14:01:02-14:02:02";
        assertEquals(expected, res.toString());
    }

}
