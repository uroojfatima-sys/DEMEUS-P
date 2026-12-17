
package com.demeus.ui;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class UiUtilTest {

    @BeforeAll
    static void initializeJavaFx() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        try {
            Platform.startup(latch::countDown);
        } catch (IllegalStateException exception) {
            Platform.runLater(latch::countDown);
        }

        assertTrue(
                latch.await(10, TimeUnit.SECONDS),
                "JavaFX Toolkit failed to initialize"
        );

        Platform.setImplicitExit(false);
    }

    @Test
    void labelShouldSetTextAndStyle() {
        Label label = UiUtil.label("Museum Artifact", "heading");

        assertEquals("Museum Artifact", label.getText());
        assertTrue(label.getStyleClass().contains("heading"));
    }

    @Test
    void labelShouldNotAddNullOrBlankStyle() {
        Label nullStyle = UiUtil.label("Artifact", null);
        Label blankStyle = UiUtil.label("Artifact", " ");

        assertEquals("Artifact", nullStyle.getText());
        assertEquals("Artifact", blankStyle.getText());

        assertFalse(nullStyle.getStyleClass().contains(null));
        assertFalse(blankStyle.getStyleClass().contains(" "));
    }

    @Test
    void cardShouldContainChildrenAndStyling() {
        Label child = new Label("Artifact Details");

        VBox card = UiUtil.card(child);

        assertTrue(card.getChildren().contains(child));
        assertTrue(card.getStyleClass().contains("surface-card"));
        assertEquals(20, card.getPadding().getTop());
        assertEquals(12, card.getSpacing());
    }

    @Test
    void buttonShouldSetTextAndStyle() {
        Button button = UiUtil.button("Save Artifact", "primary-button");

        assertEquals("Save Artifact", button.getText());
        assertTrue(button.getStyleClass().contains("primary-button"));
    }

    @Test
    void prettyShouldCapitalizeWords() {
        assertEquals(
                "Historical Artifact",
                UiUtil.pretty("historical_artifact")
        );
    }

    @Test
    void prettyShouldHandleMultipleUnderscores() {
        assertEquals(
                "Museum Digital Collection",
                UiUtil.pretty("museum__digital_collection")
        );
    }

    @Test
    void prettyShouldHandleEmptyString() {
        assertEquals("", UiUtil.pretty(""));
    }
}
