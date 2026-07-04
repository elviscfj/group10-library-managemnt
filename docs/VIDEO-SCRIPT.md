# 🎥 Part A — Video Presentation Script
### SECJ4383 Project 1 · Group 10 · Library Management System
**Length:** ~18 min (limit 20) · **Format:** live screen recording of real tools · each presenter's **name on screen** when they speak.

> Replace **Member 1–5** with real names. Every member presents (rubric = equal contribution).
> ⚠️ This script says **GitHub Actions** — confirm your lecturer accepts it instead of Jenkins first.

---

## 👥 Presenter assignments
| Member | Sections | ~Time |
|---|---|---|
| **Member 1** | Intro · A1 Jira · A8 (own machine) · Closing | ~3:30 |
| **Member 2** | A2 Repo · A5 Pipeline | ~3:45 |
| **Member 3** | A3 Integration · A8 (own machine) | ~3:20 |
| **Member 4** | A4 Issues↔Code · A7 Docker | ~4:00 |
| **Member 5** | A6 JMeter · A8 (own machine) | ~3:05 |

---

## 📌 Quick reference — Jira issue → code → test
Open these while narrating A4/A5 so you can point at the exact feature.

| Jira | Feature | Code (file · lines) | Test |
|---|---|---|---|
| **SCRUM-1** | Authentication | `SecurityConfig.java` · **L20–38** | `BookControllerTest.java` L75, L122 |
| **SCRUM-2** | Create book | `BookController.java` · **L37–45** | L55, L66 |
| **SCRUM-3** | Retrieve list | `BookController.java` · **L25–35** | L40, L47 |
| **SCRUM-4** | Update book | `BookController.java` · **L47–54** | L85, L96 |
| **SCRUM-5** | Delete book | `BookController.java` · **L56–62** | L107, L115 |
| **SCRUM-10** | Web front-end | `static/index.html` · loadBooks **L56**, addBook **L77**, delete **L95**, toggle **L100** | `HomeControllerTest.java` L32 |

**DevOps files:** pipeline `.github/workflows/ci.yml` · JMeter `perf/library-test.jmx` · `Dockerfile` · lint `checkstyle.xml`

---

## Before you record — checklist
- [ ] Name overlay / title card per section.
- [ ] Open & logged in: **Jira**, **GitHub repo**, **GitHub → Actions** (a green run), **Docker Hub**, **VS Code** (project open), a **terminal**, the **JMeter report** (over `http://` via Live Server), the **app at localhost:8080**.
- [ ] Record 1080p, narrate as you click, do one rehearsal.

---
---

## 🎬 0 · Intro
**Presenter:** Member 1 · **~0:50**

**On screen:** Title card "SECJ4383 Project 1 — Group 10 — Library Management System" with all names → webcam.

**Say:**
> "Hi everyone, we're Group 10 for SECJ4383 Software Construction. I'm Member 1, presenting today with Members 2, 3, 4, and 5. For Project 1 we built a **Library Management System** — a Spring Boot REST API with a small web front-end that lets you create, view, update, and delete books. Over the next few minutes we'll walk through our full DevOps workflow, Tasks A1 to A8: how we plan in Jira, host and protect our code on GitHub, and run a CI/CD pipeline that automatically tests, lints, performance-tests, and containerizes the app — finishing with each of us pulling and running the Docker image. Let's dive in."

---

## 🟦 1 · Jira Project *(A1)*
**Presenter:** Member 1 · **~1:15**

**On screen:**
1. The Jira **Scrum board** — show the four columns: To Do · In Progress · In Review · Done.
2. **Backlog** view — Sprint 1 active with the work items.
3. **Project settings → People** — team members + instructor.

**Say:**
> "Starting with Task A1 — planning in Jira. We created a Jira Cloud **Scrum project** called SCRUM. Here's our board, set up with the four workflow columns the brief asks for, so we can track every task as it moves. Switching to the Backlog, **Sprint 1** is active and holds all our work items for this iteration. And under Project settings → People, we've added every team member and our instructor. This board is our single source of truth — every piece of code we write links straight back to one of these issues."

---

## 🟩 2 · Repository *(A2)*
**Presenter:** Member 2 · **~1:15**

**On screen:**
1. Repo homepage with the **README** rendered.
2. The **`.gitignore`** file.
3. **Settings → Branches** — branch protection on `main`.
4. **Settings → Collaborators**.

