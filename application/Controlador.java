package application;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Controlador implements Initializable {

	@FXML
	private ImageView imagen;

	@FXML
	private TextField textID, textNombre, textCantidad, textPrecio, textDescripcion;

	Alert alerta = new Alert(Alert.AlertType.INFORMATION);

	public void limpiar() {
		textID.setText("");
		textNombre.setText("");
		textCantidad.setText("");
		textPrecio.setText("");
		textDescripcion.setText("");
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		Image icono = new Image(getClass().getResourceAsStream("/Imagenes/comida.png"));
		imagen.setImage(icono);
		alerta.setTitle(null);
		alerta.setHeaderText(null);

	}

	public void agregar(ActionEvent event) {
		if (textID.getText().isEmpty() || textNombre.getText().isEmpty() || textCantidad.getText().isEmpty()
				|| textPrecio.getText().isEmpty() || textDescripcion.getText().isEmpty()) {
			alerta.setContentText("Error, no pueda haber campos vacios");
			alerta.showAndWait();
		} else {
			try {
				int id = Integer.parseInt(textID.getText());
				String nombre = textNombre.getText();
				int cantidad = Integer.parseInt(textCantidad.getText());
				double precio = Double.parseDouble(textPrecio.getText());
				String descripcion = textDescripcion.getText();
				//
				ModeloComida comida = new ModeloComida(id, nombre, cantidad, precio, descripcion);
				//
				if (comida.agregar()) {
					limpiar();
					alerta.setContentText("Se agrego correctamente");
					alerta.showAndWait();
				} else {
					limpiar();
					alerta.setContentText("Error al agregar");
					alerta.showAndWait();
				}
			} catch (Exception ex) {
				limpiar();
				alerta.setContentText("Error: " + ex.getMessage());
				alerta.showAndWait();
			}
		}
	}

	public void editar(ActionEvent event) {
		if (textID.getText().isEmpty() || textNombre.getText().isEmpty() || textCantidad.getText().isEmpty()
				|| textPrecio.getText().isEmpty() || textDescripcion.getText().isEmpty()) {
			alerta.setContentText("Error, no pueda haber campos vacios");
			alerta.showAndWait();
		} else {
			try {
				int id = Integer.parseInt(textID.getText());
				String nombre = textNombre.getText();
				int cantidad = Integer.parseInt(textCantidad.getText());
				double precio = Double.parseDouble(textPrecio.getText());
				String descripcion = textDescripcion.getText();
				//
				ModeloComida comida = new ModeloComida(id, nombre, cantidad, precio, descripcion);
				//
				if (comida.editar()) {
					limpiar();
					alerta.setContentText("Se edito correctamente");
					alerta.showAndWait();
				} else {
					limpiar();
					alerta.setContentText("Error al editar");
					alerta.showAndWait();
				}
			} catch (Exception ex) {
				limpiar();
				alerta.setContentText("Error: " + ex.getMessage());
				alerta.showAndWait();
			}
		}
	}

	public void buscar(ActionEvent event) {
		if (textID.getText().isEmpty()) {
			alerta.setContentText("Error, no pueda haber campos vacios");
			alerta.showAndWait();
		} else {
			try {
				int id = Integer.parseInt(textID.getText());
				//
				ModeloComida comida = new ModeloComida(id);
				//
				if (comida.buscar()) {
					textID.setText("" + comida.getId());
					textNombre.setText(comida.getNombre());
					textCantidad.setText("" + comida.getCantidad());
					textPrecio.setText("" + comida.getPrecio());
					textDescripcion.setText(comida.getDescripcion());
					alerta.setContentText("Se cargo correctamente");
					alerta.showAndWait();
				} else {
					limpiar();
					alerta.setContentText("Error al cargar");
					alerta.showAndWait();
				}
			} catch (Exception ex) {
				limpiar();
				alerta.setContentText("Error: " + ex.getMessage());
				alerta.showAndWait();
			}
		}
	}

	public void eliminar(ActionEvent event) {
		if (textID.getText().isEmpty()) {
			alerta.setContentText("Error, no pueda haber campos vacios");
			alerta.showAndWait();
		} else {
			try {
				int id = Integer.parseInt(textID.getText());
				//
				ModeloComida comida = new ModeloComida(id);
				//
				if (comida.eliminar()) {
					limpiar();
					alerta.setContentText("Se elimino correctamente");
					alerta.showAndWait();
				} else {
					limpiar();
					alerta.setContentText("Error al eliminar");
					alerta.showAndWait();
				}
			} catch (Exception ex) {
				limpiar();
				alerta.setContentText("Error: " + ex.getMessage());
				alerta.showAndWait();
			}
		}
	}

}
