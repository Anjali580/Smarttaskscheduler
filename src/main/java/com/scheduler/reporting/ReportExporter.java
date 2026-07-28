package com.scheduler.reporting;

import com.scheduler.models.Task;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.List;

public class ReportExporter {

    public static void exportTasks(List<Task> tasks, String filename) {
        try (FileOutputStream fileOut = new FileOutputStream(filename);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
             
            out.writeObject(tasks);
            System.out.println("Serialized data is saved in " + filename);
            
        } catch (IOException i) {
            i.printStackTrace();
        }
    }
}
