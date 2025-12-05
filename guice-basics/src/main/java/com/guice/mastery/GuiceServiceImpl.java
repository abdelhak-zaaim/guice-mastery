package com.guice.mastery;

import com.google.inject.Singleton;
import com.guice.mastery.model.GuiceModel;

import java.util.logging.Logger;

/**
 * Implementation of GuiceService
 * Annotated as Singleton for Guice binding
 */
@Singleton
public class GuiceServiceImpl implements GuiceService {

    private static final Logger logger = Logger.getLogger(GuiceServiceImpl.class.getName());

    @Override
    public void process(GuiceModel model) {
        logger.info("Processing GuiceModel: " + model.getName());
        if (validate(model)) {
            save(model);
        }
    }

    @Override
    public boolean validate(GuiceModel model) {
        boolean valid = model.isValid();
        logger.info("Validation result for " + model.getName() + ": " + valid);
        return valid;
    }

    @Override
    public void save(GuiceModel model) {
        logger.info("Saving GuiceModel: " + model.getName());
        // Implementation would save to database or storage
    }
}