**Say:**
> "Task A2 — our code repository on GitHub. It's initialised with a **README** that describes the system and gives clear steps to build and run it, plus a Java/Maven **.gitignore** so build files never get committed. The key part for teamwork is **branch protection**: under Settings → Branches, the main branch requires a **pull request** before merging and **blocks force pushes**, so our history stays clean and reviewed. And under Collaborators, all of us plus the instructor have access."

---

## 🟧 3 · Tool Integration *(A3)*
**Presenter:** Member 3 · **~2:30**

**On screen:**
1. Jira → **Apps → GitHub** — the connected repository.
2. A SCRUM issue → **Development panel** — point to the linked commits.
3. VS Code → open **`.github/workflows/ci.yml`** and scroll to:
   - the **Jira** job (lines 156–187)
   - the **JMeter** job (lines 63–97)
   - the **Docker** job (lines 100–120)
4. GitHub → **Actions** → open the **all-green run**.

**Say:**
> "Task A3 — integrating three tools into our pipeline. **First, Jira.** We connected our GitHub repo to Jira with the official GitHub-for-Jira app, so any commit that mentions an issue key — like SCRUM-3 — is automatically linked. You can see those linked commits here in the issue's Development panel. Our pipeline also talks back to Jira: at **lines 156 to 187** of the workflow, it posts a build comment and moves the issue to Done. **Second, JMeter**, our performance-testing tool, runs as a stage at lines 63 to 97. **Third, Docker** — at lines 100 to 120 the pipeline builds our image and pushes it to Docker Hub. And to prove it all works together, here's one complete run — every stage green."

---

## 🟨 4 · Jira Issues ↔ Code *(A4)*
**Presenter:** Member 4 · **~2:00**

**On screen:** Split screen — a Jira issue on one side, the code file on the other:
1. **SCRUM-3** Retrieve → `BookController.java` **L25–35**
2. **SCRUM-2** Create → `BookController.java` **L37–45**
3. **SCRUM-1** Auth → `SecurityConfig.java` **L20–38**

Show each issue's **description, assignee, priority, story points**, its **linked commit**, and the card now in **Done**.

**Say:**
> "Task A4 is where our issues connect to real code. We created a Jira issue for each major feature, and each has a description, an assignee, a priority, and story points. Take **SCRUM-3, 'retrieve book list'** — the code that fulfils it is right here in BookController, **lines 25 to 35**, returning all books or one by ID. Here's **SCRUM-2, 'create a book'**, at **lines 37 to 45** — and notice **line 39**, where we reject a blank title with a 400 error. And **SCRUM-1, 'authentication'**, in SecurityConfig **lines 20 to 38** — this forces anyone creating, updating, or deleting a book to log in, while reads stay public. Each issue is linked to the commit that implemented it — you can see it here in the Development panel — and as we finished each feature, we moved the card to Done."

---

## 🟦 5 · Run the Pipeline *(A5)*
**Presenter:** Member 2 · **~2:30**

**On screen:**
1. Actions → the green run. Click into each stage:
   - **Build** → packaging log
   - **Test** → expand to show **`Tests run: 14`**
   - **Lint (Checkstyle)** → passing
   - **Deploy** → container run + health check
2. (Optional) the tests: `BookControllerTest.java` (11 tests) + `HomeControllerTest.java` (3).
3. The **commit history** with `SCRUM-N …` messages.

**Say:**
> "Task A5 — running the pipeline. Every push triggers it, and it runs the four required stages. **Build** compiles and packages the app into a runnable JAR. **Test** runs our automated tests — expanding the log, you can see **fourteen tests passing**, well above the minimum of three; they cover every endpoint plus authentication. **Lint** runs Checkstyle to enforce our code-quality rules. And **Deploy**, at lines 123 to 153, actually pulls the image we just built, runs it as a container, and health-checks it to confirm the deployment works. Every stage is green — and every commit message starts with a SCRUM key, so the whole pipeline traces back to Jira."

---

## 🟪 6 · JMeter Performance Test *(A6)*
**Presenter:** Member 5 · **~2:15**

**On screen:**
1. `perf/library-test.jmx` in the JMeter GUI — point to:
   - Thread Group: **50 users (L41)**, **10s ramp (L42)**, **loop 5 (L39)**
   - two samplers: `/` **(L53)** and `/api/books` **(L74)**
   - Response Assertion 200 **(L59, L80)**
   - listeners: Summary Report **(L91)**, View Results Tree **(L128)**, Response Time Graph **(L165)**
