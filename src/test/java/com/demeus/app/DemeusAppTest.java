
package com.demeus.app;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class DemeusAppTest {

    @BeforeAll
    static void initializeJavaFx() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        try {
            Platform.startup(latch::countDown);
        } catch (IllegalStateException exception) {
            Platform.runLater(latch::countDown);
        }

        assertTrue(latch.await(10, TimeUnit.SECONDS));
        Platform.setImplicitExit(false);
    }

    @Test
    void startShouldInitializeApplicationWindow() throws Exception {
        FutureTask<Void> task = new FutureTask<>(() -> {
            Stage stage = new Stage();

            try {
                DemeusApp app = new DemeusApp();
                app.start(stage);

                assertEquals("DEMEUS | Digital Museum", stage.getTitle());
                assertEquals(1100, stage.getMinWidth());
                assertEquals(720, stage.getMinHeight());

                Scene scene = stage.getScene();

                assertNotNull(scene);
                assertEquals(1440, scene.getWidth());
                assertEquals(900, scene.getHeight());

                assertFalse(scene.getStylesheets().isEmpty());
                assertTrue(stage.isShowing());

            } finally {
                stage.close();
            }

            return null;
        });

        Platform.runLater(task);
        task.get(30, TimeUnit.SECONDS);
    }
}
