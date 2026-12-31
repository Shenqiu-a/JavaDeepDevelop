import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.Executor;
import org.apache.commons.lang3.SystemUtils;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;

@Slf4j
public class Temp {
    private static final ZoneId zoneId = ZoneId.of("Asia/Shanghai");

    private static final Clock clock = Clock.fixed(Instant.parse("2026-11-18T02:00:00Z"), ZoneOffset.UTC);

    private static int count = 1;

    public static void main(String[] args) {
        try(var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100_000; i++) {
                executor.submit(() -> {
                    try {
                        Thread.sleep(100);
                        System.out.println("Hello From Virtual Thread " + count++);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
            }
        }
    }
}
