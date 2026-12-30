package bookapp;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MainBookController {
    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField isbnField;
    @FXML private TextField searchField;
    @FXML private ListView<Books> listView;

    private final ObservableList<Books> book = FXCollections.observableArrayList();
    private final Gson gson = new Gson();
    private final File dataFile = new File("data,json");

    @FXML
    public void initialize(){
        listView.setItems(book);
        loadData();
        //when you click an item, show it in the text fields
        listView.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null){
                titleField.setText(newSel.getTitle());
                authorField.setText(newSel.getAuthor());
                isbnField.setText(newSel.getISBN());
            }
        });
    }
    //CREATE A BOOK
    @FXML
    public void addBook(){
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String ISBN = isbnField.getText().trim();
        //adding in an alert if the name or email field is empty
        if (title.isEmpty() || author.isEmpty() || ISBN.isEmpty()){
            showAlert("Title and author are required.");
            return;
        }

        Books b = new Books(title, author, ISBN);
        book.add(b);
        saveData();
        clearFields();
    }
    //UPDATE A BOOK
    @FXML
    public void updateBook(){
        Books selected = listView.getSelectionModel().getSelectedItem();
        if (selected == null){
            showAlert("Select a book to update.");
            return;
        }

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String ISBN = isbnField.getText().trim();

        if (title.isEmpty() || author.isEmpty() || ISBN.isEmpty()){
            showAlert("Title, author and ISBN are required.");
            return;
        }

        selected.setTitle(title);
        selected.setAuthor(author);
        selected.setISBN(ISBN);
        listView.refresh();
        saveData();
    }

    //DELETE BOOK
    @FXML
    public void deleteBook() {
        int index = listView.getSelectionModel().getSelectedIndex();
        if (index < 0) {
            showAlert("Select a person to delete.");
            return;
        }
        book.remove(index);
        saveData();
        clearFields();
    }

    // CLEAR TEXT FIELDS (not required for CRUD but handy)
    @FXML
    public void clearFields() {
        titleField.clear();
        authorField.clear();
        isbnField.clear();
        listView.getSelectionModel().clearSelection();
    }

    //SEARCH BOOK
    @FXML
    private void searchBook() {
        String searchText = searchField.getText().trim();
        List<Books> list = new ArrayList<>();
        for (Books b : book){
            if (b.getTitle().toLowerCase().contains(searchText) || b.getAuthor().toLowerCase().contains(searchText) || b.getISBN().toLowerCase().contains(searchText)){
                list.add(b);
            }
            listView.getItems().setAll(list);
        }
    }

    //CLEAR SEARCH FEATURE
    @FXML
    private void clearSearchField() {
        searchField.clear();
        listView.getItems().setAll(book);
    }
    @FXML
    // JSON SAVE
    private void saveData() {
        try (FileWriter writer = new FileWriter(dataFile)) {
            gson.toJson(new ArrayList<>(book), writer);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error saving: " + e.getMessage());
        }
    }
    // JSON LOAD
    private void loadData() {
        if (!dataFile.exists()) return;
        try (FileReader reader = new FileReader(dataFile)) {
            Type listType = new TypeToken<List<Books>>()
            {}.getType();
            List<Books> loaded = gson.fromJson(reader, listType);
            if (loaded != null) {
                book.setAll(loaded);
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error loading: " + e.getMessage());
        }
    }
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
