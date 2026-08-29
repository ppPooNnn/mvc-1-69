# SUBMISSION - Exit Exam MVC 1/2569 (เสาร์เช้า)

## 1. วิธีเปิดโปรแกรม
- ภาษา/เฟรมเวิร์ก: Java
- Entry point / คำสั่งเปิดโปรแกรม:
  - `javac -d out $(find src -name "*.java")`
  - `java -cp out Main`
- หมายเหตุที่จำเป็น: ข้อมูลตั้งต้นตาม seed_data.json ถูกโหลดในเมธอด initSeedData()
  ของ TalentShowModel (ค่าตรงกับไฟล์ทุกรายการ) ข้อมูลเก็บใน memory ไม่ persist หลังปิดโปรแกรม

## 2. ตารางเชื่อมโยง Requirements

| Requirement | Model / Domain | Controller / Action | View / Screen |
|---|---|---|---|
| R1 | `TalentShowModel` (เก็บสถานะ `currentJudge`, `judges`, `contestants`), `Judge`, `Contestant`, `Decision`, `Goldenbuzzer`, `Result`, `Status` | `TalentShowController.start()`, `handleSelectJudge()` | `TalentShowView.showMenu()`, `showJudges()`, `promptJudgeId()` |
| R2 | `TalentShowModel.giveDecision()`, `getContestants()`, `getContestant()` (เช็กสถานะ WAITING และเช็คว่า decision ซ้ำหรือไม่) | `TalentShowController.handleShowContestant()`, `handleDecision()` | `TalentShowView.showContestants()`, `promptContestantId()`, `promptResult()`, `showMessage()` |
| R3 | `TalentShowModel.giveDecision()` (นับผลและสรุปผลทันทีเมื่อครบ 4 คน) | `TalentShowController.handleDecision()` | `TalentShowView.showContestant()`, `showMessage()` |
| R4 | `TalentShowModel.giveGoldenBuzzer()`, `hasJudgeUsedGoldenBuzzer()` | `TalentShowController.handleGoldenBuzzer()` | `TalentShowView.showContestant()`, `showMessage()` |
| R5 | `TalentShowModel.getSummary()`, `getDecisionsForContestant()`, `getGoldenBuzzerForContestant()` | `TalentShowController.handleShowSummary()` | `TalentShowView.showResult()`, `showMessage()` |


## 3. ผลการทดสอบ

| กรณี | ผ่าน/ไม่ผ่าน | หมายเหตุ (เฉพาะที่จำเป็น) |
|---|---|---|
| T1 | ผ่าน | |
| T2 | ผ่าน | |
| T3 | ผ่าน | |
| T4 | ผ่าน | |
| T5 | ผ่าน | |
| T6 | ผ่าน | |

## 4. ความแตกต่างระหว่างแบบที่ออกกับโปรแกรมจริง (ถ้ามี)
ระบุไม่เกิน 3 ข้อ
1. ชื่อเมธอดบางตัวในโค้ดต่างจาก diagram (เช่น initSeedData/start/prompt...) 
2. method ของ diagram ไม่ได้ใส่ parameter ไว้
3. sequence diagram มี method และเส้นการทำงานที่ไม่ตรงกับ code บางส่วน

## 5. บันทึกการใช้ Generative AI
หากไม่ได้ใช้ ให้ระบุ **ไม่ได้ใช้ Generative AI**

| เวลาโดยประมาณ | เครื่องมือ | ใช้เพื่ออะไร | นำคำแนะนำไปใช้อย่างไร |
|---|---|---|---|
| 09:45 | Claude | ขอสรุปความต้องการของโจทย์ และช่วยจัดโครงโฟลเดอร์ repo ตามข้อกำหนดการส่ง | ใช้โครงโฟลเดอร์ที่แนะนำ (design/, src/, SUBMISSION.md) |
| 10:00-11:45 | Claude | ถามแนวคิด MVC/การวาด class & sequence diagram, ขอตัวอย่างจากโจทย์อื่น โดยเป็นโจทย์ยืมหนังสือห้องสมุด, ตั้งคำถามรีวิวร่าง diagram ของตนเอง | นำวิธีคิดมาออกแบบ diagram เองทีละรอบ ว่าแต่ละคลาสควรมี method อะไร เพื่อให้ตรงรูปแบบ mvc และตอบ requirement |
| 12:05-12:20 | Claude | ให้ช่วยรีวิวโค้ดและรันทดสอบ T1-T6 เพื่อหาบั๊ก และช่วยเช็คว่าเขียน SUBMISSION.md ครบถ้วนถูกต้องหรือยัง | แก้โค้ดเองตามประเด็นที่พบ และปรับแก้ SUBMISSION.md |
