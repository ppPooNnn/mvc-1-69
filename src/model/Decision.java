package model;

public class Decision {
    private String judge_id;
    private String contestant_id;
    private Result result;

    public Decision(String judge_id, String contestant_id, Result result) {
        this.judge_id = judge_id;
        this.contestant_id = contestant_id;
        this.result = result;
    }

    public String getJudge_id() {
        return judge_id;
    }

    public String getContestant_id() {
        return contestant_id;
    }

    public Result getResult() {
        return result;
    }
}
