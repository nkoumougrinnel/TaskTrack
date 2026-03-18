package com.tasktrack.view;

import com.tasktrack.model.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;
import java.util.function.Consumer;

public class TaskItemController {

    @FXML private Label taskTitle;
    @FXML private Label taskDescription;
    @FXML private Button editButton;
    @FXML private Button deleteButton;

    private Task task;

    /**
     * Initialise l'item avec la tâche et ses callbacks.
     *
     * @param task          La tâche à afficher
     * @param onDelete      Appelé quand l'utilisateur clique sur "Delete"
     * @param onEdit        Appelé avec la tâche mise à jour quand l'utilisateur édite
     */
    public void setTask(Task task, Runnable onDelete, Consumer<Task> onEdit) {
        this.task = task;

        taskTitle.setText(task.getTitle());
        taskDescription.setText(task.getDescription() != null ? task.getDescription() : "");

        deleteButton.setOnAction(e -> onDelete.run());

        editButton.setOnAction(e -> {
            // Dialogue pour le titre
            TextInputDialog titleDialog = new TextInputDialog(task.getTitle());
            titleDialog.setTitle("Edit Task");
            titleDialog.setHeaderText("Edit task title");
            titleDialog.setContentText("Title:");
            Optional<String> newTitle = titleDialog.showAndWait();

            if (newTitle.isEmpty() || newTitle.get().trim().isEmpty()) return;

            // Dialogue pour la description
            TextInputDialog descDialog = new TextInputDialog(
                    task.getDescription() != null ? task.getDescription() : ""
            );
            descDialog.setTitle("Edit Task");
            descDialog.setHeaderText("Edit task description");
            descDialog.setContentText("Description:");
            Optional<String> newDesc = descDialog.showAndWait();

            // Mettre à jour l'objet tâche
            task.setTitle(newTitle.get().trim());
            task.setDescription(newDesc.map(String::trim).orElse(""));

            // Mettre à jour l'affichage local immédiatement
            taskTitle.setText(task.getTitle());
            taskDescription.setText(task.getDescription());

            // Notifier le parent pour persister en BD
            onEdit.accept(task);
        });
    }
}