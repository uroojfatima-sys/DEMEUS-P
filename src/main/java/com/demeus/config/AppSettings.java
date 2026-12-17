package com.demeus.config;
import java.nio.file.Path;
/** Singleton for shared local application configuration. */
public final class AppSettings {
 private static final AppSettings INSTANCE=new AppSettings(); private final Path dataDirectory=Path.of("data"); private AppSettings(){}
 public static AppSettings getInstance(){return INSTANCE;} public Path getDataDirectory(){return dataDirectory;}
}
