
package com.multithreading.manager;
import java.util.concurrent.*;
public class FileProcessingManager {
    private ExecutorService executor = Executors.newFixedThreadPool(4);
    public void submitTask(Runnable task){ executor.submit(task); }
    public void shutdown(){ executor.shutdown(); }
}
