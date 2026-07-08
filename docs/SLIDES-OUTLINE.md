# 🖼️ Part A — Presentation Slides Outline
### SECJ4383 Project 1 · Group 10 · Library Management System

Build these slides in PowerPoint / Google Slides. Each task slide lists the **screenshot(s)** to paste and the **annotations** (text boxes / arrows) to add — matching each task's *Expected Output* in the brief.

> Fill in **Member 1–5** with real names + matric numbers.
> ⚠️ We used **GitHub Actions** as the CI/CD tool (confirm your lecturer accepts it in place of Jenkins).

---

## Slide 1 — Title
- **SECJ4383 Software Construction — Project 1 (Part A)**
- **Library Management System**
- **Group 10** · Members 1–5 (names + matric no.)
- Semester II 2025/2026 · Universiti Teknologi Malaysia

---

## Slide 2 — Project Overview
- **What:** a Spring Boot REST API + simple web UI for a book catalogue (create / retrieve / update / delete, with authentication).
- **DevOps toolchain:** Jira · GitHub · **GitHub Actions (CI/CD)** · JMeter · Docker + Docker Hub · Checkstyle.
- **Simple diagram:** `GitHub push → Actions pipeline (build → test → lint → JMeter → Docker → deploy) → Docker Hub`, with **Jira** linked to commits.
- Links: repo URL · Docker Hub URL · Jira board URL.

---

## Slide 3 — A1 · Jira Project
**Screenshot:** Jira **board** (all four columns) + **Backlog** with Sprint 1 + **Project settings → People**.
**Annotate:**
- Circle the 4 columns → *"To Do / In Progress / In Review / Done"*
- Arrow to Sprint 1 → *"Sprint 1 with work items"*
- Box the People list → *"All members + instructor added"*
**Caption:** "A1 — Jira Scrum project, board, sprint backlog, and team access."

---

## Slide 4 — A2 · Repository
**Screenshot:** GitHub **repo homepage** (README visible) + **Settings → Branches** + **Settings → Collaborators**.
**Annotate:**
- Arrow to README → *"README describes the project"*
- Box branch-protection rules → *"main protected: require PR, no force push"*
- Box collaborators → *"Members + instructor"*
**Caption:** "A2 — repository with README, .gitignore, branch protection, and collaborators."

---

## Slide 5 — A3 · Tool Integration (a) Settings
**Screenshot:** Jira **Apps → GitHub** (connected repo) **and** GitHub **Settings → Secrets** (DOCKERHUB_*, JIRA_* names).
**Annotate:** *"GitHub-for-Jira app connected"* · *"CI secrets configured"*
**Caption:** "A3(a) — integration settings for Jira and Docker Hub."

## Slide 6 — A3 · Tool Integration (b) Pipeline stages
**Screenshot:** `.github/workflows/ci.yml` open, showing the job names (build, test, lint, performance/JMeter, docker, deploy, jira).
**Annotate:** arrows to the **JMeter**, **Docker**, and **Jira** jobs.
**Caption:** "A3(b) — pipeline definition with all integrated stages."

## Slide 7 — A3 · Tool Integration (c) Successful run
**Screenshot:** GitHub **Actions → the all-green run graph** (7 stages green).
**Annotate:** *"All integrated stages pass"*
**Caption:** "A3(c) — a complete successful pipeline run."

---

## Slide 8 — A4 · Jira Issues Linked to Commits
**Screenshot:** a Jira issue open (showing **description, assignee, priority, story points**) + its **Development panel** with the linked commit + the **board** with cards in Done.
**Annotate:**
- Box the fields → *"description · assignee · priority · story points"*
- Arrow to linked commit → *"linked via SCRUM key"*
- Board → *"progress reflected: To Do → In Progress → Done"*
**Caption:** "A4 — issues with all fields, linked commits, and updated status."

---

## Slide 9 — A5 · CI/CD Pipeline (build/test/lint/deploy)
**Screenshot:** the **green pipeline** + the **Test** step log showing **`Tests run: 14`** + the **commit history** (SCRUM-keyed messages).
**Annotate:**
- Label the four stages → *"build · test · lint · deploy — all green"*
- Arrow to test count → *"14 tests (min 3)"*
- Box commit history → *"meaningful messages linked to Jira"*
**Caption:** "A5 — fully successful pipeline with all required stages."

---

## Slide 10 — A6 · JMeter Performance Test
**Screenshot:** the **JMeter HTML report** (Statistics table) + the `jmeter-report` **artifact** in the Actions run.
**Annotate:**
- Box the stats → *"throughput · average response time · error rate"*
- Note → *"50 users, 10s ramp-up, loop 5; assertion HTTP 200"*
**Caption:** "A6 — JMeter report published as a CI artifact."
> Remember to open the report over **http://** (Live Server) so the table renders.

---

## Slide 11 — A7 · Docker → Docker Hub
**Screenshot:** **Docker Hub** page for `elvisfeng/library-management` showing the **tags** (`latest` + commit SHA) + the pipeline **Docker Build & Push** log.
**Annotate:**
- Box the tags → *"latest + commit SHA"*
- Arrow to push log → *"pushed by the pipeline"*
**Caption:** "A7 — image built and pushed to Docker Hub with both tags."

---

## Slide 12 — A8 · Team Members Pull & Run
**Screenshot (one row per member — at least 3):** each member's **`docker pull` terminal output** (layers downloading) + **browser at localhost:8080** (web UI).
**Annotate:** each member's name + machine.
**Caption:** "A8 — each member independently pulled and ran the image."
> If tight on space, use one slide per member (Slides 12a / 12b / 12c).

---

## Slide 13 — Summary & Links
- ✅ A1–A8 completed (bullet each).
- **Repo:** github.com/elviscfj/group10-library-managemnt (instructor granted access)
- **Docker Hub:** hub.docker.com/r/elvisfeng/library-management
- **Jira:** library-management.atlassian.net
- Thank you — Group 10.

---

## 📸 Screenshot capture checklist (grab these before building slides)
- [ ] Jira: board · backlog/Sprint 1 · People (A1); an issue with fields + Development panel (A4)
- [ ] GitHub: repo home · branch protection · collaborators (A2); commit history (A5)
- [ ] Jira Apps → GitHub connection; GitHub Actions **Secrets** page (A3a)
- [ ] `ci.yml` stages (A3b); **green run graph** (A3c/A5)
- [ ] Test step log `Tests run: 14` (A5)
- [ ] JMeter HTML report + artifact (A6)
- [ ] Docker Hub tags + push log (A7)
- [ ] Each member: `docker pull` output + browser localhost:8080 (A8)
