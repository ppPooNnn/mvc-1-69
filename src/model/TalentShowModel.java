package model;

import java.util.ArrayList;
import java.util.List;

public class TalentShowModel {
    private List<Judge> judges;
    private List<Contestant> contestants;
    private List<Decision> decisions;
    private List<Goldenbuzzer> goldenBuzzers;
    private Judge currentJudge;

    public TalentShowModel() {
        this.judges = new ArrayList<>();
        this.contestants = new ArrayList<>();
        this.decisions = new ArrayList<>();
        this.goldenBuzzers = new ArrayList<>();
        initSeedData();
    }

    private void initSeedData() {
        judges.add(new Judge("J01", "Simon Says"));
        judges.add(new Judge("J02", "How Are You"));
        judges.add(new Judge("J03", "Sofia Verygood"));
        judges.add(new Judge("J04", "Mel C++"));

        contestants.add(new Contestant("P01", "Nono Loyal", "ร้องเพลงและกีตาร์", Status.WAITING));
        contestants.add(new Contestant("P02", "Bug Number Five", "มายากล", Status.WAITING));
        contestants.add(new Contestant("P03", "Segmentation Fault", "เต้น", Status.WAITING));
        contestants.add(new Contestant("P04", "Null Pointer", "ตลกเดี่ยว", Status.WAITING));
        contestants.add(new Contestant("P05", "Git Push Force", "วงดนตรี", Status.WAITING));
        contestants.add(new Contestant("P06", "CSS Center Div", "ความสามารถพิเศษ", Status.PASS));

        decisions.add(new Decision("J01", "P01", Result.PASS));
        decisions.add(new Decision("J01", "P02", Result.PASS));
        decisions.add(new Decision("J02", "P02", Result.PASS));
        decisions.add(new Decision("J03", "P02", Result.FAIL));
        decisions.add(new Decision("J01", "P05", Result.PASS));
        decisions.add(new Decision("J02", "P05", Result.PASS));
        decisions.add(new Decision("J03", "P05", Result.FAIL));

        goldenBuzzers.add(new Goldenbuzzer("J04", "P06"));

        currentJudge = judges.get(0);
    }

    public boolean selectJudge(String judgeId) {
        for (Judge judge : judges) {
            if (judge.getId().equalsIgnoreCase(judgeId)) {
                this.currentJudge = judge;
                return true;
            }
        }
        return false;
    }

    public String giveDecision(String judgeId, String contestantId, Result result) {
        Contestant contestant = getContestant(contestantId);
        if (contestant == null) {
            return "reject because contestant not found " + contestantId;
        }

        if (contestant.getStatus() != Status.WAITING) {
            return "reject because " + contestantId + " already " + getStatusText(contestant.getStatus());
        }

        for (Decision d : decisions) {
            if (d.getJudge_id().equalsIgnoreCase(judgeId) && d.getContestant_id().equalsIgnoreCase(contestantId)) {
                return "reject because " + judgeId + " already give decision to " + contestantId;
            }
        }

        decisions.add(new Decision(judgeId, contestantId, result));

        List<Decision> cDecisions = getDecisionsForContestant(contestantId);
        int passCount = 0;
        int failCount = 0;
        for (Decision d : cDecisions) {
            if (d.getResult() == Result.PASS) {
                passCount++;
            } else if (d.getResult() == Result.FAIL) {
                failCount++;
            }
        }

        if (cDecisions.size() == 4) {
            if (passCount >= 3) {
                contestant.setStatus(Status.PASS);
                return "4th result; " + contestantId + " pass " + passCount + " / fail " + failCount
                        + " and status is pass";
            } else {
                contestant.setStatus(Status.FAIL);
                return "4th result; " + contestantId + " pass " + passCount + " / fail " + failCount
                        + " and status is fail";
            }
        }

        return "success";
    }

    public String giveGoldenBuzzer(String judgeId, String contestantId) {
        Contestant contestant = getContestant(contestantId);
        if (contestant == null) {
            return "reject because contestant not found " + contestantId;
        }

        if (contestant.getStatus() != Status.WAITING) {
            return "reject because " + contestantId + " already have result";
        }

        if (hasJudgeUsedGoldenBuzzer(judgeId)) {
            return "reject because " + judgeId + " already used golden buzzer";
        }

        for (Decision d : decisions) {
            if (d.getJudge_id().equalsIgnoreCase(judgeId) && d.getContestant_id().equalsIgnoreCase(contestantId)) {
                return "reject because " + judgeId + " already give decision to " + contestantId;
            }
        }

        goldenBuzzers.add(new Goldenbuzzer(judgeId, contestantId));
        contestant.setStatus(Status.PASS);
        return contestantId + " pass to next round because " + judgeId + " used golden buzzer";
    }

    public boolean hasJudgeUsedGoldenBuzzer(String judgeId) {
        for (Goldenbuzzer gb : goldenBuzzers) {
            if (gb.getJudge_id().equalsIgnoreCase(judgeId)) {
                return true;
            }
        }
        return false;
    }

    public Goldenbuzzer getGoldenBuzzerForContestant(String contestantId) {
        for (Goldenbuzzer gb : goldenBuzzers) {
            if (gb.getContestant_id().equalsIgnoreCase(contestantId)) {
                return gb;
            }
        }
        return null;
    }

    public List<Decision> getDecisionsForContestant(String contestantId) {
        List<Decision> list = new ArrayList<>();
        for (Decision d : decisions) {
            if (d.getContestant_id().equalsIgnoreCase(contestantId)) {
                list.add(d);
            }
        }
        return list;
    }

    public Contestant getContestant(String id) {
        for (Contestant c : contestants) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public Judge getJudge(String id) {
        for (Judge j : judges) {
            if (j.getId().equalsIgnoreCase(id)) {
                return j;
            }
        }
        return null;
    }

    public List<Judge> getJudges() {
        return judges;
    }

    public List<Contestant> getContestants() {
        return contestants;
    }

    public List<Decision> getDecisions() {
        return decisions;
    }

    public List<Goldenbuzzer> getGoldenBuzzers() {
        return goldenBuzzers;
    }

    public Judge getCurrentJudge() {
        return currentJudge;
    }

    public void setCurrentJudge(Judge currentJudge) {
        this.currentJudge = currentJudge;
    }

    public String getStatusText(Status status) {
        if (status == Status.WAITING) {
            return "waiting";
        } else if (status == Status.PASS) {
            return "pass";
        } else if (status == Status.FAIL) {
            return "fail";
        }
        return status.toString();
    }

    public List<Contestant> getSummary() {
        return contestants;
    }
}
