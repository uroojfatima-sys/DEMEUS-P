
package com.demeus.ui;

import com.demeus.service.ArtifactService;
import com.demeus.service.ExhibitionService;
import com.demeus.service.ReportService;
import com.demeus.service.SearchService;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Labeled;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableView;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class MainViewTest {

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

    private <T> T onFxThread(Callable<T> task) throws Exception {
        if (Platform.isFxApplicationThread()) {
            return task.call();
        }

        FutureTask<T> future = new FutureTask<>(task);
        Platform.runLater(future);

        return future.get(15, TimeUnit.SECONDS);
    }

    private MainView createView() {
        ArtifactService artifacts = mock(ArtifactService.class);
        ExhibitionService exhibitions = mock(ExhibitionService.class);
        SearchService search = mock(SearchService.class);
        ReportService reports = mock(ReportService.class);

        return new MainView(null, artifacts, exhibitions, search, reports);
    }

    private void clickNavigation(MainView view, String name) {
        Parent sidebar = (Parent) view.getLeft();

        for (Node node : sidebar.getChildrenUnmodifiable()) {
            if (node instanceof Button button
                    && name.equals(button.getText())) {
                button.fire();
                return;
            }
        }

        fail("Navigation button not found: " + name);
    }

    private boolean containsText(Node node, String expected) {
        if (node instanceof Labeled labeled
                && expected.equals(labeled.getText())) {
            return true;
        }

        // Check ScrollPane content separately.
        if (node instanceof ScrollPane scrollPane) {
            return scrollPane.getContent() != null
                    && containsText(scrollPane.getContent(), expected);
        }

        if (node instanceof Parent parent) {
            for (Node child : parent.getChildrenUnmodifiable()) {
                if (containsText(child, expected)) {
                    return true;
                }
            }
        }

        return false;
    }

    private TableView<?> findTable(Node node) {
        if (node instanceof TableView<?> table) {
            return table;
        }

        // Check ScrollPane content separately.
        if (node instanceof ScrollPane scrollPane) {
            if (scrollPane.getContent() != null) {
                return findTable(scrollPane.getContent());
            }
        }

        if (node instanceof Parent parent) {
            for (Node child : parent.getChildrenUnmodifiable()) {
                TableView<?> result = findTable(child);

                if (result != null) {
                    return result;
                }
            }
        }

        return null;
    }

    @Test
    void constructorShouldLoadDashboard() throws Exception {
        onFxThread(() -> {
            MainView view = createView();

            assertTrue(containsText(
                    view, "A living archive of human history"));

            assertTrue(containsText(view, "Recently catalogued"));
            assertTrue(containsText(view, "Preservation watch"));

            return null;
        });
    }

    @Test
    void collectionNavigationShouldDisplayTable() throws Exception {
        onFxThread(() -> {
            MainView view = createView();

            clickNavigation(view, "Collection");

            assertTrue(containsText(view, "The collection"));

            TableView<?> table = findTable(view);

            assertNotNull(table);
            assertEquals(6, table.getColumns().size());

            return null;
        });
    }

    @Test
    void exhibitionNavigationShouldDisplayEmptyState() throws Exception {
        onFxThread(() -> {
            MainView view = createView();

            clickNavigation(view, "Exhibitions");

            assertTrue(containsText(view, "Exhibition studio"));
            assertTrue(containsText(view, "No exhibitions yet"));

            return null;
        });
    }

    @Test
    void reportsNavigationShouldDisplayReportSections() throws Exception {
        onFxThread(() -> {
            MainView view = createView();

            clickNavigation(view, "Reports");

            assertTrue(containsText(view, "Collection insights"));
            assertTrue(containsText(view, "Objects by category"));
            assertTrue(containsText(view, "Objects by condition"));
            assertTrue(containsText(view, "Preservation priorities"));
            assertTrue(containsText(
                    view, "No artifacts currently flagged."));

            return null;
        });
    }

    @Test
    void settingsNavigationShouldDisplayAboutInformation() throws Exception {
        onFxThread(() -> {
            MainView view = createView();

            clickNavigation(view, "Settings");

            assertTrue(containsText(view, "Settings & about"));
            assertTrue(containsText(
                    view, "Digital Museum & Artifact Management System"));
            assertTrue(containsText(view, "Local storage"));

            return null;
        });
    }

    @Test
    void refreshShouldReloadCurrentPage() throws Exception {
        onFxThread(() -> {
            MainView view = createView();

            clickNavigation(view, "Settings");
            view.refresh();

            assertTrue(containsText(view, "Settings & about"));

            clickNavigation(view, "Collection");
            view.refresh();

            assertTrue(containsText(view, "The collection"));

            return null;
        });
    }

    @Test
    void overviewNavigationShouldReturnToDashboard() throws Exception {
        onFxThread(() -> {
            MainView view = createView();

            clickNavigation(view, "Settings");
            clickNavigation(view, "Overview");

            assertTrue(containsText(
                    view, "A living archive of human history"));

            return null;
        });
    }
}
