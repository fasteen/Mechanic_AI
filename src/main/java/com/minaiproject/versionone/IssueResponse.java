package com.minaiproject.versionone;

public class IssueResponse {

    private String problem;
    private String solution;
    private String estimatedCost;
    private String confidence;

    public IssueResponse(String problem, String solution, String estimatedCost, String confidence) {
        this.problem = problem;
        this.solution = solution;
        this.estimatedCost = estimatedCost;
        this.confidence = confidence;
    }

    public String getProblem() { return problem; }
    public String getSolution() { return solution; }
    public String getEstimatedCost() { return estimatedCost; }
    public String getConfidence() { return confidence; }
}
