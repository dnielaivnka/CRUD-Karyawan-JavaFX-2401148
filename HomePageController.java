package controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Karyawan;

public class HomePageController implements Initializable{
     @FXML
   private TextField inputID;
   @FXML
   private TextField inputNama;
   @FXML
   private DatePicker inputTanggalMasuk;
   @FXML
   private CheckBox inputStatusAktif;
   @FXML
   private Button btnAdd;
   @FXML
   private Button btnEdit;
   @FXML
   private Button btnDelete;
   @FXML
   private TableView<Karyawan> tabelKaryawan;
   @FXML
   private TableColumn<Karyawan, String> kolomID;
   @FXML
   private TableColumn<Karyawan, String> kolomNama;
   @FXML
   private TableColumn<Karyawan, LocalDate> kolomTanggalMasuk;
   @FXML
   private TableColumn<Karyawan, Boolean> kolomStatusAktif;
   private final ObservableList<Karyawan> dataKaryawan = FXCollections.observableArrayList();

   public HomePageController() {
   }

   public void initialize(URL url, ResourceBundle rb) {
      this.kolomID.setCellValueFactory(new PropertyValueFactory("idKaryawan"));
      this.kolomNama.setCellValueFactory(new PropertyValueFactory("nama"));
      this.kolomTanggalMasuk.setCellValueFactory(new PropertyValueFactory("tanggalMasuk"));
      this.kolomStatusAktif.setCellValueFactory(new PropertyValueFactory("statusAktif"));
      this.tabelKaryawan.setItems(this.dataKaryawan);
      this.dataKaryawan.add(new Karyawan("K001", "Budi Santoso", LocalDate.of(2022, 1, 15), true));
      this.dataKaryawan.add(new Karyawan("K002", "Ani Wijaya", LocalDate.of(2023, 5, 20), false));
      this.tabelKaryawan.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
         this.tampilkanDetailKaryawan(newValue);
      });
   }

   @FXML
   private void handleAddKaryawan() {
      if (!this.inputID.getText().isEmpty() && !this.inputNama.getText().isEmpty() && this.inputTanggalMasuk.getValue() != null) {
         Karyawan karyawanBaru = new Karyawan(this.inputID.getText(), this.inputNama.getText(), (LocalDate)this.inputTanggalMasuk.getValue(), this.inputStatusAktif.isSelected());
         this.dataKaryawan.add(karyawanBaru);
         this.tampilkanDetailKaryawan((Karyawan)null);
      }
   }

   private void tampilkanDetailKaryawan(Karyawan karyawan) {
      if (karyawan != null) {
         this.inputID.setText(karyawan.getIdKaryawan());
         this.inputNama.setText(karyawan.getNama());
         this.inputTanggalMasuk.setValue(karyawan.getTanggalMasuk());
         this.inputStatusAktif.setSelected(karyawan.isStatusAktif());
         this.inputID.setDisable(true);
      } else {
         this.inputID.clear();
         this.inputNama.clear();
         this.inputTanggalMasuk.setValue((LocalDate)null);
         this.inputStatusAktif.setSelected(false);
         this.inputID.setDisable(false);
      }

   }

   @FXML
   private void handleEditKaryawan() {
      Karyawan selectedKaryawan = (Karyawan)this.tabelKaryawan.getSelectionModel().getSelectedItem();
      if (selectedKaryawan != null) {
         selectedKaryawan.setNama(this.inputNama.getText());
         selectedKaryawan.setTanggalMasuk((LocalDate)this.inputTanggalMasuk.getValue());
         selectedKaryawan.setStatusAktif(this.inputStatusAktif.isSelected());
         this.tabelKaryawan.refresh();
      }

   }

   @FXML
   private void handleDeleteKaryawan() {
      Karyawan selectedKaryawan = (Karyawan)this.tabelKaryawan.getSelectionModel().getSelectedItem();
      if (selectedKaryawan != null) {
         this.dataKaryawan.remove(selectedKaryawan);
         this.tampilkanDetailKaryawan((Karyawan)null);
      }

   }
}
