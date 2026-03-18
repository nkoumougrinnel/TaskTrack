package com.tasktrack.view;

import com.tasktrack.controller.TaskController;
import com.tasktrack.model.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class MainUIController implements Initializable {

    @FXML private TextField titleField;
    @FXML private TextArea descriptionArea;
    @FXML private VBox taskListBox;

    private final TaskController taskController = new TaskController();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadAllTasks();
    }

    // ── Charge toutes les tâches depuis la BD et les affiche ──────────────────
    private void loadAllTasks() {
        taskListBox.getChildren().clear();
        List<Task> tasks = taskController.getAllTasks();
        if (tasks == null) return;

        for (Task task : tasks) {
            addTaskToUI(task);
        }
    }

    // ── Crée un item UI pour une tâche et l'ajoute au VBox ───────────────────
    private void addTaskToUI(Task task) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/tasktrack/view/TaskItem.fxml")
            );
            Node taskItem = loader.load();
            TaskItemController itemController = loader.getController();

            itemController.setTask(task, () -> {
                // Callback suppression : retirer de la BD puis de l'UI
                taskController.removeTask(task.getId());
                taskListBox.getChildren().remove(taskItem);
            }, (updatedTask) -> {
                // Callback édition : mettre à jour la BD puis rafraîchir l'UI
                taskController.updateTask(updatedTask);
                loadAllTasks();
            });

            taskListBox.getChildren().add(taskItem);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ── Bouton "Add Task" ─────────────────────────────────────────────────────
    @FXML
    private void handleAddTask() {
        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (title.isEmpty()) return; // ne rien faire si titre vide

        Task task = new Task(title, description);

        taskController.addTask(task);

        // Vider les champs
        titleField.clear();
        descriptionArea.clear();

        // Recharger la liste complète (pour avoir l'id généré par la BD)
        loadAllTasks();
    }
}