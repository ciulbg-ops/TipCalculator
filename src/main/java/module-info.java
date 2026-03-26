module org.ciulbg.tipcalculator {
	requires javafx.controls;
	requires javafx.fxml;


	opens org.ciulbg.tipcalculator to javafx.fxml;
	exports org.ciulbg.tipcalculator;
}