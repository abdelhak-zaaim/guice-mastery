package com.guice.mastery;

import com.guice.mastery.model.GuiceModel;

/**
 * Service interface for GuiceModel operations
 */
public interface GuiceService {
    void process(GuiceModel model);
    boolean validate(GuiceModel model);
    void save(GuiceModel model);
}