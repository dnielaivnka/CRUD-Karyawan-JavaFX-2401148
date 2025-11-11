package model;

import java.time.LocalDate;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Karyawan {
private final StringProperty idKaryawan;
   private final StringProperty nama;
   private final ObjectProperty<LocalDate> tanggalMasuk;
   private final BooleanProperty statusAktif;

   public Karyawan(String id, String nama, LocalDate tanggal, boolean aktif) {
      this.idKaryawan = new SimpleStringProperty(id);
      this.nama = new SimpleStringProperty(nama);
      this.tanggalMasuk = new SimpleObjectProperty(tanggal);
      this.statusAktif = new SimpleBooleanProperty(aktif);
   }

   public StringProperty idKaryawanProperty() {
      return this.idKaryawan;
   }

   public StringProperty namaProperty() {
      return this.nama;
   }

   public ObjectProperty<LocalDate> tanggalMasukProperty() {
      return this.tanggalMasuk;
   }

   public BooleanProperty statusAktifProperty() {
      return this.statusAktif;
   }

   public String getIdKaryawan() {
      return (String)this.idKaryawan.get();
   }

   public String getNama() {
      return (String)this.nama.get();
   }

   public LocalDate getTanggalMasuk() {
      return (LocalDate)this.tanggalMasuk.get();
   }

   public boolean isStatusAktif() {
      return this.statusAktif.get();
   }

   public void setNama(String nama) {
      this.nama.set(nama);
   }

   public void setTanggalMasuk(LocalDate tanggal) {
      this.tanggalMasuk.set(tanggal);
   }

   public void setStatusAktif(boolean aktif) {
      this.statusAktif.set(aktif);
   }
}
