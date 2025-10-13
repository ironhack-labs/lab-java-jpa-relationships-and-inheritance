package com.ironhack.taskmanagementsystem.demo;

import com.ironhack.taskmanagementsystem.model.BillableTask;
import com.ironhack.taskmanagementsystem.model.InternalTask;
import com.ironhack.taskmanagementsystem.model.Task;
import com.ironhack.taskmanagementsystem.repository.BillableTaskRepository;
import com.ironhack.taskmanagementsystem.repository.InternalTaskRepository;
import com.ironhack.taskmanagementsystem.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataLoader{
    @Bean
    CommandLineRunner loadData(TaskRepository taskRepository,
                               BillableTaskRepository billableTaskRepository,
                               InternalTaskRepository internalTaskRepository){
        return args -> {
            Task task1 = new Task("Prepare project report", LocalDate.now().plusDays(5), false);
            Task task2 = new Task("Team meeting with client", LocalDate.now().plusDays(2), false);
            Task task3 = new Task("Code review and cleanup", LocalDate.now().plusDays(7), false);

            taskRepository.saveAll(List.of(task1, task2, task3));

            BillableTask billable1 = new BillableTask("Design website layout", LocalDate.now().plusDays(3), false, new BigDecimal("55.00"));
            BillableTask billable2 = new BillableTask("Implement authentication module", LocalDate.now().plusDays(7), false, new BigDecimal("65.00"));
            BillableTask billable3 = new BillableTask("Database optimization", LocalDate.now().plusDays(10), false, new BigDecimal("80.00"));

            billableTaskRepository.saveAll(List.of(billable1, billable2, billable3));

            InternalTask internal1 = new InternalTask("Team training session", LocalDate.now().plusDays(4), false);
            InternalTask internal2 = new InternalTask("System maintenance", LocalDate.now().plusDays(6), false);
            InternalTask internal3 = new InternalTask("Documentation update", LocalDate.now().plusDays(9), false);

            internalTaskRepository.saveAll(List.of(internal1, internal2, internal3));
        };
    }
}