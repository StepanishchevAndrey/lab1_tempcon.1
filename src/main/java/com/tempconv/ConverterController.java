package com.tempconv;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.ResourceBundle;

public class ConverterController implements Initializable {

    @FXML
    private TextField inputField;

    @FXML
    private ComboBox<String> fromComboBox;

    @FXML
    private ComboBox<String> toComboBox;

    @FXML
    private Button convertButton;

    @FXML
    private Label resultLabel;

    // Переключатели режимов
    @FXML
    private RadioButton tempMode;

    @FXML
    private RadioButton energyMode;

    @FXML
    private RadioButton powerMode;

    @FXML
    private ToggleGroup modeGroup;

    private ConverterModel model;

    private final String[] tempUnits = {
            "C (Цельсий)",
            "F (Фаренгейт)",
            "K (Кельвин)"
    };

    private final String[] energyUnits = {
            "J (Джоуль)",
            "kJ (КилоДжоуль)",
            "kWh (киловатт-час)",
            "cal (Калория)"
    };

    private final String[] powerUnits = {
            "W (Ватт)",
            "kW (Киловатт)",
            "hp (Лошадиная сила)",
            "MW (Мегаватт)"
    };

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        model = new ConverterModel();

        updateUnitsForMode(tempUnits);

        modeGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == tempMode) {
                updateUnitsForMode(tempUnits);
            } else if (newValue == energyMode) {
                updateUnitsForMode(energyUnits);
            } else if (newValue == powerMode) {
                updateUnitsForMode(powerUnits);
            }
        });

        resultLabel.setText("Введите значение и нажмите кнопку");
    }

    private void updateUnitsForMode(String[] units) {
        fromComboBox.getItems().clear();
        toComboBox.getItems().clear();

        fromComboBox.getItems().addAll(units);
        toComboBox.getItems().addAll(units);

        if (units.length > 0) {
            fromComboBox.setValue(units[0]);
            toComboBox.setValue(units.length > 1 ? units[1] : units[0]);
        }
    }

    @FXML
    private void handleConvert() {
        String inputText = inputField.getText().trim();

        if (inputText.isEmpty()) {
            resultLabel.setText("Ошибка: введите число!");
            return;
        }

        double inputValue;
        try {
            inputValue = Double.parseDouble(inputText);
        } catch (NumberFormatException e) {
            resultLabel.setText("Ошибка: введите корректное число!");
            return;
        }

        String fromFull = fromComboBox.getValue();
        String toFull = toComboBox.getValue();

        if (fromFull == null || toFull == null) {
            resultLabel.setText("Ошибка: выберите единицы измерения!");
            return;
        }

        String fromUnit = fromFull.substring(0, fromFull.indexOf(' '));
        String toUnit = toFull.substring(0, toFull.indexOf(' '));

        try {
            double result = model.convert(inputValue, fromUnit, toUnit);

            String resultText = formatResult(result);

            resultLabel.setText(inputValue + " " + fromUnit + " = " + resultText + " " + toUnit);

        } catch (IllegalArgumentException e) {
            resultLabel.setText("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            resultLabel.setText("Ошибка при конвертации!");
        }
    }

    private String formatResult(double result) {
        if (Math.abs(result) < 0.0001 && result != 0) {
            return String.format("%.6f", result).replaceAll("\\.?0+$", "");
        } else if (result == (long) result) {
            return String.format("%d", (long) result);
        } else if (Math.abs(result) < 1) {
            return String.format("%.4f", result).replaceAll("\\.?0+$", "");
        } else if (Math.abs(result) < 100) {
            return String.format("%.2f", result).replaceAll("\\.?0+$", "");
        } else {
            return String.format("%.1f", result).replaceAll("\\.?0+$", "");
        }
    }
}