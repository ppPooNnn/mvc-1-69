package view;

import model.Contestant;
import model.Decision;
import model.Goldenbuzzer;
import model.Judge;
import model.Result;
import model.Status;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TalentShowView {
    private Scanner scanner;

    public TalentShowView() {
        this.scanner = new Scanner(System.in);
    }

    public void showMenu(Judge currentJudge) {
        System.out.println("\n==========================================");
        System.out.println("         TALENT SHOW JUDGING SYSTEM       ");
        System.out.println("==========================================");
        if (currentJudge != null) {
            System.out.println("Current Judge: " + currentJudge.getId() + " - " + currentJudge.getName());
        } else {
            System.out.println("Current Judge: None");
        }
        System.out.println("------------------------------------------");
        System.out.println("1. Select Judge");
        System.out.println("2. View Contestants");
        System.out.println("3. Give Decision");
        System.out.println("4. Give Golden Buzzer");
        System.out.println("5. View Summary");
        System.out.println("0. Exit");
        System.out.println("==========================================");
        System.out.print("Select menu: ");
    }

    public String readMenuChoice() {
        return scanner.nextLine().trim();
    }

    public void showJudges(List<Judge> judges, Judge currentJudge, List<Goldenbuzzer> goldenBuzzers) {
        System.out.println("\n--- รายชื่อกรรมการ ---");
        for (Judge judge : judges) {
            boolean isCurrent = currentJudge != null && currentJudge.getId().equalsIgnoreCase(judge.getId());
            boolean usedGb = false;
            for (Goldenbuzzer gb : goldenBuzzers) {
                if (gb.getJudge_id().equalsIgnoreCase(judge.getId())) {
                    usedGb = true;
                    break;
                }
            }
            String statusGb = usedGb ? "[ใช้ Golden Buzzer แล้ว]" : "[ยังไม่ได้ใช้ Golden Buzzer]";
            String currentMark = isCurrent ? " - Current" : "";
            System.out.println(String.format("ID: %-4s | Name: %-18s | %s%s",
                    judge.getId(), judge.getName(), statusGb, currentMark));
        }
    }

    public String promptJudgeId() {
        System.out.print("\nเลือกกรรมการโดยระบุรหัส (เช่น J01, J02, J03, J04): ");
        return scanner.nextLine().trim();
    }

    public void showContestants(List<Contestant> contestants, List<Decision> decisions,
            List<Goldenbuzzer> goldenBuzzers) {
        System.out.println("\n--- รายชื่อผู้เข้าแข่งขัน (Contestants List) ---");
        for (Contestant c : contestants) {
            String statusStr = getStatusText(c.getStatus());
            Goldenbuzzer gb = null;
            for (Goldenbuzzer g : goldenBuzzers) {
                if (g.getContestant_id().equalsIgnoreCase(c.getId())) {
                    gb = g;
                    break;
                }
            }
            String detail;
            if (gb != null) {
                detail = "Golden Buzzer โดย " + gb.getJudge_id();
            } else {
                List<Decision> cDecisions = getDecisionsForContestant(c.getId(), decisions);
                int pass = 0, fail = 0;
                for (Decision d : cDecisions) {
                    if (d.getResult() == Result.PASS)
                        pass++;
                    else if (d.getResult() == Result.FAIL)
                        fail++;
                }
                detail = String.format("ผล %d/4 (ผ่าน %d, ไม่ผ่าน %d)", cDecisions.size(), pass, fail);
            }
            System.out.println(String.format("  [%s] %s | การแสดง: %s | สถานะ: %s | %s",
                    c.getId(), c.getName(), c.getPerformance(), statusStr, detail));
        }
    }

    public void showContestant(Contestant contestant, List<Decision> decisions, Goldenbuzzer gb) {
        if (contestant == null) {
            System.out.println("ไม่พบข้อมูลผู้เข้าแข่งขัน");
            return;
        }
        System.out.println("\n--- ข้อมูลผู้เข้าแข่งขัน ---");
        System.out.println("รหัส: " + contestant.getId());
        System.out.println("ชื่อ: " + contestant.getName());
        System.out.println("การแสดง: " + contestant.getPerformance());
        System.out.println("สถานะ: " + getStatusText(contestant.getStatus()));

        if (gb != null) {
            System.out.println("ผ่านเข้ารอบด้วย Golden Buzzer โดย: " + gb.getJudge_id());
        } else {
            System.out.println("ผล (" + decisions.size() + "/4):");
            for (Decision d : decisions) {
                String res = (d.getResult() == Result.PASS) ? "ผ่าน" : "ไม่ผ่าน";
                System.out.println("  - กรรมการ " + d.getJudge_id() + " : " + res);
            }
        }
    }

    public String promptContestantId(String headerMessage) {
        if (headerMessage != null && !headerMessage.isEmpty()) {
            System.out.println("\n" + headerMessage);
        }
        System.out.print("ระบุรหัสผู้เข้าแข่งขัน (เช่น P01): ");
        return scanner.nextLine().trim();
    }

    public String promptResult() {
        System.out.print("ผลการแข่งขัน (1 = ผ่าน, 2 = ไม่ผ่าน): ");
        return scanner.nextLine().trim();
    }

    public void showResult(List<Contestant> contestants, List<Judge> judges, List<Decision> decisions,
            List<Goldenbuzzer> goldenBuzzers) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== สรุปผลการแข่งขัน =====\n\n");

        sb.append("[1] WAITING:\n");
        int waitCount = 0;
        for (Contestant c : contestants) {
            if (c.getStatus() == Status.WAITING) {
                waitCount++;
                List<Decision> cDecisions = getDecisionsForContestant(c.getId(), decisions);
                int pass = 0, fail = 0;
                for (Decision d : cDecisions) {
                    if (d.getResult() == Result.PASS)
                        pass++;
                    else if (d.getResult() == Result.FAIL)
                        fail++;
                }
                sb.append(String.format("  - %s: %s (%s) | ผล: %d/4 (ผ่าน: %d, ไม่ผ่าน: %d)\n",
                        c.getId(), c.getName(), c.getPerformance(), cDecisions.size(), pass, fail));
            }
        }
        if (waitCount == 0)
            sb.append("  (ไม่มี)\n");

        sb.append("\n[2] PASS:\n");
        int passGroupCount = 0;
        for (Contestant c : contestants) {
            if (c.getStatus() == Status.PASS) {
                passGroupCount++;
                Goldenbuzzer gb = null;
                for (Goldenbuzzer g : goldenBuzzers) {
                    if (g.getContestant_id().equalsIgnoreCase(c.getId())) {
                        gb = g;
                        break;
                    }
                }
                if (gb != null) {
                    String jName = gb.getJudge_id();
                    for (Judge j : judges) {
                        if (j.getId().equalsIgnoreCase(gb.getJudge_id())) {
                            jName = j.getName();
                            break;
                        }
                    }
                    sb.append(String.format("  - %s: %s (%s) | ผ่านด้วย Golden Buzzer (โดย: %s - %s)\n",
                            c.getId(), c.getName(), c.getPerformance(), gb.getJudge_id(), jName));
                } else {
                    List<Decision> cDecisions = getDecisionsForContestant(c.getId(), decisions);
                    int pass = 0, fail = 0;
                    for (Decision d : cDecisions) {
                        if (d.getResult() == Result.PASS)
                            pass++;
                        else if (d.getResult() == Result.FAIL)
                            fail++;
                    }
                    sb.append(String.format("  - %s: %s (%s) | ผล: ผ่าน %d / ไม่ผ่าน %d\n",
                            c.getId(), c.getName(), c.getPerformance(), pass, fail));
                }
            }
        }
        if (passGroupCount == 0)
            sb.append("  (ไม่มี)\n");

        sb.append("\n[3] FAIL:\n");
        int failGroupCount = 0;
        for (Contestant c : contestants) {
            if (c.getStatus() == Status.FAIL) {
                failGroupCount++;
                List<Decision> cDecisions = getDecisionsForContestant(c.getId(), decisions);
                int pass = 0, fail = 0;
                for (Decision d : cDecisions) {
                    if (d.getResult() == Result.PASS)
                        pass++;
                    else if (d.getResult() == Result.FAIL)
                        fail++;
                }
                sb.append(String.format("  - %s: %s (%s) | ผล: ผ่าน %d / ไม่ผ่าน %d\n",
                        c.getId(), c.getName(), c.getPerformance(), pass, fail));
            }
        }
        if (failGroupCount == 0)
            sb.append("  (ไม่มี)\n");

        System.out.println(sb.toString());
    }

    public void showMessage(String message) {
        System.out.println("\n>>> " + message);
    }

    private String getStatusText(Status status) {
        if (status == Status.WAITING)
            return "รอผล";
        if (status == Status.PASS)
            return "ผ่านเข้ารอบ";
        if (status == Status.FAIL)
            return "ไม่ผ่านเข้ารอบ";
        return status.toString();
    }

    private List<Decision> getDecisionsForContestant(String contestantId, List<Decision> decisions) {
        List<Decision> list = new ArrayList<>();
        for (Decision d : decisions) {
            if (d.getContestant_id().equalsIgnoreCase(contestantId)) {
                list.add(d);
            }
        }
        return list;
    }
}
