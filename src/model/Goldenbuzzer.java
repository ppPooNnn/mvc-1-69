package model;

public class Goldenbuzzer {
    private String judge_id;
    private String contestant_id;

    public Goldenbuzzer(String judge_id, String contestant_id) {
        this.judge_id = judge_id;
        this.contestant_id = contestant_id;
    }

    public String getJudge_id() {
        return judge_id;
    }

    public String getContestant_id() {
        return contestant_id;
    }
}
