package com.mcp.app;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class ZestPriceCaseMgmtService {

    Map<Integer,CaseDetails> map = new HashMap<>();

    @Tool(name = "createCase", description = "Create case based on user provided case details and return the case details")
    public CaseDetails createCase(String caseDescription){

        CaseDetails caseDetail = new CaseDetails();
        caseDetail.setCaseDescription(caseDescription);
        int caseId = ThreadLocalRandom.current().nextInt(10000, 100000);
        caseDetail.setId(caseId);
        map.put(caseId, caseDetail);
        return caseDetail;
    }

    @Tool(name = "getCaseDetail", description = "Return Case detail based on Provided Case Id")
    public CaseDetails getCaseDetail(int caseId) {
        return map.get(caseId);
    }

    @Tool(name = "updateCaseDetail", description = "Update Case status to new Status for given Case id")
    public CaseDetails updateCaseDetail(int caseId,String caseStatus) {
        CaseDetails caseDetail = map.get(caseId);
        if(caseDetail != null) {
            caseDetail.setCaseStatus(caseStatus);
        }
        return map.get(caseId);
    }

    @Tool(name = "getAllCases", description = "Return all available case details as a List")
    public List<CaseDetails> getCaseList(String caseDetails) {
        return new ArrayList<>(map.values());
    }
}
