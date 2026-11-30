package com.aggregator;

import com.aggregator.cli.Cli;
import com.aggregator.core.http.HttpException;
import com.aggregator.core.source.SourceException;
import com.aggregator.core.storage.StorageException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            Cli cli = AppFactory.createCli();
            int exitCode = cli.run(args);
            System.exit(exitCode);
        } catch (SourceException | StorageException | HttpException e) {
            log.error("Fatal error", e);
            System.err.println("Fatal error: " + e.getMessage());
            System.exit(2);
        }
    }
}