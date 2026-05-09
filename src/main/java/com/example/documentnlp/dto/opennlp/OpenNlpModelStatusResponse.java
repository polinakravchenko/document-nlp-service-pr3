package com.example.documentnlp.dto.opennlp;

public record OpenNlpModelStatusResponse(
        boolean modelExists,
        String modelPath,
        String trainingCorpus,
        boolean autoTrainOnStartup,
        String language
) {
}