2. Actions → the **Performance (JMeter)** job.
3. The **`jmeter-report`** artifact → open the HTML dashboard **over `http://`** → Statistics table.

**Say:**
> "Task A6 — performance testing with JMeter. This is our test plan. It defines a thread group of **fifty virtual users**, with a **ten-second ramp-up** so they start gradually, and a **loop count of five** — up to five hundred requests. It targets two endpoints, the home page and the books API, and each has a **Response Assertion** checking for HTTP 200. We've added the three required listeners too. This runs automatically inside the pipeline and publishes an **HTML report** as a downloadable artifact. Here's that report in the browser — the total samples, the average response time, the throughput, and a **zero-percent error rate**, meaning the app stayed healthy under load."

---

## 🟥 7 · Docker → Docker Hub *(A7)*
**Presenter:** Member 4 · **~2:00**

**On screen:**
1. `Dockerfile` — multi-stage build, **`EXPOSE 8080` (L15)**, **`ENTRYPOINT` (L16)**.
2. Actions → **Docker Build & Push** log.
3. Docker Hub → `elvisfeng/library-management` → **Tags** = `latest` + commit SHA.

**Say:**
> "Task A7 — containerization with Docker. This is our **Dockerfile**. It uses a **multi-stage build** — the first stage compiles with Maven, the second, lighter stage runs on a Java 21 runtime. **Line 15** exposes port 8080, and **line 16** defines the entrypoint that starts the app. In the pipeline, the Docker stage logs into Docker Hub using credentials stored as **GitHub secrets** — never hard-coded — then builds and pushes the image, tagged two ways: **`latest`** and the exact **commit SHA**, so every build is uniquely identifiable. And here on Docker Hub is our published image with both tags."

---

## 🟫 8 · Team Members Pull & Run *(A8)*
**Presenters:** Member 1, Member 3, Member 5 — each on their **own machine** · **~3:00**

**On screen (repeat per member):**
1. Terminal: `docker pull elvisfeng/library-management:latest` — layers downloading.
2. `docker run -p 8080:8080 elvisfeng/library-management:latest`.
3. Browser `localhost:8080` — the **web UI** listing books.

**Say — Member 1:**
> "Task A8 — each of us pulls and runs the image on our own machine, to prove it's portable. I'm Member 1, on my personal laptop. I run `docker pull elvisfeng/library-management:latest` — you can see the image layers downloading onto my machine. Now I run it with `docker run`, mapping port 8080. Give it a few seconds... and in my browser at localhost:8080, the app is live — our Library Management web UI, served straight from the container. It needs no special environment variables; it runs entirely on its defaults."

**Say — Member 3:**
> "I'm Member 3, doing exactly the same on a different machine. Here's my `docker pull` — the layers downloading on my laptop — then `docker run` on port 8080, and the web UI loads in my browser at localhost:8080."

**Say — Member 5:**
> "And I'm Member 5 — same steps on my machine: pull the image, run the container, and the application opens at localhost:8080."

---

## 🎬 9 · Closing
**Presenter:** Member 1 · **~0:35**

**On screen:** The green pipeline, or the running web UI.

**Say:**
> "And that completes our DevOps workflow. We planned in Jira, hosted and protected our code on GitHub, and built a CI/CD pipeline that automatically tests, lints, performance-tests, and containerizes the app — all traceable back to our issues — and finally each of us ran the deployed image ourselves. Thanks for watching."

---
---

## ⏱️ Timing
| # | Section | Member | Time | | # | Section | Member | Time |
|---|---|---|---|---|---|---|---|---|
| 0 | Intro | 1 | 0:50 | | 5 | Pipeline | 2 | 2:30 |
| 1 | Jira | 1 | 1:15 | | 6 | JMeter | 5 | 2:15 |
| 2 | Repo | 2 | 1:15 | | 7 | Docker | 4 | 2:00 |
| 3 | Integration | 3 | 2:30 | | 8 | Team pull | 1·3·5 | 3:00 |
| 4 | Issues↔Code | 4 | 2:00 | | 9 | Closing | 1 | 0:35 |
| | | | | | | **Total** | | **~18:10** |

## 💡 Tips
- Show **real tools**, never slides. Narrate while you click.
- Each presenter's **name on screen** when speaking.
- Pre-load the green run and the app so there's no dead air.
- Keep a **backup clip** of any live network step (pull/run) in case Wi-Fi fails.
- If you run over, shorten A8 to Member 1's full demo + a quick "Members 3 and 5 did the same".
