package com.demeus.app;

import com.demeus.config.AppSettings;
import com.demeus.observer.CollectionEvent;
import com.demeus.observer.CollectionObserver;
import com.demeus.repository.JsonArtifactRepository;
import com.demeus.repository.JsonExhibitionRepository;
import com.demeus.service.ArtifactService;
import com.demeus.service.ExhibitionService;
import com.demeus.service.PreservationService;
import com.demeus.service.ReportService;
import com.demeus.service.SearchService;
import com.demeus.ui.MainView;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DemeusApp extends Application {
    @Override
    public void start(Stage stage) {
        AppSettings settings = AppSettings.getInstance();
        JsonArtifactRepository artifactRepository = new JsonArtifactRepository(settings.getDataDirectory().resolve("artifacts.json"));
        JsonExhibitionRepository exhibitionRepository = new JsonExhibitionRepository(settings.getDataDirectory().resolve("exhibitions.json"));
        PreservationService preservationService = new PreservationService();
        ArtifactService artifactService = new ArtifactService(artifactRepository, preservationService);
        ExhibitionService exhibitionService = new ExhibitionService(exhibitionRepository, artifactRepository);
        SearchService searchService = new SearchService(artifactRepository);
        ReportService reportService = new ReportService(artifactRepository, exhibitionRepository, preservationService);
        MainView view = new MainView(stage, artifactService, exhibitionService, searchService, reportService);
        CollectionObserver observer = (CollectionEvent event) -> Platform.runLater(view::refresh);
        artifactService.addObserver(observer);
        Scene scene = new Scene(view, 1440, 900);
        scene.getStylesheets().add(getClass().getResource("/styles/demeus.css").toExternalForm());
        stage.setTitle("DEMEUS | Digital Museum");
        stage.setMinWidth(1100);
        stage.setMinHeight(720);
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}