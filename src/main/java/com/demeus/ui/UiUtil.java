package com.demeus.ui;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** Shared helpers for consistent DEMEUS interface components. */
public final class UiUtil {
  private UiUtil() {
  }

  public static Label label(String text, String style) {
    Label label = new Label(text);
    if (style != null && !style.isBlank()) {
      label.getStyleClass().add(style);
    }
    return label;
  }

  public static VBox card(Node... nodes) {
    VBox box = new VBox(12, nodes);
    box.getStyleClass().add("surface-card");
    box.setPadding(new Insets(20));
    return box;
  }

  public static javafx.scene.control.Button button(String text, String style) {
    javafx.scene.control.Button button = new javafx.scene.control.Button(text);
    button.getStyleClass().add(style);
    return button;
  }

  public static void alert(String title, String message) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }

  public static void error(String message) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Something needs attention");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }

  public static String pretty(String value) {
    String[] words = value.toLowerCase().replace('_', ' ').split("\\s+");
    StringBuilder result = new StringBuilder();
    for (String word : words) {
      if (!word.isEmpty()) {
        if (result.length() > 0) {
          result.append(' ');
        }
        result.append(Character.toUpperCase(word.charAt(0)));
        result.append(word.substring(1));
      }
    }
    return result.toString();
  }
}
