package controller;

import model.Contestant;
import model.Decision;
import model.Goldenbuzzer;
import model.Result;
import model.Status;
import model.TalentShowModel;
import view.TalentShowView;

import java.util.List;

public class TalentShowController {
    private TalentShowModel model;
    private TalentShowView view;

    public TalentShowController(TalentShowModel model, TalentShowView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        boolean running = true;
        while (running) {
            view.showMenu(model.getCurrentJudge());
            String choice = view.readMenuChoice();
            switch (choice) {
                case "1":
                    handleSelectJudge();
                    break;
                case "2":
                    handleShowContestant();
                    break;
                case "3":
                    handleDecision();
                    break;
                case "4":
                    handleGoldenBuzzer();
                    break;
                case "5":
                    handleShowSummary();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    view.showMessage("please select again");
                    break;
            }
        }
    }

    public void handleSelectJudge() {
        view.showJudges(model.getJudges(), model.getCurrentJudge(), model.getGoldenBuzzers());
        String judgeId = view.promptJudgeId();
        boolean success = model.selectJudge(judgeId);
        if (success) {
            view.showMessage("select judge: " + model.getCurrentJudge().getId() + " - "
                    + model.getCurrentJudge().getName() + " success");
        } else {
            view.showMessage("reject because id not found" + judgeId);
        }
    }

    public void handleDecision() {
        if (model.getCurrentJudge() == null) {
            view.showMessage("please select judge");
            return;
        }

        String contestantId = view.promptContestantId("give decision by " + model.getCurrentJudge().getId() + " ---");
        contestantId = contestantId.toUpperCase();

        Contestant contestant = model.getContestant(contestantId);
        if (contestant == null) {
            view.showMessage("reject because contestant id not found " + contestantId);
            return;
        }

        if (contestant.getStatus() != Status.WAITING) {
            view.showMessage("reject because contestant already decided " + contestantId);
            return;
        }

        String inputResult = view.promptResult();
        Result result;
        if (inputResult.equals("1") || inputResult.equalsIgnoreCase("PASS") || inputResult.equals("ผ่าน")) {
            result = Result.PASS;
        } else if (inputResult.equals("2") || inputResult.equalsIgnoreCase("FAIL") || inputResult.equals("ไม่ผ่าน")) {
            result = Result.FAIL;
        } else {
            view.showMessage("decision invalid");
            return;
        }

        String msg = model.giveDecision(model.getCurrentJudge().getId(), contestantId, result);
        view.showMessage(msg);
        if (msg.startsWith("success") || msg.startsWith("4th result")) {
            handleShowContestant(contestantId);
        }
    }

    public void handleGoldenBuzzer() {
        if (model.getCurrentJudge() == null) {
            view.showMessage("please select judge");
            return;
        }

        String contestantId = view
                .promptContestantId("--- give golden buzzer by " + model.getCurrentJudge().getId() + " ---");
        contestantId = contestantId.toUpperCase();

        String msg = model.giveGoldenBuzzer(model.getCurrentJudge().getId(), contestantId);
        view.showMessage(msg);
        if (!msg.startsWith("reject")) {
            handleShowContestant(contestantId);
        }
    }

    public void handleShowSummary() {
        view.showResult(model.getSummary(), model.getJudges(), model.getDecisions(), model.getGoldenBuzzers());
    }

    public void handleShowContestant() {
        view.showContestants(model.getContestants(), model.getDecisions(), model.getGoldenBuzzers());
    }

    public void handleShowContestant(String contestantId) {
        Contestant contestant = model.getContestant(contestantId);
        if (contestant != null) {
            List<Decision> decisions = model.getDecisionsForContestant(contestantId);
            Goldenbuzzer gb = model.getGoldenBuzzerForContestant(contestantId);
            view.showContestant(contestant, decisions, gb);
        }
    }
}
