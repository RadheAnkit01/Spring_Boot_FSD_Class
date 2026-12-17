package com.example.CustomIdGenerator.utility;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.BeforeExecutionGenerator;
import org.hibernate.generator.EventType;

import java.util.EnumSet;
import java.util.UUID;


public class EmployeeIdGenerator implements BeforeExecutionGenerator {
    private final int YEAR = 2026;
    private final String TAG = "EMP";
//    private Integer counter = 1001;

    @Override
    public Object generate(SharedSessionContractImplementor session, Object owner, Object currentValue, EventType eventType) {
//        return TAG+YEAR+counter++;
        return TAG+YEAR+ UUID.randomUUID();
    }

    @Override
    public EnumSet<EventType> getEventTypes() {
        return EnumSet.of(EventType.INSERT);
    }
}
