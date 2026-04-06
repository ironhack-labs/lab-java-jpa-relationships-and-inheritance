package com.ironhack.config.initializer;

import com.ironhack.entity.BillableTask;
import com.ironhack.entity.InternalTask;
import com.ironhack.repository.BillableTaskRepository;
import com.ironhack.repository.InternalTaskRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class TaskDataInitializer {
    private final BillableTaskRepository billableTaskRepository;
    private final InternalTaskRepository internalTaskRepository;

    public TaskDataInitializer(
            BillableTaskRepository billableTaskRepository,
            InternalTaskRepository internalTaskRepository
    ) {
        this.billableTaskRepository = billableTaskRepository;
        this.internalTaskRepository = internalTaskRepository;
    }

    public void initialize() {
        if (billableTaskRepository.count() > 0 || internalTaskRepository.count() > 0) {
            return;
        }

        billableTaskRepository.save(new BillableTask(
                "Client onboarding",
                LocalDate.now().plusDays(7),
                Boolean.FALSE,
                new BigDecimal("95.00")
        ));
        billableTaskRepository.save(new BillableTask(
                "Campaign planning",
                LocalDate.now().plusDays(10),
                Boolean.FALSE,
                new BigDecimal("120.00")
        ));
        internalTaskRepository.save(new InternalTask(
                "Team retrospective",
                LocalDate.now().plusDays(5),
                Boolean.FALSE
        ));
    }
}
