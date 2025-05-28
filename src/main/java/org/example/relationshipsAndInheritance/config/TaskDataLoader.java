package org.example.relationshipsAndInheritance.config;

import org.example.relationshipsAndInheritance.TaskManagementSystem.model.BillableTask;
import org.example.relationshipsAndInheritance.TaskManagementSystem.model.InternalTask;
import org.example.relationshipsAndInheritance.TaskManagementSystem.repository.BillableTaskRepository;
import org.example.relationshipsAndInheritance.TaskManagementSystem.repository.InternalTaskRepository;
import org.example.relationshipsAndInheritance.TaskManagementSystem.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class TaskDataLoader implements CommandLineRunner {

    private final TaskRepository taskRepository;
    private final BillableTaskRepository billableTaskRepository;
    private final InternalTaskRepository internalTaskRepository;

    public TaskDataLoader(TaskRepository taskRepository, BillableTaskRepository billableTaskRepository, InternalTaskRepository internalTaskRepository) {
        this.taskRepository = taskRepository;
        this.billableTaskRepository = billableTaskRepository;
        this.internalTaskRepository = internalTaskRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        List<BillableTask> billableTasks = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            BillableTask billableTask = new BillableTask();
            billableTask.setTitle("billableTask" + i);
            billableTask.setDueDate(LocalDate.now().plusDays(i));
            billableTask.setHourlyRate(BigDecimal.valueOf(50 * i));
            billableTasks.add(billableTask);
        }

        List<InternalTask> internalTasks = new ArrayList<>();
        for (int j = 1; j <= 3; j++) {
            InternalTask internalTask = new InternalTask();
            internalTask.setTitle("internalTask" + j);
            internalTask.setDueDate(LocalDate.now().plusDays(j));
            internalTasks.add(internalTask);
        }

        // Save using repository instances
        billableTaskRepository.saveAll(billableTasks);
        internalTaskRepository.saveAll(internalTasks);
    }
}
